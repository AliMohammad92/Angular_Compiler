// Generated from C:/Users/Ali/Desktop/Compiler_Angular/lib/src/ANTLR/AngularParser.g4 by ANTLR 4.13.2
package src.gen.src.ANTLR;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link AngularParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AngularParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link AngularParser#instruction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInstruction(AngularParser.InstructionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(AngularParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(AngularParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#forLoop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForLoop(AngularParser.ForLoopContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(AngularParser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#forUpdate}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForUpdate(AngularParser.ForUpdateContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#whileLoop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileLoop(AngularParser.WhileLoopContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#switchStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatement(AngularParser.SwitchStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#switchCase}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchCase(AngularParser.SwitchCaseContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#switchDefault}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchDefault(AngularParser.SwitchDefaultContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(AngularParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#constDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstDecleration(AngularParser.ConstDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#variableDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDecleration(AngularParser.VariableDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#variableDeclerationWithinClass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclerationWithinClass(AngularParser.VariableDeclerationWithinClassContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#enumDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumDecleration(AngularParser.EnumDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#enumVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnumVariable(AngularParser.EnumVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#functionAssignDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionAssignDecleration(AngularParser.FunctionAssignDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#functionVariable}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionVariable(AngularParser.FunctionVariableContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#functionDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDecleration(AngularParser.FunctionDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#functionDeclerationWithinClass}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclerationWithinClass(AngularParser.FunctionDeclerationWithinClassContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#baseFunctionDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBaseFunctionDecleration(AngularParser.BaseFunctionDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#functionBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionBody(AngularParser.FunctionBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#routeDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRouteDefinition(AngularParser.RouteDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#routeProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRouteProperty(AngularParser.RoutePropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunction(AngularParser.ArrowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#valueFunctionDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueFunctionDecleration(AngularParser.ValueFunctionDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#returnDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnDecleration(AngularParser.ReturnDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#logicOperations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicOperations(AngularParser.LogicOperationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#arithmeticDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArithmeticDecleration(AngularParser.ArithmeticDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#symbols}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSymbols(AngularParser.SymbolsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperator(AngularParser.OperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#operatorDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperatorDecleration(AngularParser.OperatorDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#interfaceDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceDecleration(AngularParser.InterfaceDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#interfaceObject}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceObject(AngularParser.InterfaceObjectContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#classObjectDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassObjectDecleration(AngularParser.ClassObjectDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#classDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDecleration(AngularParser.ClassDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(AngularParser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#moduleDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleDecleration(AngularParser.ModuleDeclerationContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#importModule}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportModule(AngularParser.ImportModuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#arrayOptions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayOptions(AngularParser.ArrayOptionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#tupleOptions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTupleOptions(AngularParser.TupleOptionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#typeOptions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeOptions(AngularParser.TypeOptionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#allOptions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAllOptions(AngularParser.AllOptionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#arrayValues}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayValues(AngularParser.ArrayValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#valueOptions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitValueOptions(AngularParser.ValueOptionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#object}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObject(AngularParser.ObjectContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#objectValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectValue(AngularParser.ObjectValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#objectFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectFunction(AngularParser.ObjectFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#assertionValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssertionValue(AngularParser.AssertionValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#allValues}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAllValues(AngularParser.AllValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#assignValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignValue(AngularParser.AssignValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#interfaceValues}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceValues(AngularParser.InterfaceValuesContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#interfaceValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInterfaceValue(AngularParser.InterfaceValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#classValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassValue(AngularParser.ClassValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(AngularParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#functionCall}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionCall(AngularParser.FunctionCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#json}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJson(AngularParser.JsonContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#jsonBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitJsonBody(AngularParser.JsonBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(AngularParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#additionExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditionExpression(AngularParser.AdditionExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#stringLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteral(AngularParser.StringLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#literalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralExpression(AngularParser.LiteralExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#templateSubstitution}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateSubstitution(AngularParser.TemplateSubstitutionContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#accessModifiers}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAccessModifiers(AngularParser.AccessModifiersContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#component}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponent(AngularParser.ComponentContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#componentBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentBody(AngularParser.ComponentBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelector(AngularParser.SelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#template}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplate(AngularParser.TemplateContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#templateUrl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateUrl(AngularParser.TemplateUrlContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#style}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyle(AngularParser.StyleContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#styles}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyles(AngularParser.StylesContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#styleUrls}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleUrls(AngularParser.StyleUrlsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#service}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitService(AngularParser.ServiceContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#html}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtml(AngularParser.HtmlContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElement(AngularParser.HtmlElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#htmlTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlTag(AngularParser.HtmlTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#closingHtmlTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClosingHtmlTag(AngularParser.ClosingHtmlTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#selfClosingTag}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingTag(AngularParser.SelfClosingTagContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#htmlTemplateType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlTemplateType(AngularParser.HtmlTemplateTypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#htmlDataBinding}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlDataBinding(AngularParser.HtmlDataBindingContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#htmlTagData}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlTagData(AngularParser.HtmlTagDataContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#htmlExpressions}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlExpressions(AngularParser.HtmlExpressionsContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#cssKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssKey(AngularParser.CssKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#cssValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssValue(AngularParser.CssValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#cssSelector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssSelector(AngularParser.CssSelectorContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#cssKeyValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCssKeyValue(AngularParser.CssKeyValueContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#css}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCss(AngularParser.CssContext ctx);
}