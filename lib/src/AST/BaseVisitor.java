package src.AST;

import org.antlr.v4.runtime.Token;
import src.SymbolTable.Symbol;
import src.SymbolTable.SymbolTable;

import org.antlr.v4.runtime.tree.ParseTree;
import src.gen.src.ANTLR.AngularParser;
import src.gen.src.ANTLR.AngularParserBaseVisitor;

import java.util.*;

public class BaseVisitor extends AngularParserBaseVisitor<java.lang.Object> {
    private SymbolTable globalScope = new SymbolTable(null);

    private SymbolTable currentScope = globalScope;

    @Override
    public Instruction visitInstruction(AngularParser.InstructionContext ctx) {
        globalScope.setScopeName("global");
        Instruction instruction = new Instruction();

        List<Statement> values = new ArrayList<>();
        for (AngularParser.StatementContext valueCtx : ctx.statement()) {
            Statement statement = (Statement) visit(valueCtx);
            values.add(statement);
        }
        instruction.setStatements(values);

        return instruction;
    }

    @Override
    public Statement visitStatement(AngularParser.StatementContext ctx) {
        Statement statement = new Statement();

        if (ctx.constDecleration() != null) {
            statement.setStatementObject(visitConstDecleration(ctx.constDecleration()));
        }
        if (ctx.variableDecleration() != null) {
            statement.setStatementObject(visitVariableDecleration(ctx.variableDecleration()));
        }
        if (ctx.enumDecleration() != null) {
            statement.setStatementObject(visitEnumDecleration(ctx.enumDecleration()));
        }
        if (ctx.functionDecleration() != null) {
            statement.setStatementObject(visitFunctionDecleration(ctx.functionDecleration()));
        }
        if (ctx.assignValue() != null) {
            statement.setStatementObject(visitAssignValue(ctx.assignValue()));
        }
        if (ctx.functionAssignDecleration() != null) {
            statement.setStatementObject(visitFunctionAssignDecleration(ctx.functionAssignDecleration()));
        }
        if (ctx.returnDecleration() != null) {
            statement.setStatementObject(visitReturnDecleration(ctx.returnDecleration()));
        }
        if (ctx.objectFunction() != null) {
            statement.setStatementObject(visitObjectFunction(ctx.objectFunction()));
            statement.setSemi(true);
        }
        if (ctx.interfaceDecleration() != null) {
            statement.setStatementObject(visitInterfaceDecleration(ctx.interfaceDecleration()));
        }
        if (ctx.classDecleration() != null) {
            statement.setStatementObject(visitClassDecleration(ctx.classDecleration()));
        }
        if (ctx.classObjectDecleration() != null) {
            statement.setStatementObject(visitClassObjectDecleration(ctx.classObjectDecleration()));
        }
        if (ctx.functionCall() != null) {
            statement.setStatementObject(visitFunctionCall(ctx.functionCall()));
        }
        if (ctx.moduleDecleration() != null) {
            statement.setStatementObject(visitModuleDecleration(ctx.moduleDecleration()));
        }
        if (ctx.importModule() != null) {
            statement.setStatementObject(visitImportModule(ctx.importModule()));
        }
        if (ctx.component() != null) {
            statement.setStatementObject(visitComponent(ctx.component()));
        }
        if (ctx.service() != null) {
            statement.setStatementObject(visitService(ctx.service()));
        }

        return statement;
    }

    @Override
    public ConstDecleration visitConstDecleration(AngularParser.ConstDeclerationContext ctx) {
        ConstDecleration constDecleration = new ConstDecleration();

        String identifier = null;
        if (ctx.IDENTIFIER() != null) {
            identifier = ctx.IDENTIFIER().getText();
            constDecleration.setName(identifier);
        }

        AllOptions type = null;
        if (ctx.allOptions() != null) {
            type = visitAllOptions(ctx.allOptions());
            constDecleration.setType(type);
        }

        AllValues value = null;
        if (ctx.allValues() != null) {
            value = visitAllValues(ctx.allValues());
            constDecleration.setValue(value);
        }


        if (identifier != null) {
            if (currentScope.lookupLocal(identifier) != null) {
//                System.err.println("Semantic Error: '" + identifier + "' is already declared in this scope.");
            } else {
                Symbol symbol = new Symbol();
                symbol.setName(identifier);
                symbol.setKind("const");
                symbol.setDeclaredType("const");
                symbol.setValue(value);

                symbol.setMutable(false);
                symbol.setLine(ctx.getStart().getLine());

                currentScope.addSymbol(symbol);
            }
        }

        return constDecleration;
    }


    @Override
    public VariableDeclaration visitVariableDecleration(AngularParser.VariableDeclerationContext ctx) {
        VariableDeclaration variableDeclaration = new VariableDeclaration();

        String declaredType = null;

        if (ctx.LET() != null) {
            declaredType = "let";
            variableDeclaration.setScope("let");
        } else if (ctx.VAR() != null) {
            declaredType = "var";
            variableDeclaration.setScope("var");
        } else {
            declaredType = "classVariable";
            variableDeclaration.setScope("classVariable");
        }


        String name = null;
        if (ctx.IDENTIFIER() != null) {
            name = ctx.IDENTIFIER().getText();
            variableDeclaration.setName(name);
        }


        AllOptions type = null;
        if (ctx.allOptions() != null) {
            type = visitAllOptions(ctx.allOptions());
            variableDeclaration.setType(type);
        }

        java.lang.Object value = null;
        if (ctx.allValues() != null) {
            value = visitAllValues(ctx.allValues());
            variableDeclaration.setValue(value);
        }

        if (ctx.SEMI() != null) {
            variableDeclaration.setSemi(true);
        }

        if (name != null) {
            if (currentScope.lookupLocal(name) != null) {
//                System.err.println("Semantic Error: Variable '" + name + "' is already declared in this scope.");
            } else {
                Symbol symbol = new Symbol();
                symbol.setName(name);
                symbol.setKind("variable");
                symbol.setDeclaredType(declaredType);
//                symbol.setMutable(!"const".equals(declaredType));
                symbol.setValue(value);
                symbol.setLine(ctx.getStart().getLine());

                currentScope.addSymbol(symbol);
            }
        }

        return variableDeclaration;
    }

    @Override
    public FunctionAssignDecleration visitFunctionAssignDecleration(AngularParser.FunctionAssignDeclerationContext ctx) {
        FunctionAssignDecleration functionAssignDecleration = new FunctionAssignDecleration();


        String declaredType = null;
        if (ctx.LET() != null) {
            declaredType = "let";
            functionAssignDecleration.setVariableType("let");
        } else if (ctx.VAR() != null) {
            declaredType = "var";
            functionAssignDecleration.setVariableType("var");
        } else if (ctx.CONST() != null) {
            declaredType = "const";
            functionAssignDecleration.setVariableType("const");
        }

        if (ctx.IDENTIFIER() != null) {
            String name = ctx.IDENTIFIER().getText();
            functionAssignDecleration.setIdentifier(name);

            Symbol symbol = new Symbol();
            symbol.setName(name);
            symbol.setKind("function");
            symbol.setDeclaredType(declaredType);
            symbol.setMutable(!"const".equals(declaredType));
            symbol.setLine(ctx.getStart().getLine());

            ValueFunctionDecleration valueFunction = (ValueFunctionDecleration) visitValueFunctionDecleration(ctx.valueFunctionDecleration());
            functionAssignDecleration.setValueFunctionDecleration(valueFunction);
            symbol.setValue(valueFunction);

            currentScope.addSymbol(symbol);
        }

        if (ctx.allOptions() != null) {
            AllOptions allOptions = visitAllOptions(ctx.allOptions());
            functionAssignDecleration.setAllOptions(allOptions);
        }

        return functionAssignDecleration;
    }


    @Override
    public ClassObjectDecleration visitClassObjectDecleration(AngularParser.ClassObjectDeclerationContext ctx) {
        ClassObjectDecleration classObjectDecleration = new ClassObjectDecleration();

        String declarationType = null;
        if (ctx.LET() != null) {
            declarationType = "let";
            classObjectDecleration.setDeclarationType("let");
        } else if (ctx.VAR() != null) {
            declarationType = "var";
            classObjectDecleration.setDeclarationType("var");
        } else if (ctx.CONST() != null) {
            declarationType = "const";
            classObjectDecleration.setDeclarationType("const");
        }

        String identifier = null;
        if (ctx.IDENTIFIER() != null) {
            identifier = ctx.IDENTIFIER().getText();
            classObjectDecleration.setIdentifier(identifier);
        }

        if (ctx.classValue() != null) {
            ClassValue classValue = (ClassValue) visit(ctx.classValue());
            classObjectDecleration.setClassValue(classValue);
        }

        if (identifier != null) {
            if (currentScope.lookupLocal(identifier) != null) {
//                System.err.println("Semantic Error: '" + identifier + "' is already declared in this scope.");
            } else {
                Symbol symbol = new Symbol();
                symbol.setName(identifier);
                symbol.setKind("class");
                symbol.setDeclaredType(declarationType);
                symbol.setValue(classObjectDecleration);
                symbol.setMutable(!"const".equals(declarationType));
                symbol.setLine(ctx.getStart().getLine());

                currentScope.addSymbol(symbol);
            }
        }

        return classObjectDecleration;
    }


    @Override
    public VariableDeclerationWithinClass visitVariableDeclerationWithinClass(AngularParser.VariableDeclerationWithinClassContext ctx) {
        VariableDeclerationWithinClass variable = new VariableDeclerationWithinClass();

        String identifier = null;
        if (ctx.IDENTIFIER() != null) {
            identifier = ctx.IDENTIFIER().getText();
            variable.setIdentifier(identifier);
        }

        AllOptions allOptions = null;
        if (ctx.allOptions() != null) {
            allOptions = (AllOptions) visit(ctx.allOptions());
            variable.setAllOptions(allOptions);
            if (ctx.NULL() != null) {
                variable.setNullable(true);
            }
        }

        AllValues allValues = null;
        if (ctx.allValues() != null) {
            allValues = (AllValues) visit(ctx.allValues());
            variable.setAllValues(allValues);
        }

        if (identifier != null) {
            if (currentScope.lookupLocal(identifier) != null) {
                // System.err.println("Semantic Error: Property '" + identifier + "' is already declared in this class scope.");
            } else {
                Symbol symbol = new Symbol();
                symbol.setName(identifier);
                symbol.setKind("classVariable");

                symbol.setDeclaredType(allOptions != null ? allOptions.toString() : "unknown");
                symbol.setValue(variable);

//                System.out.println(variable + " kkk");
                symbol.setMutable(true);


                int line = ctx.getStart().getLine();
                symbol.setLine(line);

                variable.setLine(line);

                currentScope.addSymbol(symbol);
            }
        }
        return variable;
    }


