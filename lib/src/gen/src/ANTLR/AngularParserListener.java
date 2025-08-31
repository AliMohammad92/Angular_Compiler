// Generated from C:/Users/Ali/Desktop/Compiler_Angular/lib/src/ANTLR/AngularParser.g4 by ANTLR 4.13.2
package src.gen.src.ANTLR;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link AngularParser}.
 */
public interface AngularParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link AngularParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterInstruction(AngularParser.InstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitInstruction(AngularParser.InstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(AngularParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(AngularParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(AngularParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(AngularParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void enterForLoop(AngularParser.ForLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#forLoop}.
	 * @param ctx the parse tree
	 */
	void exitForLoop(AngularParser.ForLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInit(AngularParser.ForInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInit(AngularParser.ForInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void enterForUpdate(AngularParser.ForUpdateContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#forUpdate}.
	 * @param ctx the parse tree
	 */
	void exitForUpdate(AngularParser.ForUpdateContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void enterWhileLoop(AngularParser.WhileLoopContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#whileLoop}.
	 * @param ctx the parse tree
	 */
	void exitWhileLoop(AngularParser.WhileLoopContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatement(AngularParser.SwitchStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatement(AngularParser.SwitchStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#switchCase}.
	 * @param ctx the parse tree
	 */
	void enterSwitchCase(AngularParser.SwitchCaseContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#switchCase}.
	 * @param ctx the parse tree
	 */
	void exitSwitchCase(AngularParser.SwitchCaseContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#switchDefault}.
	 * @param ctx the parse tree
	 */
	void enterSwitchDefault(AngularParser.SwitchDefaultContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#switchDefault}.
	 * @param ctx the parse tree
	 */
	void exitSwitchDefault(AngularParser.SwitchDefaultContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(AngularParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(AngularParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#constDecleration}.
	 * @param ctx the parse tree
	 */
	void enterConstDecleration(AngularParser.ConstDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#constDecleration}.
	 * @param ctx the parse tree
	 */
	void exitConstDecleration(AngularParser.ConstDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#variableDecleration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDecleration(AngularParser.VariableDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#variableDecleration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDecleration(AngularParser.VariableDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#variableDeclerationWithinClass}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclerationWithinClass(AngularParser.VariableDeclerationWithinClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#variableDeclerationWithinClass}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclerationWithinClass(AngularParser.VariableDeclerationWithinClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#enumDecleration}.
	 * @param ctx the parse tree
	 */
	void enterEnumDecleration(AngularParser.EnumDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#enumDecleration}.
	 * @param ctx the parse tree
	 */
	void exitEnumDecleration(AngularParser.EnumDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#enumVariable}.
	 * @param ctx the parse tree
	 */
	void enterEnumVariable(AngularParser.EnumVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#enumVariable}.
	 * @param ctx the parse tree
	 */
	void exitEnumVariable(AngularParser.EnumVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#functionAssignDecleration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionAssignDecleration(AngularParser.FunctionAssignDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#functionAssignDecleration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionAssignDecleration(AngularParser.FunctionAssignDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#functionVariable}.
	 * @param ctx the parse tree
	 */
	void enterFunctionVariable(AngularParser.FunctionVariableContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#functionVariable}.
	 * @param ctx the parse tree
	 */
	void exitFunctionVariable(AngularParser.FunctionVariableContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#functionDecleration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDecleration(AngularParser.FunctionDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#functionDecleration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDecleration(AngularParser.FunctionDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#functionDeclerationWithinClass}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclerationWithinClass(AngularParser.FunctionDeclerationWithinClassContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#functionDeclerationWithinClass}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclerationWithinClass(AngularParser.FunctionDeclerationWithinClassContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#baseFunctionDecleration}.
	 * @param ctx the parse tree
	 */
	void enterBaseFunctionDecleration(AngularParser.BaseFunctionDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#baseFunctionDecleration}.
	 * @param ctx the parse tree
	 */
	void exitBaseFunctionDecleration(AngularParser.BaseFunctionDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void enterFunctionBody(AngularParser.FunctionBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#functionBody}.
	 * @param ctx the parse tree
	 */
	void exitFunctionBody(AngularParser.FunctionBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#routeDefinition}.
	 * @param ctx the parse tree
	 */
	void enterRouteDefinition(AngularParser.RouteDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#routeDefinition}.
	 * @param ctx the parse tree
	 */
	void exitRouteDefinition(AngularParser.RouteDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#routeProperty}.
	 * @param ctx the parse tree
	 */
	void enterRouteProperty(AngularParser.RoutePropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#routeProperty}.
	 * @param ctx the parse tree
	 */
	void exitRouteProperty(AngularParser.RoutePropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunction(AngularParser.ArrowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunction(AngularParser.ArrowFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#valueFunctionDecleration}.
	 * @param ctx the parse tree
	 */
	void enterValueFunctionDecleration(AngularParser.ValueFunctionDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#valueFunctionDecleration}.
	 * @param ctx the parse tree
	 */
	void exitValueFunctionDecleration(AngularParser.ValueFunctionDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#returnDecleration}.
	 * @param ctx the parse tree
	 */
	void enterReturnDecleration(AngularParser.ReturnDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#returnDecleration}.
	 * @param ctx the parse tree
	 */
	void exitReturnDecleration(AngularParser.ReturnDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#logicOperations}.
	 * @param ctx the parse tree
	 */
	void enterLogicOperations(AngularParser.LogicOperationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#logicOperations}.
	 * @param ctx the parse tree
	 */
	void exitLogicOperations(AngularParser.LogicOperationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#arithmeticDecleration}.
	 * @param ctx the parse tree
	 */
	void enterArithmeticDecleration(AngularParser.ArithmeticDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#arithmeticDecleration}.
	 * @param ctx the parse tree
	 */
	void exitArithmeticDecleration(AngularParser.ArithmeticDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#symbols}.
	 * @param ctx the parse tree
	 */
	void enterSymbols(AngularParser.SymbolsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#symbols}.
	 * @param ctx the parse tree
	 */
	void exitSymbols(AngularParser.SymbolsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterOperator(AngularParser.OperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitOperator(AngularParser.OperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#operatorDecleration}.
	 * @param ctx the parse tree
	 */
	void enterOperatorDecleration(AngularParser.OperatorDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#operatorDecleration}.
	 * @param ctx the parse tree
	 */
	void exitOperatorDecleration(AngularParser.OperatorDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#interfaceDecleration}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceDecleration(AngularParser.InterfaceDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#interfaceDecleration}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceDecleration(AngularParser.InterfaceDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#interfaceObject}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceObject(AngularParser.InterfaceObjectContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#interfaceObject}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceObject(AngularParser.InterfaceObjectContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#classObjectDecleration}.
	 * @param ctx the parse tree
	 */
	void enterClassObjectDecleration(AngularParser.ClassObjectDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#classObjectDecleration}.
	 * @param ctx the parse tree
	 */
	void exitClassObjectDecleration(AngularParser.ClassObjectDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#classDecleration}.
	 * @param ctx the parse tree
	 */
	void enterClassDecleration(AngularParser.ClassDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#classDecleration}.
	 * @param ctx the parse tree
	 */
	void exitClassDecleration(AngularParser.ClassDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(AngularParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(AngularParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#moduleDecleration}.
	 * @param ctx the parse tree
	 */
	void enterModuleDecleration(AngularParser.ModuleDeclerationContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#moduleDecleration}.
	 * @param ctx the parse tree
	 */
	void exitModuleDecleration(AngularParser.ModuleDeclerationContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#importModule}.
	 * @param ctx the parse tree
	 */
	void enterImportModule(AngularParser.ImportModuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#importModule}.
	 * @param ctx the parse tree
	 */
	void exitImportModule(AngularParser.ImportModuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#arrayOptions}.
	 * @param ctx the parse tree
	 */
	void enterArrayOptions(AngularParser.ArrayOptionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#arrayOptions}.
	 * @param ctx the parse tree
	 */
	void exitArrayOptions(AngularParser.ArrayOptionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#tupleOptions}.
	 * @param ctx the parse tree
	 */
	void enterTupleOptions(AngularParser.TupleOptionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#tupleOptions}.
	 * @param ctx the parse tree
	 */
	void exitTupleOptions(AngularParser.TupleOptionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#typeOptions}.
	 * @param ctx the parse tree
	 */
	void enterTypeOptions(AngularParser.TypeOptionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#typeOptions}.
	 * @param ctx the parse tree
	 */
	void exitTypeOptions(AngularParser.TypeOptionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#allOptions}.
	 * @param ctx the parse tree
	 */
	void enterAllOptions(AngularParser.AllOptionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#allOptions}.
	 * @param ctx the parse tree
	 */
	void exitAllOptions(AngularParser.AllOptionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#arrayValues}.
	 * @param ctx the parse tree
	 */
	void enterArrayValues(AngularParser.ArrayValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#arrayValues}.
	 * @param ctx the parse tree
	 */
	void exitArrayValues(AngularParser.ArrayValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#valueOptions}.
	 * @param ctx the parse tree
	 */
	void enterValueOptions(AngularParser.ValueOptionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#valueOptions}.
	 * @param ctx the parse tree
	 */
	void exitValueOptions(AngularParser.ValueOptionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#object}.
	 * @param ctx the parse tree
	 */
	void enterObject(AngularParser.ObjectContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#object}.
	 * @param ctx the parse tree
	 */
	void exitObject(AngularParser.ObjectContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#objectValue}.
	 * @param ctx the parse tree
	 */
	void enterObjectValue(AngularParser.ObjectValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#objectValue}.
	 * @param ctx the parse tree
	 */
	void exitObjectValue(AngularParser.ObjectValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#objectFunction}.
	 * @param ctx the parse tree
	 */
	void enterObjectFunction(AngularParser.ObjectFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#objectFunction}.
	 * @param ctx the parse tree
	 */
	void exitObjectFunction(AngularParser.ObjectFunctionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#assertionValue}.
	 * @param ctx the parse tree
	 */
	void enterAssertionValue(AngularParser.AssertionValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#assertionValue}.
	 * @param ctx the parse tree
	 */
	void exitAssertionValue(AngularParser.AssertionValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#allValues}.
	 * @param ctx the parse tree
	 */
	void enterAllValues(AngularParser.AllValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#allValues}.
	 * @param ctx the parse tree
	 */
	void exitAllValues(AngularParser.AllValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#assignValue}.
	 * @param ctx the parse tree
	 */
	void enterAssignValue(AngularParser.AssignValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#assignValue}.
	 * @param ctx the parse tree
	 */
	void exitAssignValue(AngularParser.AssignValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#interfaceValues}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceValues(AngularParser.InterfaceValuesContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#interfaceValues}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceValues(AngularParser.InterfaceValuesContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#interfaceValue}.
	 * @param ctx the parse tree
	 */
	void enterInterfaceValue(AngularParser.InterfaceValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#interfaceValue}.
	 * @param ctx the parse tree
	 */
	void exitInterfaceValue(AngularParser.InterfaceValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#classValue}.
	 * @param ctx the parse tree
	 */
	void enterClassValue(AngularParser.ClassValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#classValue}.
	 * @param ctx the parse tree
	 */
	void exitClassValue(AngularParser.ClassValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(AngularParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(AngularParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void enterFunctionCall(AngularParser.FunctionCallContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#functionCall}.
	 * @param ctx the parse tree
	 */
	void exitFunctionCall(AngularParser.FunctionCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#json}.
	 * @param ctx the parse tree
	 */
	void enterJson(AngularParser.JsonContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#json}.
	 * @param ctx the parse tree
	 */
	void exitJson(AngularParser.JsonContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#jsonBody}.
	 * @param ctx the parse tree
	 */
	void enterJsonBody(AngularParser.JsonBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#jsonBody}.
	 * @param ctx the parse tree
	 */
	void exitJsonBody(AngularParser.JsonBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(AngularParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(AngularParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#additionExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdditionExpression(AngularParser.AdditionExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#additionExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdditionExpression(AngularParser.AdditionExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#stringLiteral}.
	 * @param ctx the parse tree
	 */
	void enterStringLiteral(AngularParser.StringLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#stringLiteral}.
	 * @param ctx the parse tree
	 */
	void exitStringLiteral(AngularParser.StringLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#literalExpression}.
	 * @param ctx the parse tree
	 */
	void enterLiteralExpression(AngularParser.LiteralExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#literalExpression}.
	 * @param ctx the parse tree
	 */
	void exitLiteralExpression(AngularParser.LiteralExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#templateSubstitution}.
	 * @param ctx the parse tree
	 */
	void enterTemplateSubstitution(AngularParser.TemplateSubstitutionContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#templateSubstitution}.
	 * @param ctx the parse tree
	 */
	void exitTemplateSubstitution(AngularParser.TemplateSubstitutionContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#accessModifiers}.
	 * @param ctx the parse tree
	 */
	void enterAccessModifiers(AngularParser.AccessModifiersContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#accessModifiers}.
	 * @param ctx the parse tree
	 */
	void exitAccessModifiers(AngularParser.AccessModifiersContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#component}.
	 * @param ctx the parse tree
	 */
	void enterComponent(AngularParser.ComponentContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#component}.
	 * @param ctx the parse tree
	 */
	void exitComponent(AngularParser.ComponentContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void enterComponentBody(AngularParser.ComponentBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#componentBody}.
	 * @param ctx the parse tree
	 */
	void exitComponentBody(AngularParser.ComponentBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(AngularParser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(AngularParser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#template}.
	 * @param ctx the parse tree
	 */
	void enterTemplate(AngularParser.TemplateContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#template}.
	 * @param ctx the parse tree
	 */
	void exitTemplate(AngularParser.TemplateContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#templateUrl}.
	 * @param ctx the parse tree
	 */
	void enterTemplateUrl(AngularParser.TemplateUrlContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#templateUrl}.
	 * @param ctx the parse tree
	 */
	void exitTemplateUrl(AngularParser.TemplateUrlContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#style}.
	 * @param ctx the parse tree
	 */
	void enterStyle(AngularParser.StyleContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#style}.
	 * @param ctx the parse tree
	 */
	void exitStyle(AngularParser.StyleContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#styles}.
	 * @param ctx the parse tree
	 */
	void enterStyles(AngularParser.StylesContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#styles}.
	 * @param ctx the parse tree
	 */
	void exitStyles(AngularParser.StylesContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#styleUrls}.
	 * @param ctx the parse tree
	 */
	void enterStyleUrls(AngularParser.StyleUrlsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#styleUrls}.
	 * @param ctx the parse tree
	 */
	void exitStyleUrls(AngularParser.StyleUrlsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#service}.
	 * @param ctx the parse tree
	 */
	void enterService(AngularParser.ServiceContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#service}.
	 * @param ctx the parse tree
	 */
	void exitService(AngularParser.ServiceContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#html}.
	 * @param ctx the parse tree
	 */
	void enterHtml(AngularParser.HtmlContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#html}.
	 * @param ctx the parse tree
	 */
	void exitHtml(AngularParser.HtmlContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElement(AngularParser.HtmlElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElement(AngularParser.HtmlElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#htmlTag}.
	 * @param ctx the parse tree
	 */
	void enterHtmlTag(AngularParser.HtmlTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#htmlTag}.
	 * @param ctx the parse tree
	 */
	void exitHtmlTag(AngularParser.HtmlTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#closingHtmlTag}.
	 * @param ctx the parse tree
	 */
	void enterClosingHtmlTag(AngularParser.ClosingHtmlTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#closingHtmlTag}.
	 * @param ctx the parse tree
	 */
	void exitClosingHtmlTag(AngularParser.ClosingHtmlTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void enterSelfClosingTag(AngularParser.SelfClosingTagContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#selfClosingTag}.
	 * @param ctx the parse tree
	 */
	void exitSelfClosingTag(AngularParser.SelfClosingTagContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#htmlTemplateType}.
	 * @param ctx the parse tree
	 */
	void enterHtmlTemplateType(AngularParser.HtmlTemplateTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#htmlTemplateType}.
	 * @param ctx the parse tree
	 */
	void exitHtmlTemplateType(AngularParser.HtmlTemplateTypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#htmlDataBinding}.
	 * @param ctx the parse tree
	 */
	void enterHtmlDataBinding(AngularParser.HtmlDataBindingContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#htmlDataBinding}.
	 * @param ctx the parse tree
	 */
	void exitHtmlDataBinding(AngularParser.HtmlDataBindingContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#htmlTagData}.
	 * @param ctx the parse tree
	 */
	void enterHtmlTagData(AngularParser.HtmlTagDataContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#htmlTagData}.
	 * @param ctx the parse tree
	 */
	void exitHtmlTagData(AngularParser.HtmlTagDataContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#htmlExpressions}.
	 * @param ctx the parse tree
	 */
	void enterHtmlExpressions(AngularParser.HtmlExpressionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#htmlExpressions}.
	 * @param ctx the parse tree
	 */
	void exitHtmlExpressions(AngularParser.HtmlExpressionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#cssKey}.
	 * @param ctx the parse tree
	 */
	void enterCssKey(AngularParser.CssKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#cssKey}.
	 * @param ctx the parse tree
	 */
	void exitCssKey(AngularParser.CssKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#cssValue}.
	 * @param ctx the parse tree
	 */
	void enterCssValue(AngularParser.CssValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#cssValue}.
	 * @param ctx the parse tree
	 */
	void exitCssValue(AngularParser.CssValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#cssSelector}.
	 * @param ctx the parse tree
	 */
	void enterCssSelector(AngularParser.CssSelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#cssSelector}.
	 * @param ctx the parse tree
	 */
	void exitCssSelector(AngularParser.CssSelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#cssKeyValue}.
	 * @param ctx the parse tree
	 */
	void enterCssKeyValue(AngularParser.CssKeyValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#cssKeyValue}.
	 * @param ctx the parse tree
	 */
	void exitCssKeyValue(AngularParser.CssKeyValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#css}.
	 * @param ctx the parse tree
	 */
	void enterCss(AngularParser.CssContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#css}.
	 * @param ctx the parse tree
	 */
	void exitCss(AngularParser.CssContext ctx);
}