    @Override
    public EnumDecleration visitEnumDecleration(AngularParser.EnumDeclerationContext ctx) {
        EnumDecleration enumDeclaration = new EnumDecleration();

        String identifier = null;
        if (ctx.IDENTIFIER() != null) {
            identifier = ctx.IDENTIFIER().getText();
            enumDeclaration.setIdentifier(identifier);
        }

        List<EnumVariable> enumVariables = new ArrayList<>();
        for (AngularParser.EnumVariableContext variableCtx : ctx.enumVariable()) {
            EnumVariable enumVariable = (EnumVariable) visitEnumVariable(variableCtx);
            enumDeclaration.addEnumVariable(enumVariable);
            enumVariables.add(enumVariable);
        }

        if (identifier != null) {
            if (currentScope.lookupLocal(identifier) != null) {
//                System.err.println("Semantic Error: Enum '" + identifier + "' is already declared in this scope.");
            } else {
                Symbol symbol = new Symbol();
                symbol.setName(identifier);
                symbol.setKind("enum");
                symbol.setDeclaredType("enum");
                symbol.setValue(enumDeclaration);
                symbol.setMutable(false);
                symbol.setLine(ctx.getStart().getLine());

                currentScope.addSymbol(symbol);
            }
        }

        return enumDeclaration;
    }


    @Override
    public Route visitRouteDefinition(AngularParser.RouteDefinitionContext ctx) {
        Route route = new Route();

        Symbol routeSymbol = new Symbol();
        routeSymbol.setKind("Route");
        routeSymbol.setDeclaredType("AngularRoute");
        routeSymbol.setLine(ctx.start.getLine());

        for (AngularParser.RoutePropertyContext propCtx : ctx.routeProperty()) {
            visitRouteProperty(propCtx, route);
        }

        routeSymbol.setName(route.getPath() != null ? route.getPath() : "<empty>");
        routeSymbol.setValue(route);

        if (currentScope == globalScope) {
            globalScope.addSymbol(routeSymbol);
        } else {
            currentScope.addSymbol(routeSymbol);
        }

        SymbolTable routeScope = new SymbolTable(currentScope);
        routeScope.setScopeName("Route: " + routeSymbol.getName());
        currentScope.addChildScope(routeScope);

        SymbolTable prev = currentScope;
        currentScope = routeScope;

        if (!route.getChildren().isEmpty()) {
            SymbolTable childScope = new SymbolTable(currentScope);
            childScope.setScopeName("Route " + routeSymbol.getName());
            currentScope.addChildScope(childScope);
            routeSymbol.setValueType("scope");
            routeSymbol.setValue(childScope);
        }
        currentScope = prev;
        return route;
    }

    private void visitRouteProperty(AngularParser.RoutePropertyContext ctx, Route route) {
        if (ctx.PATH() != null) {
            String value = stripQuotes(ctx.STRING().getText());
            Symbol sym = new Symbol();
            sym.setName("path");
            sym.setKind("property");
            sym.setDeclaredType("string");
            sym.setValue(value);
            sym.setLine(ctx.getStart().getLine());
            currentScope.addSymbol(sym);
            route.setPath(value);
        } else if (ctx.COMPONENTR() != null) {
            String value = ctx.IDENTIFIER().getText();
            route.setComponentName(value);
            Symbol sym = new Symbol();
            sym.setName("component");
            sym.setKind("property");
            sym.setDeclaredType("Component");
            sym.setValue(value);
            sym.setLine(ctx.getStart().getLine());
            currentScope.addSymbol(sym);
        } else if (ctx.REDIRECTTO() != null) {
            String value = stripQuotes(ctx.STRING().getText());
            Symbol sym = new Symbol();
            sym.setName("redirectTo");
            sym.setKind("property");
            sym.setDeclaredType("string");
            sym.setValue(value);
            sym.setLine(ctx.getStart().getLine());
            currentScope.addSymbol(sym);
            route.setRedirectTo(value);
        } else if (ctx.PATHMATCH() != null) {
            String value = stripQuotes(ctx.STRING().getText());
            Symbol sym = new Symbol();
            sym.setName("pathMatch");
            sym.setKind("property");
            sym.setDeclaredType("enum PathMatch");
            sym.setValue(value);
            sym.setLine(ctx.getStart().getLine());
            currentScope.addSymbol(sym);
            if (value.equals("full")) {
                route.setPathMatch(Route.PathMatch.FULL);
            } else if (value.equals("prefix")) {
                route.setPathMatch(Route.PathMatch.PREFIX);
            } else {
                System.err.println("Error: Invalid pathMatch value '" + value +
                        "' at line " + ctx.start.getLine());
            }

        } else if (ctx.CHILDREN() != null) {
            for (AngularParser.RouteDefinitionContext childCtx : ctx.routeDefinition()) {
                Route child = visitRouteDefinition(childCtx);
                route.addChild(child);
            }
            Symbol sym = new Symbol();
            sym.setName("children");
            sym.setKind("property");
            sym.setDeclaredType("Route[]");
            sym.setValue(route.getChildren());
            sym.setLine(ctx.getStart().getLine());
            currentScope.addSymbol(sym);
        }
    }

    private String stripQuotes(String text) {
        return text.substring(1, text.length() - 1);
    }

    @Override
    public EnumVariable visitEnumVariable(AngularParser.EnumVariableContext ctx) {
        EnumVariable enumVariable = new EnumVariable();

        if (ctx.typeOptions() != null) {
            enumVariable.setTypeOptions((TypeOptions) visitTypeOptions(ctx.typeOptions()));
        }

        if (ctx.STRING() != null) {
            enumVariable.setValue(ctx.STRING().getText());
        } else if (ctx.NUMBER() != null) {
            enumVariable.setValue(String.valueOf(Double.parseDouble(ctx.NUMBER().getText())));
        } else if (ctx.IDENTIFIER() != null) {
            enumVariable.setValue(ctx.IDENTIFIER().getText());
        }

        return enumVariable;
    }

    @Override
    public FunctionVariable visitFunctionVariable(AngularParser.FunctionVariableContext ctx) {
        FunctionVariable functionVariable = new FunctionVariable();

        String identifier = ctx.IDENTIFIER().getText();
        functionVariable.setIdentifier(identifier);

        if (ctx.allOptions() != null) {
            AllOptions allOptions = (AllOptions) visit(ctx.allOptions());
            functionVariable.setAllOptions(allOptions);
        }

        if (ctx.allValues() != null) {
            AllValues allValues = (AllValues) visit(ctx.allValues());
            functionVariable.setAllValues(allValues);
        }

        Symbol symbol = new Symbol();
        symbol.setName(identifier);
        symbol.setKind("parameter");
        symbol.setDeclaredType("variable");
        symbol.setValue(functionVariable);
        symbol.setMutable(true);
        symbol.setLine(ctx.getStart().getLine());
        currentScope.addSymbol(symbol);

        return functionVariable;
    }

    @Override
    public FunctionDeclaration visitFunctionDecleration(AngularParser.FunctionDeclerationContext ctx) {
        String identifier = ctx.FUNCTION().getText();

        FunctionDeclaration functionDeclaration = new FunctionDeclaration();
        functionDeclaration.setIdentifier(identifier);

        SymbolTable previousScope = currentScope;
        SymbolTable functionScope = new SymbolTable(previousScope);
        previousScope.addChildScope(functionScope);
        currentScope = functionScope;

        if (ctx.baseFunctionDecleration() != null)
            functionDeclaration.setBaseFunctionDeclaration(
                    (BaseFunctionDecleration) visit(ctx.baseFunctionDecleration())
            );

        if (ctx.typeOptions() != null)
            functionDeclaration.setTypeOption(
                    (TypeOptions) visit(ctx.typeOptions())
            );

        currentScope = previousScope;

        Symbol functionSymbol = new Symbol();
        functionSymbol.setName(identifier);
        functionSymbol.setKind("function");
        functionSymbol.setDeclaredType("function");
        functionSymbol.setValue(functionDeclaration);
        functionSymbol.setLine(ctx.getStart().getLine());

        currentScope.addSymbol(functionSymbol);
//        System.out.println(currentScope +"kkkkkkkkkkkk");
        return functionDeclaration;
    }


    @Override
    public FunctionDeclerationWithinClass visitFunctionDeclerationWithinClass(AngularParser.FunctionDeclerationWithinClassContext ctx) {
        FunctionDeclerationWithinClass func = new FunctionDeclerationWithinClass();

        String functionName = ctx.IDENTIFIER().getText();
        func.setIdentifier(functionName);
        func.setFunction(true);

        if (ctx.typeOptions() != null) {
            TypeOptions typeOptions = (TypeOptions) visit(ctx.typeOptions());
            func.setTypeOptions(typeOptions);
        }

        AngularParser.BaseFunctionDeclerationContext baseCtx = ctx.baseFunctionDecleration();
        if (baseCtx != null) {
            BaseFunctionDecleration baseDecl = new BaseFunctionDecleration();
            baseDecl.setIdentifier(functionName);
            func.setBaseFunctionDecleration(baseDecl);

            SymbolTable previousScope = currentScope;
            SymbolTable functionScope = new SymbolTable(previousScope);
            functionScope.setScopeName(functionName);
            previousScope.addChildScope(functionScope);
            currentScope = functionScope;

            if (baseCtx.functionVariable() != null && !baseCtx.functionVariable().isEmpty()) {
                for (AngularParser.FunctionVariableContext paramCtx : baseCtx.functionVariable()) {
                    String paramName = paramCtx.IDENTIFIER().getText();
                    String paramType = (paramCtx.allOptions() != null) ? paramCtx.allOptions().getText() : "unknown";

                    Symbol paramSymbol = new Symbol();
                    paramSymbol.setName(paramName);
                    paramSymbol.setKind("parameter");
                    paramSymbol.setDeclaredType(paramType);
                    paramSymbol.setLine(paramCtx.getStart().getLine());
                    currentScope.addSymbol(paramSymbol);
                }
            }

            if (baseCtx.functionBody() != null) {
                visit(baseCtx.functionBody());
            }

            currentScope = previousScope;
        }

        return func;
    }


    @Override
    public BaseFunctionDecleration visitBaseFunctionDecleration(AngularParser.BaseFunctionDeclerationContext ctx) {
        BaseFunctionDecleration baseFunctionDeclaration = new BaseFunctionDecleration();


        for (AngularParser.AccessModifiersContext accessCtx : ctx.accessModifiers()) {
            AccessModifiers accessModifiers = (AccessModifiers) visit(accessCtx);
            baseFunctionDeclaration.addAccessModifier(accessModifiers);
        }

        for (AngularParser.FunctionVariableContext varCtx : ctx.functionVariable()) {
            FunctionVariable functionVariable = (FunctionVariable) visit(varCtx);
            baseFunctionDeclaration.addFunctionVariable(functionVariable);
        }

        if (ctx.allOptions() != null) {
            AllOptions allOptions = (AllOptions) visit(ctx.allOptions());
            baseFunctionDeclaration.setAllOptions(allOptions);
        }

        FunctionBody functionBody = (FunctionBody) visit(ctx.functionBody());
        baseFunctionDeclaration.setFunctionBody(functionBody);

        return baseFunctionDeclaration;
    }

    @Override
    public FunctionBody visitFunctionBody(AngularParser.FunctionBodyContext ctx) {
        FunctionBody functionBody = new FunctionBody();

        for (AngularParser.ConstDeclerationContext constCtx : ctx.constDecleration()) {
            ConstDecleration constDecleration = (ConstDecleration) visit(constCtx);
            functionBody.addStatement(constDecleration);
        }

        for (AngularParser.VariableDeclerationContext varCtx : ctx.variableDecleration()) {
            VariableDeclaration variableDecleration = (VariableDeclaration) visit(varCtx);
            functionBody.addStatement(variableDecleration);
        }

        for (AngularParser.EnumDeclerationContext enumCtx : ctx.enumDecleration()) {
            EnumDecleration enumDecleration = (EnumDecleration) visit(enumCtx);
            functionBody.addStatement(enumDecleration);
        }

        for (AngularParser.AssignValueContext assignCtx : ctx.assignValue()) {
            AssignValue assignValue = (AssignValue) visit(assignCtx);
            functionBody.addStatement(assignValue);
        }

        for (AngularParser.FunctionAssignDeclerationContext funcAssignCtx : ctx.functionAssignDecleration()) {
            FunctionAssignDecleration functionAssignDecleration = (FunctionAssignDecleration) visit(funcAssignCtx);
            functionBody.addStatement(functionAssignDecleration);
        }

        for (AngularParser.ReturnStatementContext returnCtx : ctx.returnStatement()) {
            ReturnStatement returnStatement = (ReturnStatement) visit(returnCtx);
            functionBody.addStatement(returnStatement);
        }

        for (AngularParser.ObjectFunctionContext objFuncCtx : ctx.objectFunction()) {
            ObjectFunction objectFunction = (ObjectFunction) visit(objFuncCtx);
            functionBody.addStatement(objectFunction);
        }

        for (AngularParser.FunctionCallContext funcCallCtx : ctx.functionCall()) {
            FunctionCall functionCall = (FunctionCall) visit(funcCallCtx);
            functionBody.addStatement(functionCall);
        }

        return functionBody;
    }


    @Override
    public ArrowFunction visitArrowFunction(AngularParser.ArrowFunctionContext ctx) {
        ArrowFunction arrowFunction = new ArrowFunction();

        SymbolTable previousScope = currentScope;
        currentScope = new SymbolTable(previousScope);

        if (ctx.functionVariable() != null) {
            for (AngularParser.FunctionVariableContext varCtx : ctx.functionVariable()) {
                FunctionVariable functionVariable = (FunctionVariable) visit(varCtx);
                arrowFunction.addFunctionVariable(functionVariable);
            }
        }

        if (ctx.allOptions() != null) {
            AllOptions allOptions = (AllOptions) visit(ctx.allOptions());
            arrowFunction.setAllOptions(allOptions);
        }

        if (ctx.allValues() != null) {
            AllValues allValues = (AllValues) visit(ctx.allValues());
            arrowFunction.setAllValues(allValues);
        } else if (ctx.expression() != null) {
            Expression expression = (Expression) visit(ctx.expression());
            arrowFunction.setExpression(expression);
        }

        currentScope = previousScope;
        return arrowFunction;
    }

    @Override
    public ValueFunctionDecleration visitValueFunctionDecleration(AngularParser.ValueFunctionDeclerationContext ctx) {
        ValueFunctionDecleration valueFunctionDecleration = new ValueFunctionDecleration();

        if (ctx.baseFunctionDecleration() != null) {
            BaseFunctionDecleration baseFunctionDecleration = (BaseFunctionDecleration) visit(ctx.baseFunctionDecleration());
            valueFunctionDecleration.setBaseFunctionDecleration(baseFunctionDecleration);
        }

        return valueFunctionDecleration;
    }


    @Override
    public ReturnDecleration visitReturnDecleration(AngularParser.ReturnDeclerationContext ctx) {
        ReturnDecleration returnDecleration = new ReturnDecleration();

        if (ctx.allValues() != null) {
            returnDecleration.setStatement(visitAllValues(ctx.allValues()));
        } else if (ctx.operatorDecleration() != null) {
            returnDecleration.setStatement(visitOperatorDecleration(ctx.operatorDecleration()));
        }

        return returnDecleration;
    }

    @Override
    public LogicOperations visitLogicOperations(AngularParser.LogicOperationsContext ctx) {
        LogicOperations logicOperations = new LogicOperations();

        if (ctx.LT() != null) {
            logicOperations.setOperator(ctx.LT().getText());
        } else if (ctx.GT() != null) {
            logicOperations.setOperator(ctx.GT().getText());
        } else if (ctx.EQ() != null) {
            logicOperations.setOperator(ctx.EQ().getText());
        } else if (ctx.STRICT_EQ() != null) {
            logicOperations.setOperator(ctx.STRICT_EQ().getText());
        } else if (ctx.NEQ() != null) {
            logicOperations.setOperator(ctx.NEQ().getText());
        } else if (ctx.STRICT_NEQ() != null) {
            logicOperations.setOperator(ctx.STRICT_NEQ().getText());
        }
        return logicOperations;
    }

    @Override
    public ArithmeticDecleration visitArithmeticDecleration(AngularParser.ArithmeticDeclerationContext ctx) {
        ArithmeticDecleration arithmeticDecleration = new ArithmeticDecleration();

        if (ctx.PLUS() != null) {
            arithmeticDecleration.setOperator(ctx.PLUS().getText());
        } else if (ctx.MINUS() != null) {
            arithmeticDecleration.setOperator(ctx.MINUS().getText());
        } else if (ctx.MUL() != null) {
            arithmeticDecleration.setOperator(ctx.MUL().getText());
        } else if (ctx.SLASH() != null) {
            arithmeticDecleration.setOperator(ctx.SLASH().getText());
        } else if (ctx.MOD() != null) {
            arithmeticDecleration.setOperator(ctx.MOD().getText());
        }

        return arithmeticDecleration;
    }

    @Override
    public Symbols visitSymbols(AngularParser.SymbolsContext ctx) {
        Symbols symbols = new Symbols();

        if (ctx.LPAREN() != null) {
            symbols.setSymbol(ctx.LPAREN().getText());
        } else if (ctx.RPAREN() != null) {
            symbols.setSymbol(ctx.RPAREN().getText());
        } else if (ctx.LBRACK() != null) {
            symbols.setSymbol(ctx.LBRACK().getText());
        } else if (ctx.RBRACK() != null) {
            symbols.setSymbol(ctx.RBRACK().getText());
        } else if (ctx.SEMI() != null) {
            symbols.setSymbol(ctx.SEMI().getText());
        } else if (ctx.COLON() != null) {
            symbols.setSymbol(ctx.COLON().getText());
        } else if (ctx.COMMA() != null) {
            symbols.setSymbol(ctx.COMMA().getText());
        } else if (ctx.DOT() != null) {
            symbols.setSymbol(ctx.DOT().getText());
        } else if (ctx.QUESTION() != null) {
            symbols.setSymbol(ctx.QUESTION().getText());
        } else if (ctx.AT() != null) {
            symbols.setSymbol(ctx.AT().getText());
        }

        return symbols;
    }

    @Override
    public Operator visitOperator(AngularParser.OperatorContext ctx) {
        Operator operator = new Operator();

        if (ctx.allValues() != null) {
            operator.setLeft(visitAllValues(ctx.allValues(0)));
        }

        if (ctx.logicOperations() != null) {
            operator.setLogic(visitLogicOperations(ctx.logicOperations()));

            if (ctx.allValues() != null) {
                operator.setRight(visitAllValues(ctx.allValues(1)));
            }
        }

        else if (ctx.arithmeticDecleration() != null) {
            Map<ArithmeticDecleration, AllValues> rightArithmetic = new HashMap<>();

            for (int i = 0; i < ctx.arithmeticDecleration().size(); i++) {
                rightArithmetic.put(
                        visitArithmeticDecleration(ctx.arithmeticDecleration(i)),
                        visitAllValues(ctx.allValues(i + 1))
                );
            }

            operator.setRightArithmetic(rightArithmetic);
        }

        return operator;
    }

    @Override
    public OperatorDecleration visitOperatorDecleration(AngularParser.OperatorDeclerationContext ctx) {
        OperatorDecleration operatorDecleration = new OperatorDecleration();

        if (ctx.operator() != null) {
            operatorDecleration.setOperator(visitOperator(ctx.operator()));
        }

        if (ctx.LPAREN() != null && ctx.RPAREN() != null) {
            operatorDecleration.setBrackets(true);
        }

        return operatorDecleration;
    }


    @Override
    public InterfaceDecleration visitInterfaceDecleration(AngularParser.InterfaceDeclerationContext ctx) {
        InterfaceDecleration interfaceDecleration = new InterfaceDecleration();

        String identifier = ctx.IDENTIFIER().getText();
        interfaceDecleration.setIdentifier(identifier);

//        if (currentScope.lookupLocal(identifier) != null) {
//            System.err.println("Semantic Error: Interface '" + identifier + "' is already declared in this scope.");
//        } else {
        Symbol interfaceSymbol = new Symbol();

        interfaceSymbol.setName(identifier);
        interfaceSymbol.setKind(ctx.INTERFACE().getText());
        interfaceSymbol.setDeclaredType(ctx.INTERFACE().getText());
        interfaceSymbol.setValue(interfaceDecleration);
        interfaceSymbol.setMutable(false);
        interfaceSymbol.setLine(ctx.getStart().getLine());

        currentScope.addSymbol(interfaceSymbol);


        SymbolTable previousScope = currentScope;

        SymbolTable interfaceScope = new SymbolTable(previousScope);
        interfaceScope.setScopeName("interface : " + identifier);
        currentScope = interfaceScope;
//        System.out.println(currentScope);

        for (AngularParser.InterfaceObjectContext objCtx : ctx.interfaceObject()) {
            InterfaceObject interfaceObject = (InterfaceObject) visitInterfaceObject(objCtx);
            interfaceDecleration.addInterfaceObject(interfaceObject);

            Symbol propSymbol = new Symbol();
            propSymbol.setName(interfaceObject.getIdentifier());
            propSymbol.setKind("property");
            propSymbol.setDeclaredType(interfaceObject.getTypeOptions().getType());
//            System.out.println(propSymbol.getDeclaredType());
            propSymbol.setValue(interfaceObject.getTypeOptions());
//            System.out.println(interfaceObject.getTypeOptions());
            propSymbol.setLine(ctx.getStart().getLine());

            currentScope.addSymbol(propSymbol);
//            System.out.println(propSymbol + " zzzzzzzz");
        }

        previousScope.addChildScope(currentScope);

        currentScope = previousScope;

        return interfaceDecleration;
    }


    @Override
    public InterfaceObject visitInterfaceObject(AngularParser.InterfaceObjectContext ctx) {
        InterfaceObject interfaceObject = new InterfaceObject();
        String name = ctx.IDENTIFIER().getText();
        interfaceObject.setIdentifier(name);

        TypeOptions typeOptions = (TypeOptions) visitTypeOptions(ctx.typeOptions());
        interfaceObject.setTypeOptions(typeOptions);

//        Symbol symbol = new Symbol();
//        symbol.setName(name);
//        symbol.setKind("property");
//        symbol.setDeclaredType("interface_property");
//        symbol.setValue(interfaceObject);
//        symbol.setValueType(typeOptions != null ? typeOptions.getType() : "unknown");
//        symbol.setLine(ctx.getStart().getLine());
//        symbol.setColumn(ctx.getStart().getCharPositionInLine());
//
//        currentScope.addSymbol(symbol);

        return interfaceObject;
    }


    @Override
    public ClassDecleration visitClassDecleration(AngularParser.ClassDeclerationContext ctx) {
        String identifier = ctx.IDENTIFIER(0).getText();
        String extendsIdentifier = (ctx.IDENTIFIER(1) != null) ? ctx.IDENTIFIER(1).getText() : "";
        ClassDecleration classDecleration = new ClassDecleration();
        classDecleration.setIdentifier(identifier);
        classDecleration.setExtendsIdentifier(extendsIdentifier);

        SymbolTable classScope = new SymbolTable(currentScope);
        classScope.setScopeName(identifier);
        currentScope.addChildScope(classScope);
        SymbolTable previousScope = currentScope;
        currentScope = classScope;


        for (AngularParser.ClassBodyContext bodyCtx : ctx.classBody()) {
            ClassBody classBody = (ClassBody) visit(bodyCtx);
            classDecleration.addProperty(classBody);
        }

        currentScope = previousScope;
        return classDecleration;
    }


    @Override
    public ClassBody visitClassBody(AngularParser.ClassBodyContext ctx) {
        ClassBody classBody = new ClassBody();
        Set<String> addedSymbols = new HashSet<>();


        // جميع عناصر الكلاس
        for (ParseTree child : ctx.children) {
            if (child instanceof AngularParser.VariableDeclerationWithinClassContext varCtx) {
                VariableDeclerationWithinClass var = (VariableDeclerationWithinClass) visit(varCtx);
                classBody.addVariableDecleration(var);

                String name = var.getIdentifier();
                if (name != null) {
                    addedSymbols.add(name);

                    Symbol symbol = new Symbol();
                    symbol.setName(name);
                    symbol.setKind("property");

                    String declaredType = "unknown";
                    if (varCtx.allOptions() != null) {
                        declaredType = varCtx.allOptions().getText();
                        symbol.setDeclaredType(declaredType);

                        if (declaredType.endsWith("[]")) {
                            symbol.setKind("array");
                        }
                    }

                    symbol.setLine(varCtx.getStart().getLine());

                    if (varCtx.allValues() != null) {
                        AllValues allValue = (AllValues) visit(varCtx.allValues());
                        symbol.setValue(allValue);
//                        System.out.println(symbol.getName() +"   "+symbol.getValue());
                    }

                    currentScope.addSymbol(symbol);
                }


            } else if (child instanceof AngularParser.FunctionDeclerationWithinClassContext funcCtx) {
                FunctionDeclerationWithinClass func = (FunctionDeclerationWithinClass) visit(funcCtx);
                classBody.addFunctionDecleration(func);

                String name = func.getIdentifier();
//                System.out.println("✅ Added function: " +func.getBaseFunctionDecleration().getAllOptions().getTypeName()+"lllll");

                if (name != null) {
                    addedSymbols.add(name);

                    Symbol symbol = new Symbol();
                    symbol.setName(name);
                    symbol.setKind("method");
                    symbol.setDeclaredType("function");
                    symbol.setValue(func);
                    symbol.setLine(funcCtx.getStart().getLine());


                    currentScope.addSymbol(symbol);
                }
            }
        }

        return classBody;
    }


    @Override
    public ModuleDecleration visitModuleDecleration(AngularParser.ModuleDeclerationContext ctx) {
        ModuleDecleration moduleDecleration = new ModuleDecleration();


        SymbolTable moduleScope = new SymbolTable(currentScope);
        moduleScope.setScopeName("Module: ");
        currentScope.addChildScope(moduleScope);

        SymbolTable previous = currentScope;
        currentScope = moduleScope;

        Symbol symbol = new Symbol();


        if (ctx.classDecleration() != null) {
            ClassDecleration classDecleration = visitClassDecleration(ctx.classDecleration());
            moduleDecleration.setDecleration(classDecleration);

            String identifier = classDecleration.getIdentifier();
            symbol.setName(identifier);
            symbol.setKind("Class");
            symbol.setDeclaredType(ctx.EXPORT() != null ? "export" : "default");
            symbol.setValue(classDecleration);
            symbol.setLine(ctx.getStart().getLine());
            globalScope.addSymbol(symbol);

            symbol.setName(identifier);
            symbol.setKind("Class");
            symbol.setDeclaredType(ctx.EXPORT() != null ? "export" : "default");
            symbol.setValue(classDecleration);
        }

        else if (ctx.interfaceDecleration() != null) {
            InterfaceDecleration interfaceDecleration = visitInterfaceDecleration(ctx.interfaceDecleration());
            moduleDecleration.setDecleration(interfaceDecleration);

            String identifier = interfaceDecleration.getIdentifier();

            symbol.setName(identifier);
            symbol.setKind("interface");
            symbol.setDeclaredType("interface");
            symbol.setValue(interfaceDecleration);
        }

        if (symbol.getName() != null) {
            symbol.setLine(ctx.getStart().getLine());
            currentScope.addSymbol(symbol);
        }

        currentScope = previous;
        return moduleDecleration;
    }


    @Override
    public ImportModule visitImportModule(AngularParser.ImportModuleContext ctx) {
        ImportModule importModule = new ImportModule();

        String identifier = ctx.IDENTIFIER() != null ? ctx.IDENTIFIER().getText() : "";
        String path = ctx.STRING() != null ? ctx.STRING().getText().replaceAll("^\"|\"$", "") : "";

        importModule.setIdentifier(identifier);
        importModule.setString(path);
        System.out.println(identifier + "    :  " + path);


        Symbol symbol = new Symbol();
        symbol.setName(identifier);
        symbol.setKind("import");
        symbol.setDeclaredType("module");
        symbol.setValue(path);
        symbol.setLine(ctx.getStart().getLine());
//                System.out.println(symbol );
        currentScope.addSymbol(symbol);

        return importModule;
    }


    @Override
    public ArrayOptions visitArrayOptions(AngularParser.ArrayOptionsContext ctx) {
        ArrayOptions arrayOptions = new ArrayOptions();
        if (ctx.typeOptions() != null) {
            arrayOptions.setTypeOptions(visitTypeOptions(ctx.typeOptions()));
        }
        if (ctx.ARRAY() != null) {
            arrayOptions.setArray(true);
        }
        return arrayOptions;
    }

    @Override
    public TupleOptions visitTupleOptions(AngularParser.TupleOptionsContext ctx) {
        TupleOptions tupleOptions = new TupleOptions();

        List<TypeOptions> values = new ArrayList<>();
        for (AngularParser.TypeOptionsContext valueCtx : ctx.typeOptions()) {
            TypeOptions type = (TypeOptions) visit(valueCtx);
            values.add(type);
        }

        tupleOptions.setTypeOptions(values);

        return tupleOptions;
    }

    @Override
    public TypeOptions visitTypeOptions(AngularParser.TypeOptionsContext ctx) {
        TypeOptions typeOptions = new TypeOptions();
        if (ctx == null) {
            return null;
        }
        if (ctx.NUMBER_DT() != null) {
            typeOptions.setType(ctx.NUMBER_DT().getText());
        } else if (ctx.STRING_DT() != null) {
            typeOptions.setType(ctx.STRING_DT().getText());
        } else if (ctx.BOOLEAN_DT() != null) {
            typeOptions.setType(ctx.BOOLEAN_DT().getText());
        } else if (ctx.IDENTIFIER() != null) {
            typeOptions.setType(ctx.IDENTIFIER().getText());
        }
        return typeOptions;
    }

    @Override
    public AllOptions visitAllOptions(AngularParser.AllOptionsContext ctx) {
        AllOptions option = new AllOptions();

        if (ctx.typeOptions() != null) {
            String type = ctx.typeOptions().getText();
            option.setOption(type);
            option.setTypeName(type);
        } else if (ctx.arrayOptions() != null) {
            AngularParser.ArrayOptionsContext arrayCtx = ctx.arrayOptions();

            if (arrayCtx.typeOptions() != null) {
                // pattern: type[]
                String type = arrayCtx.typeOptions().getText();
                option.setOption(type + "[]");
                option.setTypeName(type + "[]");
            } else if (arrayCtx.getText().startsWith("Array<")) {
                // pattern: Array<type>
                String text = arrayCtx.getText(); // e.g. Array<string>
                option.setOption(text);
                option.setTypeName(text);
            }
        } else if (ctx.tupleOptions() != null) {
            AngularParser.TupleOptionsContext tupleCtx = ctx.tupleOptions();

            List<String> types = new ArrayList<>();
            for (AngularParser.TypeOptionsContext typeCtx : tupleCtx.typeOptions()) {
                types.add(typeCtx.getText());
            }

            String joined = "[" + String.join(", ", types) + "]";
            option.setOption(joined);
            option.setTypeName(joined);
        } else {
            option.setOption("unknown");
            option.setTypeName("unknown");
        }

        return option;
    }


    @Override
    public ArrayValues visitArrayValues(AngularParser.ArrayValuesContext ctx) {
        ArrayValues arrayValues = new ArrayValues();

        List<AllValues> values = new ArrayList<>();
        for (AngularParser.AllValuesContext valueCtx : ctx.allValues()) {
            AllValues value = (AllValues) visit(valueCtx);
            values.add(value);
        }

        arrayValues.setValues(values);
        return arrayValues;
    }

    @Override
    public ValueOptions visitValueOptions(AngularParser.ValueOptionsContext ctx) {
        ValueOptions valueOptions = new ValueOptions();

        if (ctx.NUMBER() != null) {
            String numberText = ctx.NUMBER().getText();
            if (numberText.contains(".")) {
                valueOptions.setValue(Double.parseDouble(numberText));
            } else {
                valueOptions.setValue(Integer.parseInt(numberText));
            }
        } else if (ctx.STRING() != null) {
            String text = ctx.STRING().getText();
            valueOptions.setValue(text.substring(1, text.length() - 1));
        } else if (ctx.BOOLEAN() != null) {
            valueOptions.setValue(Boolean.parseBoolean(ctx.BOOLEAN().getText()));
        } else if (ctx.IDENTIFIER() != null) {
            valueOptions.setValue(ctx.IDENTIFIER().getText());
        }

        return valueOptions;
    }

    @Override
    public Object visitObject(AngularParser.ObjectContext ctx) {
        Object object = new Object();

        if (ctx.IDENTIFIER() != null) {
            object.setObjectName(ctx.IDENTIFIER().getText());
        } else if (ctx.assertionValue() != null) {
            object.setObjectName(visitAssertionValue(ctx.assertionValue()));
        } else if (ctx.THIS() != null) {
            object.setObjectName(ctx.THIS().getText());
        } else if (ctx.SUPER() != null) {
            object.setObjectName(ctx.SUPER().getText());
        }

        if (ctx.LPAREN() != null && ctx.RPAREN() != null) {
            object.setBrackets(true);
        }

        return object;
    }

    @Override
    public ObjectValue visitObjectValue(AngularParser.ObjectValueContext ctx) {
        ObjectValue objectValue = new ObjectValue();

        if (ctx.THIS() != null) {
            objectValue.setThisOrSuper(ctx.THIS().getText());
        } else if (ctx.SUPER() != null) {
            objectValue.setThisOrSuper(ctx.SUPER().getText());
        }

        if (ctx.object() != null) {
            objectValue.setObject(visitObject(ctx.object()));
        }

        if (ctx.IDENTIFIER() != null) {
            objectValue.setIdentifier(ctx.IDENTIFIER().getText());
        }

        return objectValue;
    }

    @Override
    public ObjectFunction visitObjectFunction(AngularParser.ObjectFunctionContext ctx) {
        ObjectFunction objectFunction = new ObjectFunction();

        if (ctx.THIS() != null) {
            objectFunction.setThisOrSuper(ctx.THIS().getText());
        } else if (ctx.SUPER() != null) {
            objectFunction.setThisOrSuper(ctx.SUPER().getText());
        }

        if (ctx.object() != null) {
            objectFunction.setObject(visitObject(ctx.object()));
        }

        if (ctx.IDENTIFIER() != null) {
            objectFunction.setIdentifier(ctx.IDENTIFIER().getText());
        }

        List<AllValues> values = new ArrayList<>();
        for (AngularParser.AllValuesContext valueCtx : ctx.allValues()) {
            AllValues allValue = (AllValues) visit(valueCtx);
            values.add(allValue);
        }
        objectFunction.setAllValues(values);

        return objectFunction;
    }

    @Override
    public AssertionValue visitAssertionValue(AngularParser.AssertionValueContext ctx) {
        AssertionValue assertionValue = new AssertionValue();

        if (ctx.IDENTIFIER() != null) {
            assertionValue.setIdentifier(ctx.IDENTIFIER().getText());
        }

        if (ctx.typeOptions() != null) {
            assertionValue.setTypeOptions(visitTypeOptions(ctx.typeOptions()));
        }

        if (ctx.AS() != null) {
            assertionValue.setAs(true);
        }

        return assertionValue;
    }

    @Override
    public AllValues visitAllValues(AngularParser.AllValuesContext ctx) {
        AllValues allValues = new AllValues();

        if (ctx.routeDefinition() != null) {
            allValues.setValue(visitRouteDefinition(ctx.routeDefinition()));
        }
        else if (ctx.json() != null) {
            allValues.setValue(visitJson(ctx.json()));
        } else if (ctx.valueOptions() != null) {
            allValues.setValue(visitValueOptions(ctx.valueOptions()));
        } else if (ctx.objectValue() != null) {
            allValues.setValue(visitObjectValue(ctx.objectValue()));
        } else if (ctx.objectFunction() != null) {
            allValues.setValue(visitObjectFunction(ctx.objectFunction()));
        } else if (ctx.arrayValues() != null) {
            allValues.setValue(visitArrayValues(ctx.arrayValues()));
        } else if (ctx.assertionValue() != null) {
            allValues.setValue(visitAssertionValue(ctx.assertionValue()));
        } else if (ctx.arrowFunction() != null) {
            allValues.setValue(visitArrowFunction(ctx.arrowFunction()));
        } else if (ctx.interfaceValues() != null) {
            allValues.setValue(visitInterfaceValues(ctx.interfaceValues()));
        } else if (ctx.expression() != null) {
            allValues.setValue(visitExpression(ctx.expression()));
        } else if (ctx.NULL() != null) {
            allValues.setValue(ctx.NULL().getText());
        }

        return allValues;
    }

    @Override
    public AssignValue visitAssignValue(AngularParser.AssignValueContext ctx) {
        AssignValue assignValue = new AssignValue();


        String variableName = null;

        if (ctx.IDENTIFIER() != null) {
            variableName = ctx.IDENTIFIER().getText();
            assignValue.setLeft(variableName);
        } else if (ctx.objectValue() != null) {
            ObjectValue obj = visitObjectValue(ctx.objectValue());
            assignValue.setLeft(obj);
        }

        if (ctx.allValues() != null) {
            AllValues rightValue = visitAllValues(ctx.allValues());
            assignValue.setRight(rightValue);

            if (variableName != null) {
                Symbol symbol = currentScope.lookup(variableName);

                if (symbol != null) {
                    symbol.setValue(rightValue);
                } else {
                    symbol = new Symbol();
                    symbol.setName(variableName);
                    symbol.setKind("variable");
                    symbol.setDeclaredType("array[]");
                    symbol.setValue(rightValue);

                    symbol.setLine(ctx.getStart().getLine());
//                    System.out.println(rightValue );
                    currentScope.addSymbol(symbol);
//                    System.out.println(" Added new variable by assignment: " + variableName);
//                    System.out.println(" Actual class of value: " + rightValue.getClass().getName());

                }
            }

        }

        return assignValue;
    }


    @Override
    public InterfaceValues visitInterfaceValues(AngularParser.InterfaceValuesContext ctx) {
        InterfaceValues interfaceValues = new InterfaceValues();

        for (AngularParser.InterfaceValueContext valueCtx : ctx.interfaceValue()) {
            InterfaceValue interfaceValue = (InterfaceValue) visitInterfaceValue(valueCtx);
            interfaceValues.addInterfaceValue(interfaceValue);
        }

        return interfaceValues;
    }

    @Override
    public InterfaceValue visitInterfaceValue(AngularParser.InterfaceValueContext ctx) {
        if (ctx.COLON() != null) {
            String identifier = ctx.IDENTIFIER().getText();
            AllValues allValues = (AllValues) visit(ctx.allValues());
            return new InterfaceValue(identifier, allValues);
        } else {
            ObjectFunction objectFunction = (ObjectFunction) visit(ctx.objectFunction());
            return new InterfaceValue(objectFunction);
        }
    }


    @Override
    public ClassValue visitClassValue(AngularParser.ClassValueContext ctx) {
        String identifier = ctx.IDENTIFIER().getText();
        List<AllValues> allValuesList = new ArrayList<>();

        for (AngularParser.AllValuesContext valueCtx : ctx.allValues()) {
            AllValues allValue = (AllValues) visit(valueCtx);
            allValuesList.add(allValue);
        }

        return new ClassValue(identifier, allValuesList);
    }


    @Override
    public ReturnStatement visitReturnStatement(AngularParser.ReturnStatementContext ctx) {
        ReturnStatement returnStatement = new ReturnStatement();

        if (ctx.expression() != null) {
            returnStatement.setExpression(visitExpression(ctx.expression()));
        }

        return returnStatement;
    }

    @Override
    public FunctionCall visitFunctionCall(AngularParser.FunctionCallContext ctx) {
        FunctionCall functionCall = new FunctionCall();

        if (ctx.IDENTIFIER() != null) {
            functionCall.setIdentifier(ctx.IDENTIFIER().getText());
        } else if (ctx.SUPER() != null) {
            functionCall.setIdentifier("super");
        }

        // Handle allValues (parameters passed to the function)
        if (ctx.allValues() != null) {
            for (AngularParser.AllValuesContext valueCtx : ctx.allValues()) {
                AllValues allValue = (AllValues) visit(valueCtx);
                functionCall.addAllValue(allValue);
            }
        }

        return functionCall;
    }


    @Override
    public Json visitJson(AngularParser.JsonContext ctx) {
        Json json = new Json();

        List<JsonBody> values = new ArrayList<>();
        for (AngularParser.JsonBodyContext valueCtx : ctx.jsonBody()) {
            JsonBody value = (JsonBody) visit(valueCtx);
            values.add(value);
        }

        json.setJsonsBodies(values);

        return json;
    }

    @Override
    public JsonBody visitJsonBody(AngularParser.JsonBodyContext ctx) {
        JsonBody jsonBody = new JsonBody();

        if (ctx.IDENTIFIER() != null) {
            jsonBody.setKey(ctx.IDENTIFIER().getText());
        }

        if (ctx.allValues() != null) {
            jsonBody.setValue(visitAllValues(ctx.allValues()));
        }

        return jsonBody;
    }

    @Override
    public Expression visitExpression(AngularParser.ExpressionContext ctx) {
        Expression expression = new Expression();

        if (ctx.stringLiteral() != null) {
            expression.setExpression(visitStringLiteral(ctx.stringLiteral()));
        } else if (ctx.STRING() != null) {
            expression.setExpression(ctx.STRING().getText());
        } else if (ctx.IDENTIFIER() != null) {
            expression.setExpression(ctx.IDENTIFIER().getText());
        } else if (ctx.additionExpression() != null) {
            expression.setExpression(visitAdditionExpression(ctx.additionExpression()));
        } else if (ctx.expression() != null) {
            expression.setExpression(visitExpression(ctx.expression()));
            if (ctx.LPAREN() != null && ctx.RPAREN() != null) {
                expression.setBrackets(true);
            }
        } else if (ctx.objectValue() != null) {
            expression.setExpression(visitObjectValue(ctx.objectValue()));
        } else if (ctx.arrayValues() != null) {
            expression.setExpression(visitArrayValues(ctx.arrayValues()));
        }

        return expression;
    }

    @Override
    public AdditionExpression visitAdditionExpression(AngularParser.AdditionExpressionContext ctx) {
        AdditionExpression additionExpression = new AdditionExpression();

        if (ctx.STRING() != null) {
            additionExpression.setLeftOperand(ctx.STRING().getText());
        } else if (ctx.IDENTIFIER() != null) {
            additionExpression.setLeftOperand(ctx.IDENTIFIER().getText());
        } else if (ctx.additionExpression() != null) {
            additionExpression.setLeftOperand(visitAdditionExpression(ctx.additionExpression()));
        }

        if (ctx.PLUS() != null) {
            additionExpression.setOperator(ctx.PLUS().getText());
        }

        if (ctx.expression() != null) {
            additionExpression.setRightOperand(visitExpression(ctx.expression()));
        }

        return additionExpression;
    }

    @Override
    public StringLiteral visitStringLiteral(AngularParser.StringLiteralContext ctx) {
        StringLiteral stringLiteral = new StringLiteral();

        List<LiteralExpression> values = new ArrayList<>();
        for (AngularParser.LiteralExpressionContext valueCtx : ctx.literalExpression()) {
            LiteralExpression literalExpression = (LiteralExpression) visit(valueCtx);
            values.add(literalExpression);
        }
        stringLiteral.setLiteralExpressions(values);

        return stringLiteral;
    }

    @Override
    public LiteralExpression visitLiteralExpression(AngularParser.LiteralExpressionContext ctx) {
        LiteralExpression literalExpression = new LiteralExpression();

        if (ctx.templateSubstitution() != null) {
            literalExpression.setExpression(visitTemplateSubstitution(ctx.templateSubstitution()));
        } else if (ctx.IDENTIFIER() != null) {
            literalExpression.setExpression(ctx.IDENTIFIER().getText());
        } else if (ctx.arithmeticDecleration() != null) {
            literalExpression.setExpression(visitArithmeticDecleration(ctx.arithmeticDecleration()));
        } else if (ctx.logicOperations() != null) {
            literalExpression.setExpression(visitLogicOperations(ctx.logicOperations()));
        } else if (ctx.symbols() != null) {
            literalExpression.setExpression(visitSymbols(ctx.symbols()));
        } else if (ctx.NUMBER() != null) {
            literalExpression.setExpression(ctx.NUMBER().getText());
        }

        return literalExpression;
    }

    @Override
    public TemplateSubstitution visitTemplateSubstitution(AngularParser.TemplateSubstitutionContext ctx) {
        TemplateSubstitution templateSubstitution = new TemplateSubstitution();

        if (ctx.expression() != null) {
            templateSubstitution.setExpression(visitExpression(ctx.expression()));
        }

        return templateSubstitution;
    }

    @Override
    public AccessModifiers visitAccessModifiers(AngularParser.AccessModifiersContext ctx) {
        AccessModifiers accessModifiers = new AccessModifiers();
        if (ctx.getText() != null) {
            accessModifiers.setModifier(ctx.getText());
        }
        return accessModifiers;
    }

    @Override
    public Component visitComponent(AngularParser.ComponentContext ctx) {
        Component component = new Component();
        Symbol componentSymbol = new Symbol();
        componentSymbol.setName(ctx.COMPONENT().getText());
        componentSymbol.setKind("component");
        componentSymbol.setDeclaredType("class");
        componentSymbol.setValue(component);
        componentSymbol.setLine(ctx.getStart().getLine());
//        componentSymbol.setInnerScope(currentScope);

        globalScope.addSymbol(componentSymbol);

        SymbolTable componentScope = new SymbolTable(currentScope);
        componentScope.setScopeName("Decorator : " + componentSymbol.getName());
        currentScope.addChildScope(componentScope);

        SymbolTable previousScope = currentScope;
        currentScope = componentScope;

        if (ctx.selector() != null) {
            component.setSelector(visitSelector(ctx.selector()));

            Symbol selectorSymbol = new Symbol();
            selectorSymbol.setName("selector");
            selectorSymbol.setKind("metadata");
            selectorSymbol.setDeclaredType("string");
            selectorSymbol.setValue(component.getSelector().getValue());
            selectorSymbol.setLine(ctx.selector().getStart().getLine());
            currentScope.addSymbol(selectorSymbol);
        }

        for (AngularParser.ComponentBodyContext bodyCtx : ctx.componentBody()) {
            ComponentBody componentBody = visitComponentBody(bodyCtx);

            Symbol bodySymbol = new Symbol();
            bodySymbol.setName(componentBody.getName());
            bodySymbol.setLine(bodyCtx.getStart().getLine());
            bodySymbol.setValue(componentBody.getValues());

            // استنتاج النوع
            List<String> values = componentBody.getValues();
            if (values.size() == 1) {
                String val = values.get(0);
                if (val.equals("true") || val.equals("false")) {
                    bodySymbol.setDeclaredType("boolean");
                } else if (val.matches("\".*\"") || val.startsWith("'")) {
                    bodySymbol.setDeclaredType("string");
                } else {
                    bodySymbol.setDeclaredType(bodyCtx.IDENTIFIER(1).getText());
                }
            } else {
                bodySymbol.setDeclaredType("list");
            }

            bodySymbol.setKind("property");
            currentScope.addSymbol(bodySymbol);
        }

        if (ctx.templateUrl() != null) {
            component.setTemplateUrl(visitTemplateUrl(ctx.templateUrl()));
            Symbol templateUrlSymbol = new Symbol();
            templateUrlSymbol.setName("templateUrl");
            templateUrlSymbol.setKind("html-template");
            templateUrlSymbol.setDeclaredType("string");
            templateUrlSymbol.setLine(ctx.templateUrl().getStart().getLine());
            currentScope.addSymbol(templateUrlSymbol);
        } else if (ctx.template() != null) {
            component.setTemplate(visitTemplate(ctx.template()));
            Symbol templateSymbol = new Symbol();
            templateSymbol.setName("template");
            templateSymbol.setKind("html-template");
            templateSymbol.setDeclaredType("html");
            templateSymbol.setLine(ctx.template().getStart().getLine());
            currentScope.addSymbol(templateSymbol);
        }

        if (ctx.styleUrls() != null) {
            component.setStyleUrls(visitStyleUrls(ctx.styleUrls()));
            Symbol styleUrlsSymbol = new Symbol();
            styleUrlsSymbol.setName("styleUrls");
            styleUrlsSymbol.setKind("css-style");
            styleUrlsSymbol.setDeclaredType("string[]");
            styleUrlsSymbol.setLine(ctx.styleUrls().getStart().getLine());
            currentScope.addSymbol(styleUrlsSymbol);
        } else if (ctx.styles() != null) {
            component.setStyles(visitStyles(ctx.styles()));
            Symbol stylesSymbol = new Symbol();
            stylesSymbol.setName("styles");
            stylesSymbol.setKind("css-style");
            stylesSymbol.setDeclaredType("css[]");
            stylesSymbol.setLine(ctx.styles().getStart().getLine());
            currentScope.addSymbol(stylesSymbol);
        }

        currentScope = previousScope;

        return component;
    }


    @Override
    public ComponentBody visitComponentBody(AngularParser.ComponentBodyContext ctx) {
        ComponentBody componentBody = new ComponentBody();

        if (ctx.IDENTIFIER(0) != null) {
            String name = ctx.IDENTIFIER(0).getText();
            componentBody.setName(name);

            List<String> values = new ArrayList<>();
            if (ctx.STRING() != null) {
                for (int i = 0; i < ctx.STRING().size(); i++) {
                    values.add(ctx.STRING(i).getText());
                }
            }
            if (ctx.IDENTIFIER(1) != null) {
                for (int i = 1; i < ctx.IDENTIFIER().size(); i++) {
                    values.add(ctx.IDENTIFIER(i).getText());
                }
            }
            if (ctx.BOOLEAN() != null) {
                for (int i = 0; i < ctx.BOOLEAN().size(); i++) {
                    values.add(ctx.BOOLEAN(i).getText());
                }
            }

            componentBody.setValues(values);

        }

        return componentBody;
    }


    @Override
    public Selector visitSelector(AngularParser.SelectorContext ctx) {
        Selector selector = new Selector();

        if (ctx.STRING() != null) {
            selector.setSelector(ctx.STRING().toString());
        }

        return selector;
    }

    @Override
    public Template visitTemplate(AngularParser.TemplateContext ctx) {
        Template template = new Template();

        if (ctx.html() != null) {
            template.setHtml(visitHtml(ctx.html()));
        }

        return template;
    }

    @Override
    public TemplateUrl visitTemplateUrl(AngularParser.TemplateUrlContext ctx) {
        TemplateUrl templateUrl = new TemplateUrl();

        if (ctx.STRING() != null) {
            templateUrl.setHtml(ctx.STRING().toString());
        }

        return templateUrl;
    }

    @Override
    public Style visitStyle(AngularParser.StyleContext ctx) {
        Style style = new Style();

        List<Css> values = new ArrayList<>();
        for (AngularParser.CssContext valueCtx : ctx.css()) {
            Css css = (Css) visit(valueCtx);
            values.add(css);
        }
        style.setStyles(values);

        return style;
    }

    @Override
    public Styles visitStyles(AngularParser.StylesContext ctx) {
        Styles styles = new Styles();

        List<Style> values = new ArrayList<>();
        for (AngularParser.StyleContext valueCtx : ctx.style()) {
            Style css = (Style) visit(valueCtx);
            values.add(css);
        }
        styles.setStyles(values);

        return styles;
    }

    @Override
    public StyleUrls visitStyleUrls(AngularParser.StyleUrlsContext ctx) {
        StyleUrls styleUrls = new StyleUrls();

        List<String> values = new ArrayList<>();
        for (int i = 1; i < ctx.STRING().size(); i++) {
            String string = ctx.STRING(i).toString();
            values.add(string);
        }
        styleUrls.setStyleUrls(values);

        return styleUrls;
    }

    @Override
    public Service visitService(AngularParser.ServiceContext ctx) {
        Service service = new Service();

        List<ComponentBody> values = new ArrayList<>();
        for (AngularParser.ComponentBodyContext valueCtx : ctx.componentBody()) {
            ComponentBody componentBody = (ComponentBody) visit(valueCtx);
            values.add(componentBody);
        }
        service.setComponentBodies(values);

        Symbol symbol = new Symbol();
        symbol.setName(ctx.INJECTABLE().getText());
        symbol.setKind("service");
        symbol.setDeclaredType("service");
        symbol.setMutable(false);
        symbol.setValue(service);
        symbol.setLine(ctx.start.getLine());

        currentScope.addSymbol(symbol);

        return service;
    }


    @Override
    public Html visitHtml(AngularParser.HtmlContext ctx) {
        Html html = new Html();

        List<HtmlElement> values = new ArrayList<>();
        for (AngularParser.HtmlElementContext valueCtx : ctx.htmlElement()) {
            HtmlElement htmlElement = (HtmlElement) visit(valueCtx);
            values.add(htmlElement);
        }
        html.setElements(values);

        return html;
    }

    @Override
    public HtmlElement visitHtmlElement(AngularParser.HtmlElementContext ctx) {
        HtmlElement htmlElement = new HtmlElement();

        if (ctx.htmlTag() != null) {
            Map<Integer, java.lang.Object> valuesWithIndexes = new TreeMap<>();
            if (ctx.htmlExpressions() != null) {
                for (AngularParser.HtmlExpressionsContext valueCtx : ctx.htmlExpressions()) {
                    HtmlExpressions htmlExpressions = (HtmlExpressions) visit(valueCtx);
                    Token divToken = valueCtx.getStart();
                    int index = divToken.getTokenIndex();
                    valuesWithIndexes.put(index, htmlExpressions);
                }
            }
            if (ctx.htmlElement() != null) {
                for (AngularParser.HtmlElementContext valueCtx : ctx.htmlElement()) {
                    HtmlElement htmlElementChild = (HtmlElement) visit(valueCtx);
                    Token divToken = valueCtx.getStart();
                    int index = divToken.getTokenIndex();
                    valuesWithIndexes.put(index, htmlElementChild);
                }
            }

            List<java.lang.Object> tagDataValues = new ArrayList<>();
            for (Map.Entry<Integer, java.lang.Object> entry : valuesWithIndexes.entrySet()) {
                tagDataValues.add(entry.getValue());
            }
            htmlElement.setExpressions(tagDataValues);

            if (ctx.closingHtmlTag() != null) {
                htmlElement.setTag(visitHtmlTag(ctx.htmlTag()));
                htmlElement.setClosingHtmlTag(visitClosingHtmlTag(ctx.closingHtmlTag()));
            } else if (ctx.selfClosingTag() != null) {
                htmlElement.setSelfClosingTag(visitSelfClosingTag(ctx.selfClosingTag()));
            }

        } else if (ctx.selfClosingTag() != null) {
            htmlElement.setSelfClosingTag(visitSelfClosingTag(ctx.selfClosingTag()));
        }

        String tagName = htmlElement.getTag() != null
                ? htmlElement.getTag().toString()
                : (htmlElement.getSelfClosingTag() != null
                ? htmlElement.getSelfClosingTag().getTag()
                : "anonymous_tag_" + ctx.getStart().getLine());

        Symbol symbol = new Symbol();
        symbol.setName(tagName);
        if (htmlElement.getSelfClosingTag() != null) {
            symbol.setKind("self-closing-html-tag");
        } else {
            symbol.setKind("html-tag");
        }
        symbol.setValue(htmlElement);
        symbol.setLine(ctx.getStart().getLine());

        currentScope.addSymbol(symbol);

        return htmlElement;
    }


    @Override
    public HtmlTag visitHtmlTag(AngularParser.HtmlTagContext ctx) {
        HtmlTag htmlTag = new HtmlTag();

        if (ctx.IDENTIFIER() != null) {
            htmlTag.setTag(ctx.IDENTIFIER().getText());
        }

        Map<Integer, java.lang.Object> valuesWithIndexes = new TreeMap<>();
        if (ctx.htmlTemplateType() != null) {
            for (AngularParser.HtmlTemplateTypeContext valueCtx : ctx.htmlTemplateType()) {
                HtmlTemplateType htmlTemplateType = (HtmlTemplateType) visit(valueCtx);

                Token divToken = valueCtx.getStart();
                int index = divToken.getTokenIndex();

                valuesWithIndexes.put(index, htmlTemplateType);
            }
        }
        if (ctx.htmlTagData() != null) {
            for (AngularParser.HtmlTagDataContext valueCtx : ctx.htmlTagData()) {
                HtmlTagData htmlTagData = (HtmlTagData) visit(valueCtx);

                Token divToken = valueCtx.getStart();
                int index = divToken.getTokenIndex();

                valuesWithIndexes.put(index, htmlTagData);
            }
        }

        List<java.lang.Object> tagDataValues = new ArrayList<>();
        for (Map.Entry<Integer, java.lang.Object> entry : valuesWithIndexes.entrySet()) {
            tagDataValues.add(entry.getValue());
        }
        htmlTag.setTagData(tagDataValues);

        return htmlTag;
    }

    @Override
    public ClosingHtmlTag visitClosingHtmlTag(AngularParser.ClosingHtmlTagContext ctx) {
        ClosingHtmlTag closingHtmlTag = new ClosingHtmlTag();

        if (ctx.IDENTIFIER() != null) {
            closingHtmlTag.setTag(ctx.IDENTIFIER().getText());
        }

        return closingHtmlTag;
    }

    @Override
    public SelfClosingTag visitSelfClosingTag(AngularParser.SelfClosingTagContext ctx) {
        SelfClosingTag selfClosingTag = new SelfClosingTag();

        if (ctx.IDENTIFIER() != null) {
            selfClosingTag.setTag(ctx.IDENTIFIER().getText());
        }

        Map<Integer, java.lang.Object> valuesWithIndexes = new TreeMap<>();
        if (ctx.htmlTemplateType() != null) {
            for (AngularParser.HtmlTemplateTypeContext valueCtx : ctx.htmlTemplateType()) {
                HtmlTemplateType htmlTemplateType = (HtmlTemplateType) visit(valueCtx);

                Token divToken = valueCtx.getStart();
                int index = divToken.getTokenIndex();

                valuesWithIndexes.put(index, htmlTemplateType);
            }
        }
        if (ctx.htmlTagData() != null) {
            for (AngularParser.HtmlTagDataContext valueCtx : ctx.htmlTagData()) {
                HtmlTagData htmlTagData = (HtmlTagData) visit(valueCtx);

                Token divToken = valueCtx.getStart();
                int index = divToken.getTokenIndex();

                valuesWithIndexes.put(index, htmlTagData);
            }
        }

        List<java.lang.Object> tagDataValues = new ArrayList<>();
        for (Map.Entry<Integer, java.lang.Object> entry : valuesWithIndexes.entrySet()) {
            tagDataValues.add(entry.getValue());
        }
        selfClosingTag.setTagData(tagDataValues);

        if (ctx.SLASH() != null) {
            selfClosingTag.setDiv(true);
        }

        return selfClosingTag;
    }

    @Override
    public HtmlTemplateType visitHtmlTemplateType(AngularParser.HtmlTemplateTypeContext ctx) {
        HtmlTemplateType htmlTemplateType = new HtmlTemplateType();

        if (ctx.NG_IF() != null) {
            htmlTemplateType.setKey(ctx.NG_IF().getText());
            if (ctx.expression(0) != null) {
                htmlTemplateType.setValue(visitExpression(ctx.expression(0)));
            }
        } else if (ctx.NG_FOR() != null) {
            htmlTemplateType.setKey(ctx.NG_FOR().getText());
            if (ctx.expression(0) != null) {
                htmlTemplateType.setValue(visitExpression(ctx.expression(0)));
            }
        } else if (ctx.LPAREN() != null && ctx.RPAREN() != null) {
            htmlTemplateType.setBrackets(true);
            if (ctx.expression(0) != null) {
                htmlTemplateType.setKey(visitExpression(ctx.expression(0)));
            }
            if (ctx.expression(1) != null) {
                htmlTemplateType.setValue(visitExpression(ctx.expression(1)));
            }
        }

        return htmlTemplateType;
    }

    @Override
    public HtmlDataBinding visitHtmlDataBinding(AngularParser.HtmlDataBindingContext ctx) {
        HtmlDataBinding htmlDataBinding = new HtmlDataBinding();

        List<Expression> values = new ArrayList<>();
        for (AngularParser.ExpressionContext valueCtx : ctx.expression()) {
            Expression expression = (Expression) visit(valueCtx);
            values.add(expression);
        }
        htmlDataBinding.setExpressions(values);

        return htmlDataBinding;
    }

    @Override
    public HtmlTagData visitHtmlTagData(AngularParser.HtmlTagDataContext ctx) {
        HtmlTagData htmlTagData = new HtmlTagData();

        if (ctx.PROPERTY_BINDING() != null) {
            htmlTagData.setKey(ctx.PROPERTY_BINDING().getText());
        } else if (ctx.CLASS() != null) {
            htmlTagData.setKey(ctx.CLASS().getText());
        } else if (ctx.IDENTIFIER() != null) {
            htmlTagData.setKey(ctx.IDENTIFIER().getText());
        }

        if (ctx.STRING() != null) {
            htmlTagData.setValue(ctx.STRING().getText());
        }

        return htmlTagData;
    }

    @Override
    public HtmlExpressions visitHtmlExpressions(AngularParser.HtmlExpressionsContext ctx) {
        HtmlExpressions htmlExpressions = new HtmlExpressions();

        if (ctx.ARABIC() != null) {
            htmlExpressions.setExpression(ctx.ARABIC().getText());
        } else if (ctx.IDENTIFIER() != null) {
            htmlExpressions.setExpression(ctx.IDENTIFIER().getText());
        } else if (ctx.NUMBER() != null) {
            htmlExpressions.setExpression(ctx.NUMBER().getText());
        } else if (ctx.htmlExpressions(0) != null) {
            htmlExpressions.setExpression(visitHtmlExpressions(ctx.htmlExpressions(0)));
            if (ctx.LPAREN() != null && ctx.RPAREN() != null) {
                htmlExpressions.setBrackets(true);
            } else if (ctx.htmlExpressions(1) != null) {
                htmlExpressions.setHtmlExpression(visitHtmlExpressions(ctx.htmlExpressions(1)));
            }
        } else if (ctx.htmlDataBinding() != null) {
            htmlExpressions.setExpression(visitHtmlDataBinding(ctx.htmlDataBinding()));
        }

        if (ctx.COLON() != null) {
            htmlExpressions.setColon(true);
        }

        return htmlExpressions;
    }

    @Override
    public CssKey visitCssKey(AngularParser.CssKeyContext ctx) {
        CssKey cssKey = new CssKey();
        //css class
        if (ctx.getText() != null) {
            cssKey.setName(ctx.getText());
        }
        return cssKey;
    }

    @Override
    public CssValue visitCssValue(AngularParser.CssValueContext ctx) {
        CssValue cssValue = new CssValue();
        //css class
        if (ctx.getText() != null) {
            cssValue.setValue(ctx.getText());
        }
        return cssValue;
    }

    @Override
    public CssSelector visitCssSelector(AngularParser.CssSelectorContext ctx) {
        CssSelector cssSelector = new CssSelector();
        CssKey cssKey = new CssKey();
        if (ctx.getText() != null) {
            cssKey.setName(ctx.getText());
        }
        //css name
        cssSelector.setName(cssKey);
        return cssSelector;
    }

    @Override
    public CssKeyValue visitCssKeyValue(AngularParser.CssKeyValueContext ctx) {
        CssKeyValue cssKeyValue = new CssKeyValue();

        CssKey key = (CssKey) visit(ctx.cssKey());
        cssKeyValue.setKey(key);

        List<CssValue> values = new ArrayList<>();
        for (AngularParser.CssValueContext valueCtx : ctx.cssValue()) {
            CssValue cssValue = (CssValue) visit(valueCtx);
            values.add(cssValue);
        }

        cssKeyValue.setValues(values);

        return cssKeyValue;
    }

    @Override
    public Css visitCss(AngularParser.CssContext ctx) {
        Css css = new Css();

        List<CssSelector> selectors = new ArrayList<>();
        for (AngularParser.CssSelectorContext selectorCtx : ctx.cssSelector()) {
            CssSelector selector = (CssSelector) visit(selectorCtx);
            selectors.add(selector);
        }
        css.setSelectors(selectors);

        List<CssKeyValue> keysAndValues = new ArrayList<>();
        for (AngularParser.CssKeyValueContext keyValueCtx : ctx.cssKeyValue()) {
            CssKeyValue keyValue = (CssKeyValue) visit(keyValueCtx);
            keysAndValues.add(keyValue);
        }
        css.setKeysAndValues(keysAndValues);

        for (CssSelector selector : selectors) {
            String name = selector.getName().getName();

            Symbol symbol = new Symbol();
            symbol.setName(name);
            symbol.setValue(css);
            symbol.setDeclaredType("css");

            symbol.setLine(ctx.getStart().getLine());

            if (name != null && !name.isEmpty()) {
                char prefix = name.charAt(0);
                if (prefix == '#') {
                    symbol.setKind("css-id");
                } else if (prefix == '.') {
                    symbol.setKind("css-class");
                } else {
                    symbol.setKind("css-tag");
                }
            } else {
                symbol.setKind("css-unknown");
            }

            currentScope.addSymbol(symbol);
        }


        return css;
    }


//    @Override
//    public Object visitIfStatement(AngularParser.IfStatementContext ctx) {
//        // بناء تمثيل AST لجملة if
//        IfStatement ifStmt = new IfStatement();
//
//        ifStmt.setCondition(visit(ctx.expression()));
//
//        ifStmt.setIfBlock(visit(ctx.block(0)));
//
//        if (ctx.ELSE() != null) {
//            if (ctx.IF() != null) {
//                ifStmt.setElseBlock(visit(ctx.IF()));
//            } else if (ctx.block(1) != null) {
//                ifStmt.setElseBlock(visit(ctx.block(1)));
//            }
//        }
//        return ifStmt;
//    }
//
//    @Override
//    public Object visitForStatement(AngularParser.ForStatementContext ctx) {
//        ForStatement forStmt = new ForStatement();
//
//        if (ctx.forInit() != null) {
//            forStmt.setInit(visit(ctx.forInit()));
//        }
//
//        if (ctx.expression(0) != null) {
//            forStmt.setCondition(visit(ctx.expression(0)));
//        }
//
//        if (ctx.expression(1) != null) {
//            forStmt.setUpdate(visit(ctx.expression(1)));
//        }
//
//        forStmt.setBlock(visit(ctx.block()));
//
//        return forStmt;
//    }
//
//    @Override
//    public Object visitWhileStatement(AngularParser.WhileStatementContext ctx) {
//        WhileStatement whileStmt = new WhileStatement();
//        whileStmt.setCondition(visit(ctx.expression()));
//        whileStmt.setBlock(visit(ctx.block()));
//        return whileStmt;
//    }
//
//    @Override
//    public Object visitDoWhileStatement(AngularParser.DoWhileStatementContext ctx) {
//        DoWhileStatement doWhileStmt = new DoWhileStatement();
//        doWhileStmt.setBlock(visit(ctx.block()));
//        doWhileStmt.setCondition(visit(ctx.expression()));
//        return doWhileStmt;
//    }
//
//    @Override
//    public Object visitTryCatchStatement(AngularParser.TryCatchStatementContext ctx) {
//        TryCatchStatement tryCatch = new TryCatchStatement();
//        tryCatch.setTryBlock(visit(ctx.block(0)));
//
//        if (ctx.catchClause() != null) {
//            tryCatch.setCatchBlock(visit(ctx.catchClause()));
//        }
//        if (ctx.finallyClause() != null) {
//            tryCatch.setFinallyBlock(visit(ctx.finallyClause()));
//        }
//        return tryCatch;
//    }
//
//    @Override
//    public Object visitCatchClause(AngularParser.CatchClauseContext ctx) {
//        CatchClause catchClause = new CatchClause();
//        catchClause.setExceptionName(ctx.IDENTIFIER().getText());
//        catchClause.setBlock(visit(ctx.block()));
//        return catchClause;
//    }
//
//    @Override
//    public Object visitFinallyClause(AngularParser.FinallyClauseContext ctx) {
//        return visit(ctx.block());
//    }
//
//    @Override
//    public Object visitThrowStatement(AngularParser.ThrowStatementContext ctx) {
//        ThrowStatement throwStmt = new ThrowStatement();
//        throwStmt.setExpression(visit(ctx.expression()));
//        return throwStmt;
//    }
//
//    @Override
//    public Object visitAbstractDeclaration(AngularParser.AbstractDeclarationContext ctx) {
//        AbstractDeclaration abstractDecl = new AbstractDeclaration();
//
//        if (ctx.classDecleration() != null) {
//            abstractDecl.setClassDecleration((ClassDecleration) visit(ctx.classDecleration()));
//        } else if (ctx.functionDecleration() != null) {
//            abstractDecl.setFunctionDecleration((FunctionDeclaration) visit(ctx.functionDecleration()));
//        }
//        return abstractDecl;
//    }
//
//    // ... أضف visit للـ block إذا تريد (غالباً ترجع قائمة statements أو كائن Block)
//    @Override
//    public Object visitBlock(AngularParser.BlockContext ctx) {
//        List<Object> stmts = new java.util.ArrayList<>();
//        for (AngularParser.StatementContext stmtCtx : ctx.statement()) {
//            stmts.add(visit(stmtCtx));
//        }
//        return new Block(stmts);
//    }


//    public SymbolTable getRootScope() {
//        SymbolTable root = currentScope;
//        while (root.getParent() != null) {
//            root = root.getParent();
//        }
//        return root;
//    }

    public SymbolTable getRootScope() {
        return globalScope;
    }

    public SymbolTable getCurrentScope() {
        return currentScope;
    }

}
