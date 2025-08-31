// Generated from C:/Users/Ali/Desktop/Compiler_Angular/lib/src/ANTLR/AngularParser.g4 by ANTLR 4.13.2
package src.gen.src.ANTLR;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class AngularParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CLASS=1, FUNCTION=2, IF=3, ELSE=4, FOR=5, RETURN=6, IMPORT=7, EXPORT=8, 
		INTERFACE=9, ENUM=10, TYPE=11, IMPLEMENTS=12, EXTENDS=13, SUPER=14, THIS=15, 
		ABSTRACT=16, STATIC=17, ASYNC=18, AWAIT=19, NEW=20, TRY=21, CATCH=22, 
		FINALLY=23, THROW=24, INSTANCEOF=25, IN=26, OF=27, LET=28, CONST=29, VAR=30, 
		AS=31, FROM=32, WHILE=33, SWITCH=34, CASE=35, DEFAULT=36, ARRAY=37, PATH=38, 
		COMPONENTR=39, REDIRECTTO=40, PATHMATCH=41, CHILDREN=42, COMPONENT=43, 
		DIRECTIVE=44, INPUT=45, OUTPUT=46, MODULE=47, INJECTABLE=48, PIPE=49, 
		SERVICE=50, VIEW_CHILD=51, VIEW_CHILDREN=52, CONTENT_CHILD=53, CONTENT_CHILDREN=54, 
		TEMPLATE=55, STYLES=56, TEMPLATEURL=57, STYLEURLS=58, SELECTOR=59, LBRACE=60, 
		RBRACE=61, LPAREN=62, RPAREN=63, LBRACK=64, RBRACK=65, LT=66, GT=67, ASSIGN=68, 
		EQ=69, STRICT_EQ=70, NEQ=71, STRICT_NEQ=72, PLUS=73, MINUS=74, MUL=75, 
		SLASH=76, MOD=77, SEMI=78, COLON=79, COMMA=80, DOT=81, QUESTION=82, AT=83, 
		LITERAL=84, SDOLLAR=85, VBAR=86, HASHTAG=87, UNDERSCORE=88, ARROW=89, 
		DATA_BINDING_START=90, DATA_BINDING_END=91, TWO_WAY_BINDING=92, PROPERTY_BINDING=93, 
		NG_IF=94, NG_FOR=95, NG_CLASS=96, NG_STYLE=97, NG_SWITCH=98, NG_SWITCH_CASE=99, 
		NG_SWITCH_DEFAULT=100, NG_MODEL_OPTIONS=101, NG_TEMPLATE=102, NG_MODEL=103, 
		ATTRIBUTE_BINDING=104, CLASS_BINDING=105, STYLE_BINDING=106, BOOLEAN_DT=107, 
		STRING_DT=108, NUMBER_DT=109, BOOLEAN=110, NULL=111, PUBLIC=112, PRIVATE=113, 
		PROTECTED=114, STRING=115, NUMBER=116, IDENTIFIER=117, ARABIC=118, LINE_COMMENT=119, 
		BLOCK_COMMENT=120, WS=121;
	public static final int
		RULE_instruction = 0, RULE_statement = 1, RULE_ifStatement = 2, RULE_forLoop = 3, 
		RULE_forInit = 4, RULE_forUpdate = 5, RULE_whileLoop = 6, RULE_switchStatement = 7, 
		RULE_switchCase = 8, RULE_switchDefault = 9, RULE_block = 10, RULE_constDecleration = 11, 
		RULE_variableDecleration = 12, RULE_variableDeclerationWithinClass = 13, 
		RULE_enumDecleration = 14, RULE_enumVariable = 15, RULE_functionAssignDecleration = 16, 
		RULE_functionVariable = 17, RULE_functionDecleration = 18, RULE_functionDeclerationWithinClass = 19, 
		RULE_baseFunctionDecleration = 20, RULE_functionBody = 21, RULE_routeDefinition = 22, 
		RULE_routeProperty = 23, RULE_arrowFunction = 24, RULE_valueFunctionDecleration = 25, 
		RULE_returnDecleration = 26, RULE_logicOperations = 27, RULE_arithmeticDecleration = 28, 
		RULE_symbols = 29, RULE_operator = 30, RULE_operatorDecleration = 31, 
		RULE_interfaceDecleration = 32, RULE_interfaceObject = 33, RULE_classObjectDecleration = 34, 
		RULE_classDecleration = 35, RULE_classBody = 36, RULE_moduleDecleration = 37, 
		RULE_importModule = 38, RULE_arrayOptions = 39, RULE_tupleOptions = 40, 
		RULE_typeOptions = 41, RULE_allOptions = 42, RULE_arrayValues = 43, RULE_valueOptions = 44, 
		RULE_object = 45, RULE_objectValue = 46, RULE_objectFunction = 47, RULE_assertionValue = 48, 
		RULE_allValues = 49, RULE_assignValue = 50, RULE_interfaceValues = 51, 
		RULE_interfaceValue = 52, RULE_classValue = 53, RULE_returnStatement = 54, 
		RULE_functionCall = 55, RULE_json = 56, RULE_jsonBody = 57, RULE_expression = 58, 
		RULE_additionExpression = 59, RULE_stringLiteral = 60, RULE_literalExpression = 61, 
		RULE_templateSubstitution = 62, RULE_accessModifiers = 63, RULE_component = 64, 
		RULE_componentBody = 65, RULE_selector = 66, RULE_template = 67, RULE_templateUrl = 68, 
		RULE_style = 69, RULE_styles = 70, RULE_styleUrls = 71, RULE_service = 72, 
		RULE_html = 73, RULE_htmlElement = 74, RULE_htmlTag = 75, RULE_closingHtmlTag = 76, 
		RULE_selfClosingTag = 77, RULE_htmlTemplateType = 78, RULE_htmlDataBinding = 79, 
		RULE_htmlTagData = 80, RULE_htmlExpressions = 81, RULE_cssKey = 82, RULE_cssValue = 83, 
		RULE_cssSelector = 84, RULE_cssKeyValue = 85, RULE_css = 86;
	private static String[] makeRuleNames() {
		return new String[] {
			"instruction", "statement", "ifStatement", "forLoop", "forInit", "forUpdate", 
			"whileLoop", "switchStatement", "switchCase", "switchDefault", "block", 
			"constDecleration", "variableDecleration", "variableDeclerationWithinClass", 
			"enumDecleration", "enumVariable", "functionAssignDecleration", "functionVariable", 
			"functionDecleration", "functionDeclerationWithinClass", "baseFunctionDecleration", 
			"functionBody", "routeDefinition", "routeProperty", "arrowFunction", 
			"valueFunctionDecleration", "returnDecleration", "logicOperations", "arithmeticDecleration", 
			"symbols", "operator", "operatorDecleration", "interfaceDecleration", 
			"interfaceObject", "classObjectDecleration", "classDecleration", "classBody", 
			"moduleDecleration", "importModule", "arrayOptions", "tupleOptions", 
			"typeOptions", "allOptions", "arrayValues", "valueOptions", "object", 
			"objectValue", "objectFunction", "assertionValue", "allValues", "assignValue", 
			"interfaceValues", "interfaceValue", "classValue", "returnStatement", 
			"functionCall", "json", "jsonBody", "expression", "additionExpression", 
			"stringLiteral", "literalExpression", "templateSubstitution", "accessModifiers", 
			"component", "componentBody", "selector", "template", "templateUrl", 
			"style", "styles", "styleUrls", "service", "html", "htmlElement", "htmlTag", 
			"closingHtmlTag", "selfClosingTag", "htmlTemplateType", "htmlDataBinding", 
			"htmlTagData", "htmlExpressions", "cssKey", "cssValue", "cssSelector", 
			"cssKeyValue", "css"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'Class'", "'function'", "'if'", "'else'", "'for'", "'return'", 
			"'import'", "'export'", "'interface'", "'enum'", "'type'", "'implements'", 
			"'extends'", "'super'", "'this'", "'abstract'", "'static'", "'async'", 
			"'await'", "'new'", "'try'", "'catch'", "'finally'", "'throw'", "'instanceof'", 
			"'in'", "'of'", "'let'", "'const'", "'var'", "'as'", "'from'", "'while'", 
			"'switch'", "'case'", "'default'", "'Array'", "'path'", "'component'", 
			"'redirectTo'", "'pathMatch'", "'children'", "'@Component'", "'@Directive'", 
			"'@Input'", "'@Output'", "'@NgModule'", "'@Injectable'", "'@Pipe'", "'@Service'", 
			"'@ViewChild'", "'@ViewChildren'", "'@ContentChild'", "'@ContentChildren'", 
			"'template'", "'styles'", "'templateUrl'", "'styleUrls'", "'selector'", 
			"'{'", "'}'", "'('", "')'", "'['", "']'", "'<'", "'>'", "'='", "'=='", 
			"'==='", "'!='", "'!=='", "'+'", "'-'", "'*'", "'/'", "'%'", "';'", "':'", 
			"','", "'.'", "'?'", "'@'", "'`'", "'$'", "'|'", "'#'", "'_'", "'=>'", 
			"'{{'", "'}}'", null, null, "'*ngIf'", "'*ngFor'", "'ngClass'", "'ngStyle'", 
			"'*ngSwitch'", "'*ngSwitchCase'", "'*ngSwitchDefault'", "'[ngModelOptions]'", 
			"'ng-template'", "'[ngModel]'", null, null, null, "'boolean'", "'string'", 
			"'number'", null, "'null'", "'public'", "'private'", "'protected'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CLASS", "FUNCTION", "IF", "ELSE", "FOR", "RETURN", "IMPORT", "EXPORT", 
			"INTERFACE", "ENUM", "TYPE", "IMPLEMENTS", "EXTENDS", "SUPER", "THIS", 
			"ABSTRACT", "STATIC", "ASYNC", "AWAIT", "NEW", "TRY", "CATCH", "FINALLY", 
			"THROW", "INSTANCEOF", "IN", "OF", "LET", "CONST", "VAR", "AS", "FROM", 
			"WHILE", "SWITCH", "CASE", "DEFAULT", "ARRAY", "PATH", "COMPONENTR", 
			"REDIRECTTO", "PATHMATCH", "CHILDREN", "COMPONENT", "DIRECTIVE", "INPUT", 
			"OUTPUT", "MODULE", "INJECTABLE", "PIPE", "SERVICE", "VIEW_CHILD", "VIEW_CHILDREN", 
			"CONTENT_CHILD", "CONTENT_CHILDREN", "TEMPLATE", "STYLES", "TEMPLATEURL", 
			"STYLEURLS", "SELECTOR", "LBRACE", "RBRACE", "LPAREN", "RPAREN", "LBRACK", 
			"RBRACK", "LT", "GT", "ASSIGN", "EQ", "STRICT_EQ", "NEQ", "STRICT_NEQ", 
			"PLUS", "MINUS", "MUL", "SLASH", "MOD", "SEMI", "COLON", "COMMA", "DOT", 
			"QUESTION", "AT", "LITERAL", "SDOLLAR", "VBAR", "HASHTAG", "UNDERSCORE", 
			"ARROW", "DATA_BINDING_START", "DATA_BINDING_END", "TWO_WAY_BINDING", 
			"PROPERTY_BINDING", "NG_IF", "NG_FOR", "NG_CLASS", "NG_STYLE", "NG_SWITCH", 
			"NG_SWITCH_CASE", "NG_SWITCH_DEFAULT", "NG_MODEL_OPTIONS", "NG_TEMPLATE", 
			"NG_MODEL", "ATTRIBUTE_BINDING", "CLASS_BINDING", "STYLE_BINDING", "BOOLEAN_DT", 
			"STRING_DT", "NUMBER_DT", "BOOLEAN", "NULL", "PUBLIC", "PRIVATE", "PROTECTED", 
			"STRING", "NUMBER", "IDENTIFIER", "ARABIC", "LINE_COMMENT", "BLOCK_COMMENT", 
			"WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "AngularParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public AngularParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InstructionContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(AngularParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitInstruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_instruction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(177);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611976317146023918L) != 0) || ((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 2267192976474113L) != 0)) {
				{
				{
				setState(174);
				statement();
				}
				}
				setState(179);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(180);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public ConstDeclerationContext constDecleration() {
			return getRuleContext(ConstDeclerationContext.class,0);
		}
		public VariableDeclerationContext variableDecleration() {
			return getRuleContext(VariableDeclerationContext.class,0);
		}
		public EnumDeclerationContext enumDecleration() {
			return getRuleContext(EnumDeclerationContext.class,0);
		}
		public FunctionDeclerationContext functionDecleration() {
			return getRuleContext(FunctionDeclerationContext.class,0);
		}
		public AssignValueContext assignValue() {
			return getRuleContext(AssignValueContext.class,0);
		}
		public FunctionAssignDeclerationContext functionAssignDecleration() {
			return getRuleContext(FunctionAssignDeclerationContext.class,0);
		}
		public ReturnDeclerationContext returnDecleration() {
			return getRuleContext(ReturnDeclerationContext.class,0);
		}
		public ObjectFunctionContext objectFunction() {
			return getRuleContext(ObjectFunctionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public InterfaceDeclerationContext interfaceDecleration() {
			return getRuleContext(InterfaceDeclerationContext.class,0);
		}
		public ClassDeclerationContext classDecleration() {
			return getRuleContext(ClassDeclerationContext.class,0);
		}
		public ClassObjectDeclerationContext classObjectDecleration() {
			return getRuleContext(ClassObjectDeclerationContext.class,0);
		}
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public ModuleDeclerationContext moduleDecleration() {
			return getRuleContext(ModuleDeclerationContext.class,0);
		}
		public ImportModuleContext importModule() {
			return getRuleContext(ImportModuleContext.class,0);
		}
		public ComponentContext component() {
			return getRuleContext(ComponentContext.class,0);
		}
		public ServiceContext service() {
			return getRuleContext(ServiceContext.class,0);
		}
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public ForLoopContext forLoop() {
			return getRuleContext(ForLoopContext.class,0);
		}
		public WhileLoopContext whileLoop() {
			return getRuleContext(WhileLoopContext.class,0);
		}
		public SwitchStatementContext switchStatement() {
			return getRuleContext(SwitchStatementContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(204);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,1,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(182);
				constDecleration();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(183);
				variableDecleration();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(184);
				enumDecleration();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(185);
				functionDecleration();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(186);
				assignValue();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(187);
				functionAssignDecleration();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(188);
				returnDecleration();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(189);
				objectFunction();
				setState(190);
				match(SEMI);
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(192);
				interfaceDecleration();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(193);
				classDecleration();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(194);
				classObjectDecleration();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(195);
				functionCall();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(196);
				moduleDecleration();
				}
				break;
			case 14:
				enterOuterAlt(_localctx, 14);
				{
				setState(197);
				importModule();
				}
				break;
			case 15:
				enterOuterAlt(_localctx, 15);
				{
				setState(198);
				component();
				}
				break;
			case 16:
				enterOuterAlt(_localctx, 16);
				{
				setState(199);
				service();
				}
				break;
			case 17:
				enterOuterAlt(_localctx, 17);
				{
				setState(200);
				ifStatement();
				}
				break;
			case 18:
				enterOuterAlt(_localctx, 18);
				{
				setState(201);
				forLoop();
				}
				break;
			case 19:
				enterOuterAlt(_localctx, 19);
				{
				setState(202);
				whileLoop();
				}
				break;
			case 20:
				enterOuterAlt(_localctx, 20);
				{
				setState(203);
				switchStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(AngularParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(AngularParser.ELSE, 0); }
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterIfStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitIfStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitIfStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_ifStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(206);
			match(IF);
			setState(207);
			match(LPAREN);
			setState(208);
			expression();
			setState(209);
			match(RPAREN);
			setState(210);
			block();
			setState(213);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELSE) {
				{
				setState(211);
				match(ELSE);
				setState(212);
				block();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForLoopContext extends ParserRuleContext {
		public TerminalNode FOR() { return getToken(AngularParser.FOR, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public List<TerminalNode> SEMI() { return getTokens(AngularParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(AngularParser.SEMI, i);
		}
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public ForInitContext forInit() {
			return getRuleContext(ForInitContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForUpdateContext forUpdate() {
			return getRuleContext(ForUpdateContext.class,0);
		}
		public ForLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forLoop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterForLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitForLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitForLoop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForLoopContext forLoop() throws RecognitionException {
		ForLoopContext _localctx = new ForLoopContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_forLoop);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(215);
			match(FOR);
			setState(216);
			match(LPAREN);
			setState(218);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611686019769614336L) != 0) || _la==LT || _la==IDENTIFIER) {
				{
				setState(217);
				forInit();
				}
			}

			setState(220);
			match(SEMI);
			setState(222);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611686018427437056L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 11258999069474821L) != 0)) {
				{
				setState(221);
				expression();
				}
			}

			setState(224);
			match(SEMI);
			setState(226);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611686018427437056L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 11258999069474821L) != 0)) {
				{
				setState(225);
				forUpdate();
				}
			}

			setState(228);
			match(RPAREN);
			setState(229);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForInitContext extends ParserRuleContext {
		public VariableDeclerationContext variableDecleration() {
			return getRuleContext(VariableDeclerationContext.class,0);
		}
		public AssignValueContext assignValue() {
			return getRuleContext(AssignValueContext.class,0);
		}
		public ForInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forInit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterForInit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitForInit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitForInit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForInitContext forInit() throws RecognitionException {
		ForInitContext _localctx = new ForInitContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_forInit);
		try {
			setState(233);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LET:
			case VAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(231);
				variableDecleration();
				}
				break;
			case SUPER:
			case THIS:
			case LPAREN:
			case LT:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(232);
				assignValue();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForUpdateContext extends ParserRuleContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForUpdateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forUpdate; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterForUpdate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitForUpdate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitForUpdate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForUpdateContext forUpdate() throws RecognitionException {
		ForUpdateContext _localctx = new ForUpdateContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_forUpdate);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(235);
			expression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileLoopContext extends ParserRuleContext {
		public TerminalNode WHILE() { return getToken(AngularParser.WHILE, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public WhileLoopContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileLoop; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterWhileLoop(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitWhileLoop(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitWhileLoop(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileLoopContext whileLoop() throws RecognitionException {
		WhileLoopContext _localctx = new WhileLoopContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_whileLoop);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(237);
			match(WHILE);
			setState(238);
			match(LPAREN);
			setState(239);
			expression();
			setState(240);
			match(RPAREN);
			setState(241);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementContext extends ParserRuleContext {
		public TerminalNode SWITCH() { return getToken(AngularParser.SWITCH, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<SwitchCaseContext> switchCase() {
			return getRuleContexts(SwitchCaseContext.class);
		}
		public SwitchCaseContext switchCase(int i) {
			return getRuleContext(SwitchCaseContext.class,i);
		}
		public SwitchDefaultContext switchDefault() {
			return getRuleContext(SwitchDefaultContext.class,0);
		}
		public SwitchStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSwitchStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSwitchStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSwitchStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchStatementContext switchStatement() throws RecognitionException {
		SwitchStatementContext _localctx = new SwitchStatementContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_switchStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(243);
			match(SWITCH);
			setState(244);
			match(LPAREN);
			setState(245);
			expression();
			setState(246);
			match(RPAREN);
			setState(247);
			match(LBRACE);
			setState(251);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CASE) {
				{
				{
				setState(248);
				switchCase();
				}
				}
				setState(253);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(255);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DEFAULT) {
				{
				setState(254);
				switchDefault();
				}
			}

			setState(257);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchCaseContext extends ParserRuleContext {
		public TerminalNode CASE() { return getToken(AngularParser.CASE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public SwitchCaseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchCase; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSwitchCase(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSwitchCase(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSwitchCase(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchCaseContext switchCase() throws RecognitionException {
		SwitchCaseContext _localctx = new SwitchCaseContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_switchCase);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(259);
			match(CASE);
			setState(260);
			expression();
			setState(261);
			match(COLON);
			setState(265);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611976317146023918L) != 0) || ((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 2267192976474113L) != 0)) {
				{
				{
				setState(262);
				statement();
				}
				}
				setState(267);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchDefaultContext extends ParserRuleContext {
		public TerminalNode DEFAULT() { return getToken(AngularParser.DEFAULT, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public SwitchDefaultContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchDefault; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSwitchDefault(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSwitchDefault(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSwitchDefault(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchDefaultContext switchDefault() throws RecognitionException {
		SwitchDefaultContext _localctx = new SwitchDefaultContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_switchDefault);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(268);
			match(DEFAULT);
			setState(269);
			match(COLON);
			setState(273);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611976317146023918L) != 0) || ((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 2267192976474113L) != 0)) {
				{
				{
				setState(270);
				statement();
				}
				}
				setState(275);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(276);
			match(LBRACE);
			setState(280);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611976317146023918L) != 0) || ((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 2267192976474113L) != 0)) {
				{
				{
				setState(277);
				statement();
				}
				}
				setState(282);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(283);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclerationContext extends ParserRuleContext {
		public TerminalNode CONST() { return getToken(AngularParser.CONST, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllOptionsContext allOptions() {
			return getRuleContext(AllOptionsContext.class,0);
		}
		public ConstDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterConstDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitConstDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitConstDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstDeclerationContext constDecleration() throws RecognitionException {
		ConstDeclerationContext _localctx = new ConstDeclerationContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_constDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(285);
			match(CONST);
			setState(286);
			match(IDENTIFIER);
			setState(289);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(287);
				match(COLON);
				setState(288);
				allOptions();
				}
			}

			setState(291);
			match(ASSIGN);
			setState(292);
			allValues();
			setState(293);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclerationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode LET() { return getToken(AngularParser.LET, 0); }
		public TerminalNode VAR() { return getToken(AngularParser.VAR, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllOptionsContext allOptions() {
			return getRuleContext(AllOptionsContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public TerminalNode VBAR() { return getToken(AngularParser.VBAR, 0); }
		public TerminalNode NULL() { return getToken(AngularParser.NULL, 0); }
		public VariableDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariableDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariableDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariableDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclerationContext variableDecleration() throws RecognitionException {
		VariableDeclerationContext _localctx = new VariableDeclerationContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_variableDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(295);
			_la = _input.LA(1);
			if ( !(_la==LET || _la==VAR) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(296);
			match(IDENTIFIER);
			setState(303);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(297);
				match(COLON);
				setState(298);
				allOptions();
				setState(301);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VBAR) {
					{
					setState(299);
					match(VBAR);
					setState(300);
					match(NULL);
					}
				}

				}
			}

			setState(307);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(305);
				match(ASSIGN);
				setState(306);
				allValues();
				}
			}

			setState(310);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				{
				setState(309);
				match(SEMI);
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclerationWithinClassContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllOptionsContext allOptions() {
			return getRuleContext(AllOptionsContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public TerminalNode VBAR() { return getToken(AngularParser.VBAR, 0); }
		public TerminalNode NULL() { return getToken(AngularParser.NULL, 0); }
		public VariableDeclerationWithinClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclerationWithinClass; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterVariableDeclerationWithinClass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitVariableDeclerationWithinClass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitVariableDeclerationWithinClass(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclerationWithinClassContext variableDeclerationWithinClass() throws RecognitionException {
		VariableDeclerationWithinClassContext _localctx = new VariableDeclerationWithinClassContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_variableDeclerationWithinClass);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(312);
			match(IDENTIFIER);
			setState(319);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(313);
				match(COLON);
				setState(314);
				allOptions();
				setState(317);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==VBAR) {
					{
					setState(315);
					match(VBAR);
					setState(316);
					match(NULL);
					}
				}

				}
			}

			setState(323);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(321);
				match(ASSIGN);
				setState(322);
				allValues();
				}
			}

			setState(325);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumDeclerationContext extends ParserRuleContext {
		public TerminalNode ENUM() { return getToken(AngularParser.ENUM, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<EnumVariableContext> enumVariable() {
			return getRuleContexts(EnumVariableContext.class);
		}
		public EnumVariableContext enumVariable(int i) {
			return getRuleContext(EnumVariableContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public EnumDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterEnumDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitEnumDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitEnumDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumDeclerationContext enumDecleration() throws RecognitionException {
		EnumDeclerationContext _localctx = new EnumDeclerationContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_enumDecleration);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(327);
			match(ENUM);
			setState(328);
			match(IDENTIFIER);
			setState(329);
			match(LBRACE);
			setState(341);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 107)) & ~0x3f) == 0 && ((1L << (_la - 107)) & 1031L) != 0)) {
				{
				setState(330);
				enumVariable();
				setState(335);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(331);
						match(COMMA);
						setState(332);
						enumVariable();
						}
						} 
					}
					setState(337);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
				}
				setState(339);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(338);
					match(COMMA);
					}
				}

				}
			}

			setState(343);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnumVariableContext extends ParserRuleContext {
		public TypeOptionsContext typeOptions() {
			return getRuleContext(TypeOptionsContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TerminalNode NUMBER() { return getToken(AngularParser.NUMBER, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public EnumVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_enumVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterEnumVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitEnumVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitEnumVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnumVariableContext enumVariable() throws RecognitionException {
		EnumVariableContext _localctx = new EnumVariableContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_enumVariable);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(345);
			typeOptions();
			setState(348);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(346);
				match(ASSIGN);
				setState(347);
				_la = _input.LA(1);
				if ( !(((((_la - 115)) & ~0x3f) == 0 && ((1L << (_la - 115)) & 7L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionAssignDeclerationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public ValueFunctionDeclerationContext valueFunctionDecleration() {
			return getRuleContext(ValueFunctionDeclerationContext.class,0);
		}
		public TerminalNode LET() { return getToken(AngularParser.LET, 0); }
		public TerminalNode VAR() { return getToken(AngularParser.VAR, 0); }
		public TerminalNode CONST() { return getToken(AngularParser.CONST, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllOptionsContext allOptions() {
			return getRuleContext(AllOptionsContext.class,0);
		}
		public FunctionAssignDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionAssignDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionAssignDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionAssignDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionAssignDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionAssignDeclerationContext functionAssignDecleration() throws RecognitionException {
		FunctionAssignDeclerationContext _localctx = new FunctionAssignDeclerationContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_functionAssignDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(350);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1879048192L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(351);
			match(IDENTIFIER);
			setState(354);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(352);
				match(COLON);
				setState(353);
				allOptions();
				}
			}

			setState(356);
			match(ASSIGN);
			setState(357);
			valueFunctionDecleration();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionVariableContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllOptionsContext allOptions() {
			return getRuleContext(AllOptionsContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public FunctionVariableContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionVariable; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionVariable(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionVariable(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionVariable(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionVariableContext functionVariable() throws RecognitionException {
		FunctionVariableContext _localctx = new FunctionVariableContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_functionVariable);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(359);
			match(IDENTIFIER);
			setState(362);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(360);
				match(COLON);
				setState(361);
				allOptions();
				}
			}

			setState(366);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(364);
				match(ASSIGN);
				setState(365);
				allValues();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclerationContext extends ParserRuleContext {
		public TypeOptionsContext typeOptions() {
			return getRuleContext(TypeOptionsContext.class,0);
		}
		public BaseFunctionDeclerationContext baseFunctionDecleration() {
			return getRuleContext(BaseFunctionDeclerationContext.class,0);
		}
		public TerminalNode FUNCTION() { return getToken(AngularParser.FUNCTION, 0); }
		public FunctionDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclerationContext functionDecleration() throws RecognitionException {
		FunctionDeclerationContext _localctx = new FunctionDeclerationContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_functionDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(369);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==FUNCTION) {
				{
				setState(368);
				match(FUNCTION);
				}
			}

			setState(371);
			typeOptions();
			setState(372);
			baseFunctionDecleration();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclerationWithinClassContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public BaseFunctionDeclerationContext baseFunctionDecleration() {
			return getRuleContext(BaseFunctionDeclerationContext.class,0);
		}
		public TypeOptionsContext typeOptions() {
			return getRuleContext(TypeOptionsContext.class,0);
		}
		public FunctionDeclerationWithinClassContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclerationWithinClass; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionDeclerationWithinClass(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionDeclerationWithinClass(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionDeclerationWithinClass(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclerationWithinClassContext functionDeclerationWithinClass() throws RecognitionException {
		FunctionDeclerationWithinClassContext _localctx = new FunctionDeclerationWithinClassContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_functionDeclerationWithinClass);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(375);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				{
				setState(374);
				typeOptions();
				}
				break;
			}
			setState(377);
			match(IDENTIFIER);
			setState(378);
			baseFunctionDecleration();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BaseFunctionDeclerationContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public FunctionBodyContext functionBody() {
			return getRuleContext(FunctionBodyContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<FunctionVariableContext> functionVariable() {
			return getRuleContexts(FunctionVariableContext.class);
		}
		public FunctionVariableContext functionVariable(int i) {
			return getRuleContext(FunctionVariableContext.class,i);
		}
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllOptionsContext allOptions() {
			return getRuleContext(AllOptionsContext.class,0);
		}
		public List<AccessModifiersContext> accessModifiers() {
			return getRuleContexts(AccessModifiersContext.class);
		}
		public AccessModifiersContext accessModifiers(int i) {
			return getRuleContext(AccessModifiersContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public BaseFunctionDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_baseFunctionDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterBaseFunctionDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitBaseFunctionDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitBaseFunctionDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BaseFunctionDeclerationContext baseFunctionDecleration() throws RecognitionException {
		BaseFunctionDeclerationContext _localctx = new BaseFunctionDeclerationContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_baseFunctionDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(380);
			match(LPAREN);
			setState(395);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 39L) != 0)) {
				{
				setState(382);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 7L) != 0)) {
					{
					setState(381);
					accessModifiers();
					}
				}

				setState(384);
				functionVariable();
				setState(392);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(385);
					match(COMMA);
					setState(387);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 7L) != 0)) {
						{
						setState(386);
						accessModifiers();
						}
					}

					setState(389);
					functionVariable();
					}
					}
					setState(394);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(397);
			match(RPAREN);
			setState(400);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(398);
				match(COLON);
				setState(399);
				allOptions();
				}
			}

			setState(402);
			match(LBRACE);
			setState(403);
			functionBody();
			setState(404);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionBodyContext extends ParserRuleContext {
		public List<ConstDeclerationContext> constDecleration() {
			return getRuleContexts(ConstDeclerationContext.class);
		}
		public ConstDeclerationContext constDecleration(int i) {
			return getRuleContext(ConstDeclerationContext.class,i);
		}
		public List<VariableDeclerationContext> variableDecleration() {
			return getRuleContexts(VariableDeclerationContext.class);
		}
		public VariableDeclerationContext variableDecleration(int i) {
			return getRuleContext(VariableDeclerationContext.class,i);
		}
		public List<EnumDeclerationContext> enumDecleration() {
			return getRuleContexts(EnumDeclerationContext.class);
		}
		public EnumDeclerationContext enumDecleration(int i) {
			return getRuleContext(EnumDeclerationContext.class,i);
		}
		public List<AssignValueContext> assignValue() {
			return getRuleContexts(AssignValueContext.class);
		}
		public AssignValueContext assignValue(int i) {
			return getRuleContext(AssignValueContext.class,i);
		}
		public List<FunctionAssignDeclerationContext> functionAssignDecleration() {
			return getRuleContexts(FunctionAssignDeclerationContext.class);
		}
		public FunctionAssignDeclerationContext functionAssignDecleration(int i) {
			return getRuleContext(FunctionAssignDeclerationContext.class,i);
		}
		public List<ReturnStatementContext> returnStatement() {
			return getRuleContexts(ReturnStatementContext.class);
		}
		public ReturnStatementContext returnStatement(int i) {
			return getRuleContext(ReturnStatementContext.class,i);
		}
		public List<ObjectFunctionContext> objectFunction() {
			return getRuleContexts(ObjectFunctionContext.class);
		}
		public ObjectFunctionContext objectFunction(int i) {
			return getRuleContext(ObjectFunctionContext.class,i);
		}
		public List<TerminalNode> SEMI() { return getTokens(AngularParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(AngularParser.SEMI, i);
		}
		public List<FunctionCallContext> functionCall() {
			return getRuleContexts(FunctionCallContext.class);
		}
		public FunctionCallContext functionCall(int i) {
			return getRuleContext(FunctionCallContext.class,i);
		}
		public FunctionBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionBodyContext functionBody() throws RecognitionException {
		FunctionBodyContext _localctx = new FunctionBodyContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_functionBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(418);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611686020306486336L) != 0) || _la==LT || _la==IDENTIFIER) {
				{
				setState(416);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
				case 1:
					{
					setState(406);
					constDecleration();
					}
					break;
				case 2:
					{
					setState(407);
					variableDecleration();
					}
					break;
				case 3:
					{
					setState(408);
					enumDecleration();
					}
					break;
				case 4:
					{
					setState(409);
					assignValue();
					}
					break;
				case 5:
					{
					setState(410);
					functionAssignDecleration();
					}
					break;
				case 6:
					{
					setState(411);
					returnStatement();
					}
					break;
				case 7:
					{
					setState(412);
					objectFunction();
					setState(413);
					match(SEMI);
					}
					break;
				case 8:
					{
					setState(415);
					functionCall();
					}
					break;
				}
				}
				setState(420);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RouteDefinitionContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public List<RoutePropertyContext> routeProperty() {
			return getRuleContexts(RoutePropertyContext.class);
		}
		public RoutePropertyContext routeProperty(int i) {
			return getRuleContext(RoutePropertyContext.class,i);
		}
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public RouteDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_routeDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterRouteDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitRouteDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitRouteDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RouteDefinitionContext routeDefinition() throws RecognitionException {
		RouteDefinitionContext _localctx = new RouteDefinitionContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_routeDefinition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(421);
			match(LBRACE);
			setState(422);
			routeProperty();
			setState(427);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(423);
				match(COMMA);
				setState(424);
				routeProperty();
				}
				}
				setState(429);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(430);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RoutePropertyContext extends ParserRuleContext {
		public TerminalNode PATH() { return getToken(AngularParser.PATH, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TerminalNode COMPONENTR() { return getToken(AngularParser.COMPONENTR, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode REDIRECTTO() { return getToken(AngularParser.REDIRECTTO, 0); }
		public TerminalNode PATHMATCH() { return getToken(AngularParser.PATHMATCH, 0); }
		public TerminalNode CHILDREN() { return getToken(AngularParser.CHILDREN, 0); }
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public List<RouteDefinitionContext> routeDefinition() {
			return getRuleContexts(RouteDefinitionContext.class);
		}
		public RouteDefinitionContext routeDefinition(int i) {
			return getRuleContext(RouteDefinitionContext.class,i);
		}
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public RoutePropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_routeProperty; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterRouteProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitRouteProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitRouteProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RoutePropertyContext routeProperty() throws RecognitionException {
		RoutePropertyContext _localctx = new RoutePropertyContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_routeProperty);
		int _la;
		try {
			setState(457);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PATH:
				enterOuterAlt(_localctx, 1);
				{
				setState(432);
				match(PATH);
				setState(433);
				match(COLON);
				setState(434);
				match(STRING);
				}
				break;
			case COMPONENTR:
				enterOuterAlt(_localctx, 2);
				{
				setState(435);
				match(COMPONENTR);
				setState(436);
				match(COLON);
				setState(437);
				match(IDENTIFIER);
				}
				break;
			case REDIRECTTO:
				enterOuterAlt(_localctx, 3);
				{
				setState(438);
				match(REDIRECTTO);
				setState(439);
				match(COLON);
				setState(440);
				match(STRING);
				}
				break;
			case PATHMATCH:
				enterOuterAlt(_localctx, 4);
				{
				setState(441);
				match(PATHMATCH);
				setState(442);
				match(COLON);
				setState(443);
				match(STRING);
				}
				break;
			case CHILDREN:
				enterOuterAlt(_localctx, 5);
				{
				setState(444);
				match(CHILDREN);
				setState(445);
				match(COLON);
				setState(446);
				match(LBRACK);
				setState(447);
				routeDefinition();
				setState(452);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(448);
					match(COMMA);
					setState(449);
					routeDefinition();
					}
					}
					setState(454);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(455);
				match(RBRACK);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFunctionContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public List<FunctionVariableContext> functionVariable() {
			return getRuleContexts(FunctionVariableContext.class);
		}
		public FunctionVariableContext functionVariable(int i) {
			return getRuleContext(FunctionVariableContext.class,i);
		}
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllOptionsContext allOptions() {
			return getRuleContext(AllOptionsContext.class,0);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public ArrowFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterArrowFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitArrowFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitArrowFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionContext arrowFunction() throws RecognitionException {
		ArrowFunctionContext _localctx = new ArrowFunctionContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_arrowFunction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(459);
			match(LPAREN);
			setState(468);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(460);
				functionVariable();
				setState(465);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(461);
					match(COMMA);
					setState(462);
					functionVariable();
					}
					}
					setState(467);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(470);
			match(RPAREN);
			setState(473);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COLON) {
				{
				setState(471);
				match(COLON);
				setState(472);
				allOptions();
				}
			}

			setState(475);
			match(ASSIGN);
			setState(476);
			match(GT);
			setState(479);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,42,_ctx) ) {
			case 1:
				{
				setState(477);
				allValues();
				}
				break;
			case 2:
				{
				setState(478);
				expression();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueFunctionDeclerationContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(AngularParser.FUNCTION, 0); }
		public BaseFunctionDeclerationContext baseFunctionDecleration() {
			return getRuleContext(BaseFunctionDeclerationContext.class,0);
		}
		public ValueFunctionDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valueFunctionDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterValueFunctionDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitValueFunctionDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitValueFunctionDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueFunctionDeclerationContext valueFunctionDecleration() throws RecognitionException {
		ValueFunctionDeclerationContext _localctx = new ValueFunctionDeclerationContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_valueFunctionDecleration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(481);
			match(FUNCTION);
			setState(482);
			baseFunctionDecleration();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnDeclerationContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(AngularParser.RETURN, 0); }
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public OperatorDeclerationContext operatorDecleration() {
			return getRuleContext(OperatorDeclerationContext.class,0);
		}
		public ReturnDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterReturnDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitReturnDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitReturnDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnDeclerationContext returnDecleration() throws RecognitionException {
		ReturnDeclerationContext _localctx = new ReturnDeclerationContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_returnDecleration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(484);
			match(RETURN);
			setState(487);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,43,_ctx) ) {
			case 1:
				{
				setState(485);
				allValues();
				}
				break;
			case 2:
				{
				setState(486);
				operatorDecleration();
				}
				break;
			}
			setState(489);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogicOperationsContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(AngularParser.LT, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public TerminalNode EQ() { return getToken(AngularParser.EQ, 0); }
		public TerminalNode STRICT_EQ() { return getToken(AngularParser.STRICT_EQ, 0); }
		public TerminalNode NEQ() { return getToken(AngularParser.NEQ, 0); }
		public TerminalNode STRICT_NEQ() { return getToken(AngularParser.STRICT_NEQ, 0); }
		public LogicOperationsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logicOperations; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterLogicOperations(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitLogicOperations(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitLogicOperations(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LogicOperationsContext logicOperations() throws RecognitionException {
		LogicOperationsContext _localctx = new LogicOperationsContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_logicOperations);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(491);
			_la = _input.LA(1);
			if ( !(((((_la - 66)) & ~0x3f) == 0 && ((1L << (_la - 66)) & 123L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArithmeticDeclerationContext extends ParserRuleContext {
		public TerminalNode PLUS() { return getToken(AngularParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(AngularParser.MINUS, 0); }
		public TerminalNode MUL() { return getToken(AngularParser.MUL, 0); }
		public TerminalNode SLASH() { return getToken(AngularParser.SLASH, 0); }
		public TerminalNode MOD() { return getToken(AngularParser.MOD, 0); }
		public ArithmeticDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arithmeticDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterArithmeticDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitArithmeticDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitArithmeticDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArithmeticDeclerationContext arithmeticDecleration() throws RecognitionException {
		ArithmeticDeclerationContext _localctx = new ArithmeticDeclerationContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_arithmeticDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(493);
			_la = _input.LA(1);
			if ( !(((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 31L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SymbolsContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TerminalNode COMMA() { return getToken(AngularParser.COMMA, 0); }
		public TerminalNode DOT() { return getToken(AngularParser.DOT, 0); }
		public TerminalNode QUESTION() { return getToken(AngularParser.QUESTION, 0); }
		public TerminalNode AT() { return getToken(AngularParser.AT, 0); }
		public SymbolsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_symbols; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSymbols(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSymbols(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSymbols(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SymbolsContext symbols() throws RecognitionException {
		SymbolsContext _localctx = new SymbolsContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_symbols);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(495);
			_la = _input.LA(1);
			if ( !(((((_la - 62)) & ~0x3f) == 0 && ((1L << (_la - 62)) & 4128783L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OperatorContext extends ParserRuleContext {
		public List<AllValuesContext> allValues() {
			return getRuleContexts(AllValuesContext.class);
		}
		public AllValuesContext allValues(int i) {
			return getRuleContext(AllValuesContext.class,i);
		}
		public LogicOperationsContext logicOperations() {
			return getRuleContext(LogicOperationsContext.class,0);
		}
		public List<ArithmeticDeclerationContext> arithmeticDecleration() {
			return getRuleContexts(ArithmeticDeclerationContext.class);
		}
		public ArithmeticDeclerationContext arithmeticDecleration(int i) {
			return getRuleContext(ArithmeticDeclerationContext.class,i);
		}
		public OperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperatorContext operator() throws RecognitionException {
		OperatorContext _localctx = new OperatorContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_operator);
		int _la;
		try {
			setState(509);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,45,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(497);
				allValues();
				setState(498);
				logicOperations();
				setState(499);
				allValues();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(501);
				allValues();
				setState(505); 
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(502);
					arithmeticDecleration();
					setState(503);
					allValues();
					}
					}
					setState(507); 
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( ((((_la - 73)) & ~0x3f) == 0 && ((1L << (_la - 73)) & 31L) != 0) );
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OperatorDeclerationContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public OperatorContext operator() {
			return getRuleContext(OperatorContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public OperatorDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_operatorDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterOperatorDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitOperatorDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitOperatorDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OperatorDeclerationContext operatorDecleration() throws RecognitionException {
		OperatorDeclerationContext _localctx = new OperatorDeclerationContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_operatorDecleration);
		try {
			setState(516);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(511);
				match(LPAREN);
				setState(512);
				operator();
				setState(513);
				match(RPAREN);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(515);
				operator();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceDeclerationContext extends ParserRuleContext {
		public TerminalNode INTERFACE() { return getToken(AngularParser.INTERFACE, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<InterfaceObjectContext> interfaceObject() {
			return getRuleContexts(InterfaceObjectContext.class);
		}
		public InterfaceObjectContext interfaceObject(int i) {
			return getRuleContext(InterfaceObjectContext.class,i);
		}
		public InterfaceDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterInterfaceDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitInterfaceDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitInterfaceDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceDeclerationContext interfaceDecleration() throws RecognitionException {
		InterfaceDeclerationContext _localctx = new InterfaceDeclerationContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_interfaceDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(518);
			match(INTERFACE);
			setState(519);
			match(IDENTIFIER);
			setState(520);
			match(LBRACE);
			setState(524);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==IDENTIFIER) {
				{
				{
				setState(521);
				interfaceObject();
				}
				}
				setState(526);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(527);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceObjectContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TypeOptionsContext typeOptions() {
			return getRuleContext(TypeOptionsContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public InterfaceObjectContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceObject; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterInterfaceObject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitInterfaceObject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitInterfaceObject(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceObjectContext interfaceObject() throws RecognitionException {
		InterfaceObjectContext _localctx = new InterfaceObjectContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_interfaceObject);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(529);
			match(IDENTIFIER);
			setState(530);
			match(COLON);
			setState(531);
			typeOptions();
			setState(532);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassObjectDeclerationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public ClassValueContext classValue() {
			return getRuleContext(ClassValueContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public TerminalNode LET() { return getToken(AngularParser.LET, 0); }
		public TerminalNode VAR() { return getToken(AngularParser.VAR, 0); }
		public TerminalNode CONST() { return getToken(AngularParser.CONST, 0); }
		public ClassObjectDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classObjectDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassObjectDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassObjectDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassObjectDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassObjectDeclerationContext classObjectDecleration() throws RecognitionException {
		ClassObjectDeclerationContext _localctx = new ClassObjectDeclerationContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_classObjectDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(534);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1879048192L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(535);
			match(IDENTIFIER);
			setState(536);
			match(ASSIGN);
			setState(537);
			classValue();
			setState(538);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclerationContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(AngularParser.CLASS, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(AngularParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(AngularParser.IDENTIFIER, i);
		}
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public TerminalNode EXTENDS() { return getToken(AngularParser.EXTENDS, 0); }
		public List<ClassBodyContext> classBody() {
			return getRuleContexts(ClassBodyContext.class);
		}
		public ClassBodyContext classBody(int i) {
			return getRuleContext(ClassBodyContext.class,i);
		}
		public ClassDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDeclerationContext classDecleration() throws RecognitionException {
		ClassDeclerationContext _localctx = new ClassDeclerationContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_classDecleration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(540);
			match(CLASS);
			setState(541);
			match(IDENTIFIER);
			setState(544);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(542);
				match(EXTENDS);
				setState(543);
				match(IDENTIFIER);
				}
			}

			setState(546);
			match(LBRACE);
			setState(550);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==SUPER || ((((_la - 107)) & ~0x3f) == 0 && ((1L << (_la - 107)) & 1031L) != 0)) {
				{
				{
				setState(547);
				classBody();
				}
				}
				setState(552);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(553);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public VariableDeclerationWithinClassContext variableDeclerationWithinClass() {
			return getRuleContext(VariableDeclerationWithinClassContext.class,0);
		}
		public FunctionDeclerationWithinClassContext functionDeclerationWithinClass() {
			return getRuleContext(FunctionDeclerationWithinClassContext.class,0);
		}
		public FunctionCallContext functionCall() {
			return getRuleContext(FunctionCallContext.class,0);
		}
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_classBody);
		try {
			setState(558);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,50,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(555);
				variableDeclerationWithinClass();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(556);
				functionDeclerationWithinClass();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(557);
				functionCall();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ModuleDeclerationContext extends ParserRuleContext {
		public TerminalNode EXPORT() { return getToken(AngularParser.EXPORT, 0); }
		public ClassDeclerationContext classDecleration() {
			return getRuleContext(ClassDeclerationContext.class,0);
		}
		public InterfaceDeclerationContext interfaceDecleration() {
			return getRuleContext(InterfaceDeclerationContext.class,0);
		}
		public ModuleDeclerationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moduleDecleration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterModuleDecleration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitModuleDecleration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitModuleDecleration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ModuleDeclerationContext moduleDecleration() throws RecognitionException {
		ModuleDeclerationContext _localctx = new ModuleDeclerationContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_moduleDecleration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(560);
			match(EXPORT);
			setState(563);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CLASS:
				{
				setState(561);
				classDecleration();
				}
				break;
			case INTERFACE:
				{
				setState(562);
				interfaceDecleration();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportModuleContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(AngularParser.IMPORT, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public TerminalNode FROM() { return getToken(AngularParser.FROM, 0); }
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public ImportModuleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importModule; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterImportModule(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitImportModule(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitImportModule(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportModuleContext importModule() throws RecognitionException {
		ImportModuleContext _localctx = new ImportModuleContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_importModule);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(565);
			match(IMPORT);
			setState(566);
			match(LBRACE);
			setState(567);
			match(IDENTIFIER);
			setState(568);
			match(RBRACE);
			setState(569);
			match(FROM);
			setState(570);
			match(STRING);
			setState(571);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayOptionsContext extends ParserRuleContext {
		public TypeOptionsContext typeOptions() {
			return getRuleContext(TypeOptionsContext.class,0);
		}
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public TerminalNode ARRAY() { return getToken(AngularParser.ARRAY, 0); }
		public TerminalNode LT() { return getToken(AngularParser.LT, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public ArrayOptionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayOptions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterArrayOptions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitArrayOptions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitArrayOptions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayOptionsContext arrayOptions() throws RecognitionException {
		ArrayOptionsContext _localctx = new ArrayOptionsContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_arrayOptions);
		try {
			setState(582);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BOOLEAN_DT:
			case STRING_DT:
			case NUMBER_DT:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(573);
				typeOptions();
				setState(574);
				match(LBRACK);
				setState(575);
				match(RBRACK);
				}
				break;
			case ARRAY:
				enterOuterAlt(_localctx, 2);
				{
				setState(577);
				match(ARRAY);
				setState(578);
				match(LT);
				setState(579);
				typeOptions();
				setState(580);
				match(GT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TupleOptionsContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public List<TypeOptionsContext> typeOptions() {
			return getRuleContexts(TypeOptionsContext.class);
		}
		public TypeOptionsContext typeOptions(int i) {
			return getRuleContext(TypeOptionsContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public TupleOptionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tupleOptions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTupleOptions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTupleOptions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTupleOptions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TupleOptionsContext tupleOptions() throws RecognitionException {
		TupleOptionsContext _localctx = new TupleOptionsContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_tupleOptions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(584);
			match(LBRACK);
			setState(593);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (((((_la - 107)) & ~0x3f) == 0 && ((1L << (_la - 107)) & 1031L) != 0)) {
				{
				setState(585);
				typeOptions();
				setState(590);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(586);
					match(COMMA);
					setState(587);
					typeOptions();
					}
					}
					setState(592);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(595);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeOptionsContext extends ParserRuleContext {
		public TerminalNode NUMBER_DT() { return getToken(AngularParser.NUMBER_DT, 0); }
		public TerminalNode STRING_DT() { return getToken(AngularParser.STRING_DT, 0); }
		public TerminalNode BOOLEAN_DT() { return getToken(AngularParser.BOOLEAN_DT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TypeOptionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeOptions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTypeOptions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTypeOptions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTypeOptions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeOptionsContext typeOptions() throws RecognitionException {
		TypeOptionsContext _localctx = new TypeOptionsContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_typeOptions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(597);
			_la = _input.LA(1);
			if ( !(((((_la - 107)) & ~0x3f) == 0 && ((1L << (_la - 107)) & 1031L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AllOptionsContext extends ParserRuleContext {
		public TypeOptionsContext typeOptions() {
			return getRuleContext(TypeOptionsContext.class,0);
		}
		public TupleOptionsContext tupleOptions() {
			return getRuleContext(TupleOptionsContext.class,0);
		}
		public ArrayOptionsContext arrayOptions() {
			return getRuleContext(ArrayOptionsContext.class,0);
		}
		public AllOptionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_allOptions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAllOptions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAllOptions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAllOptions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AllOptionsContext allOptions() throws RecognitionException {
		AllOptionsContext _localctx = new AllOptionsContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_allOptions);
		try {
			setState(602);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(599);
				typeOptions();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(600);
				tupleOptions();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(601);
				arrayOptions();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayValuesContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public List<AllValuesContext> allValues() {
			return getRuleContexts(AllValuesContext.class);
		}
		public AllValuesContext allValues(int i) {
			return getRuleContext(AllValuesContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public ArrayValuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayValues; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterArrayValues(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitArrayValues(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitArrayValues(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayValuesContext arrayValues() throws RecognitionException {
		ArrayValuesContext _localctx = new ArrayValuesContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_arrayValues);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(604);
			match(LBRACK);
			setState(616);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5764607523034284032L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 15973704929378309L) != 0)) {
				{
				setState(605);
				allValues();
				setState(610);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,56,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(606);
						match(COMMA);
						setState(607);
						allValues();
						}
						} 
					}
					setState(612);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,56,_ctx);
				}
				setState(614);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(613);
					match(COMMA);
					}
				}

				}
			}

			setState(618);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueOptionsContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TerminalNode NUMBER() { return getToken(AngularParser.NUMBER, 0); }
		public TerminalNode BOOLEAN() { return getToken(AngularParser.BOOLEAN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public ValueOptionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_valueOptions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterValueOptions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitValueOptions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitValueOptions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ValueOptionsContext valueOptions() throws RecognitionException {
		ValueOptionsContext _localctx = new ValueOptionsContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_valueOptions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(620);
			_la = _input.LA(1);
			if ( !(((((_la - 110)) & ~0x3f) == 0 && ((1L << (_la - 110)) & 225L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public AssertionValueContext assertionValue() {
			return getRuleContext(AssertionValueContext.class,0);
		}
		public TerminalNode THIS() { return getToken(AngularParser.THIS, 0); }
		public TerminalNode SUPER() { return getToken(AngularParser.SUPER, 0); }
		public ObjectContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_object; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObject(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObject(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObject(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectContext object() throws RecognitionException {
		ObjectContext _localctx = new ObjectContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_object);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(636);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SUPER:
			case THIS:
			case LT:
			case IDENTIFIER:
				{
				setState(626);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,59,_ctx) ) {
				case 1:
					{
					setState(622);
					match(IDENTIFIER);
					}
					break;
				case 2:
					{
					setState(623);
					assertionValue();
					}
					break;
				case 3:
					{
					setState(624);
					match(THIS);
					}
					break;
				case 4:
					{
					setState(625);
					match(SUPER);
					}
					break;
				}
				}
				break;
			case LPAREN:
				{
				setState(628);
				match(LPAREN);
				setState(633);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,60,_ctx) ) {
				case 1:
					{
					setState(629);
					match(IDENTIFIER);
					}
					break;
				case 2:
					{
					setState(630);
					assertionValue();
					}
					break;
				case 3:
					{
					setState(631);
					match(THIS);
					}
					break;
				case 4:
					{
					setState(632);
					match(SUPER);
					}
					break;
				}
				setState(635);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectValueContext extends ParserRuleContext {
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public List<TerminalNode> DOT() { return getTokens(AngularParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(AngularParser.DOT, i);
		}
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode THIS() { return getToken(AngularParser.THIS, 0); }
		public TerminalNode SUPER() { return getToken(AngularParser.SUPER, 0); }
		public ObjectValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObjectValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObjectValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObjectValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectValueContext objectValue() throws RecognitionException {
		ObjectValueContext _localctx = new ObjectValueContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_objectValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(640);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,62,_ctx) ) {
			case 1:
				{
				setState(638);
				_la = _input.LA(1);
				if ( !(_la==SUPER || _la==THIS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(639);
				match(DOT);
				}
				break;
			}
			setState(642);
			object();
			setState(643);
			match(DOT);
			setState(644);
			match(IDENTIFIER);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectFunctionContext extends ParserRuleContext {
		public ObjectContext object() {
			return getRuleContext(ObjectContext.class,0);
		}
		public List<TerminalNode> DOT() { return getTokens(AngularParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(AngularParser.DOT, i);
		}
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TerminalNode THIS() { return getToken(AngularParser.THIS, 0); }
		public TerminalNode SUPER() { return getToken(AngularParser.SUPER, 0); }
		public List<AllValuesContext> allValues() {
			return getRuleContexts(AllValuesContext.class);
		}
		public AllValuesContext allValues(int i) {
			return getRuleContext(AllValuesContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public ObjectFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectFunction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterObjectFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitObjectFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitObjectFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectFunctionContext objectFunction() throws RecognitionException {
		ObjectFunctionContext _localctx = new ObjectFunctionContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_objectFunction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(648);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,63,_ctx) ) {
			case 1:
				{
				setState(646);
				_la = _input.LA(1);
				if ( !(_la==SUPER || _la==THIS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(647);
				match(DOT);
				}
				break;
			}
			setState(650);
			object();
			setState(651);
			match(DOT);
			setState(652);
			match(IDENTIFIER);
			setState(653);
			match(LPAREN);
			setState(662);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5764607523034284032L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 15973704929378309L) != 0)) {
				{
				{
				setState(654);
				allValues();
				}
				setState(659);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(655);
					match(COMMA);
					setState(656);
					allValues();
					}
					}
					setState(661);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(664);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssertionValueContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode AS() { return getToken(AngularParser.AS, 0); }
		public TypeOptionsContext typeOptions() {
			return getRuleContext(TypeOptionsContext.class,0);
		}
		public TerminalNode LT() { return getToken(AngularParser.LT, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public AssertionValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assertionValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAssertionValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAssertionValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAssertionValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssertionValueContext assertionValue() throws RecognitionException {
		AssertionValueContext _localctx = new AssertionValueContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_assertionValue);
		try {
			setState(674);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(666);
				match(IDENTIFIER);
				setState(667);
				match(AS);
				setState(668);
				typeOptions();
				}
				break;
			case LT:
				enterOuterAlt(_localctx, 2);
				{
				setState(669);
				match(LT);
				setState(670);
				typeOptions();
				setState(671);
				match(GT);
				setState(672);
				match(IDENTIFIER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AllValuesContext extends ParserRuleContext {
		public RouteDefinitionContext routeDefinition() {
			return getRuleContext(RouteDefinitionContext.class,0);
		}
		public JsonContext json() {
			return getRuleContext(JsonContext.class,0);
		}
		public ValueOptionsContext valueOptions() {
			return getRuleContext(ValueOptionsContext.class,0);
		}
		public ObjectValueContext objectValue() {
			return getRuleContext(ObjectValueContext.class,0);
		}
		public ObjectFunctionContext objectFunction() {
			return getRuleContext(ObjectFunctionContext.class,0);
		}
		public ArrayValuesContext arrayValues() {
			return getRuleContext(ArrayValuesContext.class,0);
		}
		public AssertionValueContext assertionValue() {
			return getRuleContext(AssertionValueContext.class,0);
		}
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public InterfaceValuesContext interfaceValues() {
			return getRuleContext(InterfaceValuesContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode NULL() { return getToken(AngularParser.NULL, 0); }
		public AllValuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_allValues; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAllValues(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAllValues(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAllValues(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AllValuesContext allValues() throws RecognitionException {
		AllValuesContext _localctx = new AllValuesContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_allValues);
		try {
			setState(687);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,67,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(676);
				routeDefinition();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(677);
				json();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(678);
				valueOptions();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(679);
				objectValue();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(680);
				objectFunction();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(681);
				arrayValues();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(682);
				assertionValue();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(683);
				arrowFunction();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(684);
				interfaceValues();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(685);
				expression();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(686);
				match(NULL);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignValueContext extends ParserRuleContext {
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public ObjectValueContext objectValue() {
			return getRuleContext(ObjectValueContext.class,0);
		}
		public AssignValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAssignValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAssignValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAssignValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignValueContext assignValue() throws RecognitionException {
		AssignValueContext _localctx = new AssignValueContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_assignValue);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(691);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,68,_ctx) ) {
			case 1:
				{
				setState(689);
				match(IDENTIFIER);
				}
				break;
			case 2:
				{
				setState(690);
				objectValue();
				}
				break;
			}
			setState(693);
			match(ASSIGN);
			setState(694);
			allValues();
			setState(695);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceValuesContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<InterfaceValueContext> interfaceValue() {
			return getRuleContexts(InterfaceValueContext.class);
		}
		public InterfaceValueContext interfaceValue(int i) {
			return getRuleContext(InterfaceValueContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public InterfaceValuesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceValues; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterInterfaceValues(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitInterfaceValues(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitInterfaceValues(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceValuesContext interfaceValues() throws RecognitionException {
		InterfaceValuesContext _localctx = new InterfaceValuesContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_interfaceValues);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(697);
			match(LBRACE);
			setState(706);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611686018427437056L) != 0) || _la==LT || _la==IDENTIFIER) {
				{
				setState(698);
				interfaceValue();
				setState(703);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(699);
					match(COMMA);
					setState(700);
					interfaceValue();
					}
					}
					setState(705);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(708);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InterfaceValueContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public ObjectFunctionContext objectFunction() {
			return getRuleContext(ObjectFunctionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public InterfaceValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_interfaceValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterInterfaceValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitInterfaceValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitInterfaceValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InterfaceValueContext interfaceValue() throws RecognitionException {
		InterfaceValueContext _localctx = new InterfaceValueContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_interfaceValue);
		try {
			setState(716);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,71,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(710);
				match(IDENTIFIER);
				setState(711);
				match(COLON);
				setState(712);
				allValues();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(713);
				objectFunction();
				setState(714);
				match(SEMI);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassValueContext extends ParserRuleContext {
		public TerminalNode NEW() { return getToken(AngularParser.NEW, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public List<AllValuesContext> allValues() {
			return getRuleContexts(AllValuesContext.class);
		}
		public AllValuesContext allValues(int i) {
			return getRuleContext(AllValuesContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public ClassValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClassValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClassValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClassValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassValueContext classValue() throws RecognitionException {
		ClassValueContext _localctx = new ClassValueContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_classValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(718);
			match(NEW);
			setState(719);
			match(IDENTIFIER);
			setState(720);
			match(LPAREN);
			{
			setState(721);
			allValues();
			setState(726);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(722);
				match(COMMA);
				setState(723);
				allValues();
				}
				}
				setState(728);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
			setState(729);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(AngularParser.RETURN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterReturnStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitReturnStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitReturnStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_returnStatement);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(731);
			match(RETURN);
			setState(732);
			expression();
			setState(733);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionCallContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TerminalNode SEMI() { return getToken(AngularParser.SEMI, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode SUPER() { return getToken(AngularParser.SUPER, 0); }
		public List<AllValuesContext> allValues() {
			return getRuleContexts(AllValuesContext.class);
		}
		public AllValuesContext allValues(int i) {
			return getRuleContext(AllValuesContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public FunctionCallContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionCall; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterFunctionCall(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitFunctionCall(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitFunctionCall(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionCallContext functionCall() throws RecognitionException {
		FunctionCallContext _localctx = new FunctionCallContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_functionCall);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(735);
			_la = _input.LA(1);
			if ( !(_la==SUPER || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(736);
			match(LPAREN);
			setState(745);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 5764607523034284032L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 15973704929378309L) != 0)) {
				{
				setState(737);
				allValues();
				setState(742);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(738);
					match(COMMA);
					setState(739);
					allValues();
					}
					}
					setState(744);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(747);
			match(RPAREN);
			setState(748);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JsonContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<JsonBodyContext> jsonBody() {
			return getRuleContexts(JsonBodyContext.class);
		}
		public JsonBodyContext jsonBody(int i) {
			return getRuleContext(JsonBodyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public JsonContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_json; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterJson(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitJson(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitJson(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsonContext json() throws RecognitionException {
		JsonContext _localctx = new JsonContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_json);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(750);
			match(LBRACE);
			setState(759);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(751);
				jsonBody();
				setState(756);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(752);
						match(COMMA);
						setState(753);
						jsonBody();
						}
						} 
					}
					setState(758);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,75,_ctx);
				}
				}
			}

			setState(762);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(761);
				match(COMMA);
				}
			}

			setState(764);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class JsonBodyContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public AllValuesContext allValues() {
			return getRuleContext(AllValuesContext.class,0);
		}
		public JsonBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_jsonBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterJsonBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitJsonBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitJsonBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final JsonBodyContext jsonBody() throws RecognitionException {
		JsonBodyContext _localctx = new JsonBodyContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_jsonBody);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(766);
			match(IDENTIFIER);
			setState(767);
			match(COLON);
			setState(768);
			allValues();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public StringLiteralContext stringLiteral() {
			return getRuleContext(StringLiteralContext.class,0);
		}
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public AdditionExpressionContext additionExpression() {
			return getRuleContext(AdditionExpressionContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public ObjectValueContext objectValue() {
			return getRuleContext(ObjectValueContext.class,0);
		}
		public ArrayValuesContext arrayValues() {
			return getRuleContext(ArrayValuesContext.class,0);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_expression);
		try {
			setState(780);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,78,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(770);
				stringLiteral();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(771);
				match(STRING);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(772);
				match(IDENTIFIER);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(773);
				additionExpression(0);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(774);
				match(LPAREN);
				setState(775);
				expression();
				setState(776);
				match(RPAREN);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(778);
				objectValue();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(779);
				arrayValues();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AdditionExpressionContext extends ParserRuleContext {
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TerminalNode PLUS() { return getToken(AngularParser.PLUS, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public AdditionExpressionContext additionExpression() {
			return getRuleContext(AdditionExpressionContext.class,0);
		}
		public AdditionExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_additionExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAdditionExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAdditionExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAdditionExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdditionExpressionContext additionExpression() throws RecognitionException {
		return additionExpression(0);
	}

	private AdditionExpressionContext additionExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		AdditionExpressionContext _localctx = new AdditionExpressionContext(_ctx, _parentState);
		AdditionExpressionContext _prevctx = _localctx;
		int _startState = 118;
		enterRecursionRule(_localctx, 118, RULE_additionExpression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(789);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STRING:
				{
				setState(783);
				match(STRING);
				setState(784);
				match(PLUS);
				setState(785);
				expression();
				}
				break;
			case IDENTIFIER:
				{
				setState(786);
				match(IDENTIFIER);
				setState(787);
				match(PLUS);
				setState(788);
				expression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(796);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,80,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new AdditionExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_additionExpression);
					setState(791);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(792);
					match(PLUS);
					setState(793);
					expression();
					}
					} 
				}
				setState(798);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,80,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StringLiteralContext extends ParserRuleContext {
		public List<TerminalNode> LITERAL() { return getTokens(AngularParser.LITERAL); }
		public TerminalNode LITERAL(int i) {
			return getToken(AngularParser.LITERAL, i);
		}
		public List<LiteralExpressionContext> literalExpression() {
			return getRuleContexts(LiteralExpressionContext.class);
		}
		public LiteralExpressionContext literalExpression(int i) {
			return getRuleContext(LiteralExpressionContext.class,i);
		}
		public StringLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stringLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStringLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStringLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStringLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StringLiteralContext stringLiteral() throws RecognitionException {
		StringLiteralContext _localctx = new StringLiteralContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_stringLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(799);
			match(LITERAL);
			setState(803);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 62)) & ~0x3f) == 0 && ((1L << (_la - 62)) & 54043195541028799L) != 0)) {
				{
				{
				setState(800);
				literalExpression();
				}
				}
				setState(805);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(806);
			match(LITERAL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralExpressionContext extends ParserRuleContext {
		public TemplateSubstitutionContext templateSubstitution() {
			return getRuleContext(TemplateSubstitutionContext.class,0);
		}
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public ArithmeticDeclerationContext arithmeticDecleration() {
			return getRuleContext(ArithmeticDeclerationContext.class,0);
		}
		public LogicOperationsContext logicOperations() {
			return getRuleContext(LogicOperationsContext.class,0);
		}
		public SymbolsContext symbols() {
			return getRuleContext(SymbolsContext.class,0);
		}
		public TerminalNode NUMBER() { return getToken(AngularParser.NUMBER, 0); }
		public LiteralExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literalExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterLiteralExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitLiteralExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitLiteralExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralExpressionContext literalExpression() throws RecognitionException {
		LiteralExpressionContext _localctx = new LiteralExpressionContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_literalExpression);
		try {
			setState(814);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SDOLLAR:
				enterOuterAlt(_localctx, 1);
				{
				setState(808);
				templateSubstitution();
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(809);
				match(IDENTIFIER);
				}
				break;
			case PLUS:
			case MINUS:
			case MUL:
			case SLASH:
			case MOD:
				enterOuterAlt(_localctx, 3);
				{
				setState(810);
				arithmeticDecleration();
				}
				break;
			case LT:
			case GT:
			case EQ:
			case STRICT_EQ:
			case NEQ:
			case STRICT_NEQ:
				enterOuterAlt(_localctx, 4);
				{
				setState(811);
				logicOperations();
				}
				break;
			case LPAREN:
			case RPAREN:
			case LBRACK:
			case RBRACK:
			case SEMI:
			case COLON:
			case COMMA:
			case DOT:
			case QUESTION:
			case AT:
				enterOuterAlt(_localctx, 5);
				{
				setState(812);
				symbols();
				}
				break;
			case NUMBER:
				enterOuterAlt(_localctx, 6);
				{
				setState(813);
				match(NUMBER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateSubstitutionContext extends ParserRuleContext {
		public TerminalNode SDOLLAR() { return getToken(AngularParser.SDOLLAR, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public TemplateSubstitutionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateSubstitution; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTemplateSubstitution(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTemplateSubstitution(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTemplateSubstitution(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateSubstitutionContext templateSubstitution() throws RecognitionException {
		TemplateSubstitutionContext _localctx = new TemplateSubstitutionContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_templateSubstitution);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(816);
			match(SDOLLAR);
			setState(817);
			match(LBRACE);
			setState(818);
			expression();
			setState(819);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AccessModifiersContext extends ParserRuleContext {
		public TerminalNode PUBLIC() { return getToken(AngularParser.PUBLIC, 0); }
		public TerminalNode PRIVATE() { return getToken(AngularParser.PRIVATE, 0); }
		public TerminalNode PROTECTED() { return getToken(AngularParser.PROTECTED, 0); }
		public AccessModifiersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_accessModifiers; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterAccessModifiers(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitAccessModifiers(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitAccessModifiers(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AccessModifiersContext accessModifiers() throws RecognitionException {
		AccessModifiersContext _localctx = new AccessModifiersContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_accessModifiers);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(821);
			_la = _input.LA(1);
			if ( !(((((_la - 112)) & ~0x3f) == 0 && ((1L << (_la - 112)) & 7L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentContext extends ParserRuleContext {
		public TerminalNode COMPONENT() { return getToken(AngularParser.COMPONENT, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class,0);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public TemplateUrlContext templateUrl() {
			return getRuleContext(TemplateUrlContext.class,0);
		}
		public TemplateContext template() {
			return getRuleContext(TemplateContext.class,0);
		}
		public StyleUrlsContext styleUrls() {
			return getRuleContext(StyleUrlsContext.class,0);
		}
		public StylesContext styles() {
			return getRuleContext(StylesContext.class,0);
		}
		public List<ComponentBodyContext> componentBody() {
			return getRuleContexts(ComponentBodyContext.class);
		}
		public ComponentBodyContext componentBody(int i) {
			return getRuleContext(ComponentBodyContext.class,i);
		}
		public ComponentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_component; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentContext component() throws RecognitionException {
		ComponentContext _localctx = new ComponentContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_component);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(823);
			match(COMPONENT);
			setState(824);
			match(LPAREN);
			setState(825);
			match(LBRACE);
			setState(826);
			selector();
			setState(827);
			match(COMMA);
			setState(836);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(828);
				componentBody();
				setState(833);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,83,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(829);
						match(COMMA);
						setState(830);
						componentBody();
						}
						} 
					}
					setState(835);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,83,_ctx);
				}
				}
			}

			setState(838);
			match(COMMA);
			setState(841);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TEMPLATEURL:
				{
				setState(839);
				templateUrl();
				}
				break;
			case TEMPLATE:
				{
				setState(840);
				template();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(843);
			match(COMMA);
			setState(846);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STYLEURLS:
				{
				setState(844);
				styleUrls();
				}
				break;
			case STYLES:
				{
				setState(845);
				styles();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(849);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==COMMA) {
				{
				setState(848);
				match(COMMA);
				}
			}

			setState(851);
			match(RBRACE);
			setState(852);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentBodyContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(AngularParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(AngularParser.IDENTIFIER, i);
		}
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public List<TerminalNode> STRING() { return getTokens(AngularParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AngularParser.STRING, i);
		}
		public List<TerminalNode> BOOLEAN() { return getTokens(AngularParser.BOOLEAN); }
		public TerminalNode BOOLEAN(int i) {
			return getToken(AngularParser.BOOLEAN, i);
		}
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public ComponentBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterComponentBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitComponentBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitComponentBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ComponentBodyContext componentBody() throws RecognitionException {
		ComponentBodyContext _localctx = new ComponentBodyContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_componentBody);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(854);
			match(IDENTIFIER);
			setState(855);
			match(COLON);
			setState(869);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BOOLEAN:
			case STRING:
			case IDENTIFIER:
				{
				setState(856);
				_la = _input.LA(1);
				if ( !(((((_la - 110)) & ~0x3f) == 0 && ((1L << (_la - 110)) & 161L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case LBRACK:
				{
				{
				setState(857);
				match(LBRACK);
				setState(866);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (((((_la - 110)) & ~0x3f) == 0 && ((1L << (_la - 110)) & 161L) != 0)) {
					{
					setState(858);
					_la = _input.LA(1);
					if ( !(((((_la - 110)) & ~0x3f) == 0 && ((1L << (_la - 110)) & 161L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(863);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(859);
						match(COMMA);
						setState(860);
						_la = _input.LA(1);
						if ( !(((((_la - 110)) & ~0x3f) == 0 && ((1L << (_la - 110)) & 161L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						}
						setState(865);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(868);
				match(RBRACK);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorContext extends ParserRuleContext {
		public TerminalNode SELECTOR() { return getToken(AngularParser.SELECTOR, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public SelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelectorContext selector() throws RecognitionException {
		SelectorContext _localctx = new SelectorContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_selector);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(871);
			match(SELECTOR);
			setState(872);
			match(COLON);
			setState(873);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateContext extends ParserRuleContext {
		public TerminalNode TEMPLATE() { return getToken(AngularParser.TEMPLATE, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public List<TerminalNode> LITERAL() { return getTokens(AngularParser.LITERAL); }
		public TerminalNode LITERAL(int i) {
			return getToken(AngularParser.LITERAL, i);
		}
		public HtmlContext html() {
			return getRuleContext(HtmlContext.class,0);
		}
		public TemplateContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_template; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTemplate(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTemplate(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTemplate(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateContext template() throws RecognitionException {
		TemplateContext _localctx = new TemplateContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_template);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(875);
			match(TEMPLATE);
			setState(876);
			match(COLON);
			setState(877);
			match(LITERAL);
			setState(878);
			html();
			setState(879);
			match(LITERAL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateUrlContext extends ParserRuleContext {
		public TerminalNode TEMPLATEURL() { return getToken(AngularParser.TEMPLATEURL, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TemplateUrlContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateUrl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterTemplateUrl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitTemplateUrl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitTemplateUrl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateUrlContext templateUrl() throws RecognitionException {
		TemplateUrlContext _localctx = new TemplateUrlContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_templateUrl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(881);
			match(TEMPLATEURL);
			setState(882);
			match(COLON);
			setState(883);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StyleContext extends ParserRuleContext {
		public List<TerminalNode> LITERAL() { return getTokens(AngularParser.LITERAL); }
		public TerminalNode LITERAL(int i) {
			return getToken(AngularParser.LITERAL, i);
		}
		public List<CssContext> css() {
			return getRuleContexts(CssContext.class);
		}
		public CssContext css(int i) {
			return getRuleContext(CssContext.class,i);
		}
		public StyleContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_style; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStyle(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStyle(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStyle(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StyleContext style() throws RecognitionException {
		StyleContext _localctx = new StyleContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_style);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(885);
			match(LITERAL);
			setState(889);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 81)) & ~0x3f) == 0 && ((1L << (_la - 81)) & 68719476801L) != 0)) {
				{
				{
				setState(886);
				css();
				}
				}
				setState(891);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(892);
			match(LITERAL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StylesContext extends ParserRuleContext {
		public TerminalNode STYLES() { return getToken(AngularParser.STYLES, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public List<StyleContext> style() {
			return getRuleContexts(StyleContext.class);
		}
		public StyleContext style(int i) {
			return getRuleContext(StyleContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public StylesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_styles; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStyles(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStyles(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStyles(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StylesContext styles() throws RecognitionException {
		StylesContext _localctx = new StylesContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_styles);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(894);
			match(STYLES);
			setState(895);
			match(COLON);
			setState(896);
			match(LBRACK);
			setState(905);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LITERAL) {
				{
				setState(897);
				style();
				setState(902);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(898);
					match(COMMA);
					setState(899);
					style();
					}
					}
					setState(904);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(907);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StyleUrlsContext extends ParserRuleContext {
		public TerminalNode STYLEURLS() { return getToken(AngularParser.STYLEURLS, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TerminalNode LBRACK() { return getToken(AngularParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(AngularParser.RBRACK, 0); }
		public List<TerminalNode> STRING() { return getTokens(AngularParser.STRING); }
		public TerminalNode STRING(int i) {
			return getToken(AngularParser.STRING, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public StyleUrlsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_styleUrls; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterStyleUrls(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitStyleUrls(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitStyleUrls(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StyleUrlsContext styleUrls() throws RecognitionException {
		StyleUrlsContext _localctx = new StyleUrlsContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_styleUrls);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(909);
			match(STYLEURLS);
			setState(910);
			match(COLON);
			setState(911);
			match(LBRACK);
			setState(920);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==STRING) {
				{
				setState(912);
				match(STRING);
				setState(917);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(913);
					match(COMMA);
					setState(914);
					match(STRING);
					}
					}
					setState(919);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(922);
			match(RBRACK);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ServiceContext extends ParserRuleContext {
		public TerminalNode INJECTABLE() { return getToken(AngularParser.INJECTABLE, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public List<ComponentBodyContext> componentBody() {
			return getRuleContexts(ComponentBodyContext.class);
		}
		public ComponentBodyContext componentBody(int i) {
			return getRuleContext(ComponentBodyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public ServiceContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_service; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterService(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitService(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitService(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ServiceContext service() throws RecognitionException {
		ServiceContext _localctx = new ServiceContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_service);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(924);
			match(INJECTABLE);
			setState(925);
			match(LPAREN);
			setState(926);
			match(LBRACE);
			setState(935);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(927);
				componentBody();
				setState(932);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(928);
					match(COMMA);
					setState(929);
					componentBody();
					}
					}
					setState(934);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(937);
			match(RBRACE);
			setState(938);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlContext extends ParserRuleContext {
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public HtmlContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_html; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtml(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtml(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtml(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlContext html() throws RecognitionException {
		HtmlContext _localctx = new HtmlContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_html);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(943);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LT) {
				{
				{
				setState(940);
				htmlElement();
				}
				}
				setState(945);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlElementContext extends ParserRuleContext {
		public HtmlTagContext htmlTag() {
			return getRuleContext(HtmlTagContext.class,0);
		}
		public ClosingHtmlTagContext closingHtmlTag() {
			return getRuleContext(ClosingHtmlTagContext.class,0);
		}
		public List<HtmlElementContext> htmlElement() {
			return getRuleContexts(HtmlElementContext.class);
		}
		public HtmlElementContext htmlElement(int i) {
			return getRuleContext(HtmlElementContext.class,i);
		}
		public List<HtmlExpressionsContext> htmlExpressions() {
			return getRuleContexts(HtmlExpressionsContext.class);
		}
		public HtmlExpressionsContext htmlExpressions(int i) {
			return getRuleContext(HtmlExpressionsContext.class,i);
		}
		public SelfClosingTagContext selfClosingTag() {
			return getRuleContext(SelfClosingTagContext.class,0);
		}
		public HtmlElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlElementContext htmlElement() throws RecognitionException {
		HtmlElementContext _localctx = new HtmlElementContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_htmlElement);
		try {
			int _alt;
			setState(957);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,101,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(946);
				htmlTag();
				setState(951);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,100,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						setState(949);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case LT:
							{
							setState(947);
							htmlElement();
							}
							break;
						case LPAREN:
						case DATA_BINDING_START:
						case NUMBER:
						case IDENTIFIER:
						case ARABIC:
							{
							setState(948);
							htmlExpressions(0);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						} 
					}
					setState(953);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,100,_ctx);
				}
				setState(954);
				closingHtmlTag();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(956);
				selfClosingTag();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlTagContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(AngularParser.LT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public List<HtmlTemplateTypeContext> htmlTemplateType() {
			return getRuleContexts(HtmlTemplateTypeContext.class);
		}
		public HtmlTemplateTypeContext htmlTemplateType(int i) {
			return getRuleContext(HtmlTemplateTypeContext.class,i);
		}
		public List<HtmlTagDataContext> htmlTagData() {
			return getRuleContexts(HtmlTagDataContext.class);
		}
		public HtmlTagDataContext htmlTagData(int i) {
			return getRuleContext(HtmlTagDataContext.class,i);
		}
		public HtmlTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlTagContext htmlTag() throws RecognitionException {
		HtmlTagContext _localctx = new HtmlTagContext(_ctx, getState());
		enterRule(_localctx, 150, RULE_htmlTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(959);
			match(LT);
			setState(960);
			match(IDENTIFIER);
			setState(965);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CLASS || _la==LPAREN || ((((_la - 93)) & ~0x3f) == 0 && ((1L << (_la - 93)) & 16777223L) != 0)) {
				{
				setState(963);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LPAREN:
				case NG_IF:
				case NG_FOR:
					{
					setState(961);
					htmlTemplateType();
					}
					break;
				case CLASS:
				case PROPERTY_BINDING:
				case IDENTIFIER:
					{
					setState(962);
					htmlTagData();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(967);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(968);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClosingHtmlTagContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(AngularParser.LT, 0); }
		public TerminalNode SLASH() { return getToken(AngularParser.SLASH, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public ClosingHtmlTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_closingHtmlTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterClosingHtmlTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitClosingHtmlTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitClosingHtmlTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClosingHtmlTagContext closingHtmlTag() throws RecognitionException {
		ClosingHtmlTagContext _localctx = new ClosingHtmlTagContext(_ctx, getState());
		enterRule(_localctx, 152, RULE_closingHtmlTag);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(970);
			match(LT);
			setState(971);
			match(SLASH);
			setState(972);
			match(IDENTIFIER);
			setState(973);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingTagContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(AngularParser.LT, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode GT() { return getToken(AngularParser.GT, 0); }
		public List<HtmlTemplateTypeContext> htmlTemplateType() {
			return getRuleContexts(HtmlTemplateTypeContext.class);
		}
		public HtmlTemplateTypeContext htmlTemplateType(int i) {
			return getRuleContext(HtmlTemplateTypeContext.class,i);
		}
		public List<HtmlTagDataContext> htmlTagData() {
			return getRuleContexts(HtmlTagDataContext.class);
		}
		public HtmlTagDataContext htmlTagData(int i) {
			return getRuleContext(HtmlTagDataContext.class,i);
		}
		public TerminalNode SLASH() { return getToken(AngularParser.SLASH, 0); }
		public SelfClosingTagContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingTag; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterSelfClosingTag(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitSelfClosingTag(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitSelfClosingTag(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingTagContext selfClosingTag() throws RecognitionException {
		SelfClosingTagContext _localctx = new SelfClosingTagContext(_ctx, getState());
		enterRule(_localctx, 154, RULE_selfClosingTag);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(975);
			match(LT);
			setState(976);
			match(IDENTIFIER);
			setState(981);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CLASS || _la==LPAREN || ((((_la - 93)) & ~0x3f) == 0 && ((1L << (_la - 93)) & 16777223L) != 0)) {
				{
				setState(979);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LPAREN:
				case NG_IF:
				case NG_FOR:
					{
					setState(977);
					htmlTemplateType();
					}
					break;
				case CLASS:
				case PROPERTY_BINDING:
				case IDENTIFIER:
					{
					setState(978);
					htmlTagData();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(983);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(985);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SLASH) {
				{
				setState(984);
				match(SLASH);
				}
			}

			setState(987);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlTemplateTypeContext extends ParserRuleContext {
		public TerminalNode NG_IF() { return getToken(AngularParser.NG_IF, 0); }
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode NG_FOR() { return getToken(AngularParser.NG_FOR, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public HtmlTemplateTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlTemplateType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlTemplateType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlTemplateType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlTemplateType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlTemplateTypeContext htmlTemplateType() throws RecognitionException {
		HtmlTemplateTypeContext _localctx = new HtmlTemplateTypeContext(_ctx, getState());
		enterRule(_localctx, 156, RULE_htmlTemplateType);
		try {
			setState(1001);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NG_IF:
				enterOuterAlt(_localctx, 1);
				{
				setState(989);
				match(NG_IF);
				setState(990);
				match(ASSIGN);
				setState(991);
				expression();
				}
				break;
			case NG_FOR:
				enterOuterAlt(_localctx, 2);
				{
				setState(992);
				match(NG_FOR);
				setState(993);
				match(ASSIGN);
				setState(994);
				expression();
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 3);
				{
				setState(995);
				match(LPAREN);
				setState(996);
				expression();
				setState(997);
				match(RPAREN);
				setState(998);
				match(ASSIGN);
				setState(999);
				expression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlDataBindingContext extends ParserRuleContext {
		public TerminalNode DATA_BINDING_START() { return getToken(AngularParser.DATA_BINDING_START, 0); }
		public TerminalNode DATA_BINDING_END() { return getToken(AngularParser.DATA_BINDING_END, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public HtmlDataBindingContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlDataBinding; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlDataBinding(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlDataBinding(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlDataBinding(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlDataBindingContext htmlDataBinding() throws RecognitionException {
		HtmlDataBindingContext _localctx = new HtmlDataBindingContext(_ctx, getState());
		enterRule(_localctx, 158, RULE_htmlDataBinding);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1003);
			match(DATA_BINDING_START);
			setState(1007);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4611686018427437056L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 11258999069474821L) != 0)) {
				{
				{
				setState(1004);
				expression();
				}
				}
				setState(1009);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1010);
			match(DATA_BINDING_END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlTagDataContext extends ParserRuleContext {
		public TerminalNode ASSIGN() { return getToken(AngularParser.ASSIGN, 0); }
		public TerminalNode STRING() { return getToken(AngularParser.STRING, 0); }
		public TerminalNode PROPERTY_BINDING() { return getToken(AngularParser.PROPERTY_BINDING, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode CLASS() { return getToken(AngularParser.CLASS, 0); }
		public HtmlTagDataContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlTagData; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlTagData(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlTagData(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlTagData(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlTagDataContext htmlTagData() throws RecognitionException {
		HtmlTagDataContext _localctx = new HtmlTagDataContext(_ctx, getState());
		enterRule(_localctx, 160, RULE_htmlTagData);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1012);
			_la = _input.LA(1);
			if ( !(_la==CLASS || _la==PROPERTY_BINDING || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(1013);
			match(ASSIGN);
			setState(1014);
			match(STRING);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HtmlExpressionsContext extends ParserRuleContext {
		public TerminalNode ARABIC() { return getToken(AngularParser.ARABIC, 0); }
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode NUMBER() { return getToken(AngularParser.NUMBER, 0); }
		public TerminalNode LPAREN() { return getToken(AngularParser.LPAREN, 0); }
		public List<HtmlExpressionsContext> htmlExpressions() {
			return getRuleContexts(HtmlExpressionsContext.class);
		}
		public HtmlExpressionsContext htmlExpressions(int i) {
			return getRuleContext(HtmlExpressionsContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(AngularParser.RPAREN, 0); }
		public HtmlDataBindingContext htmlDataBinding() {
			return getRuleContext(HtmlDataBindingContext.class,0);
		}
		public TerminalNode PLUS() { return getToken(AngularParser.PLUS, 0); }
		public HtmlExpressionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_htmlExpressions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterHtmlExpressions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitHtmlExpressions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitHtmlExpressions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HtmlExpressionsContext htmlExpressions() throws RecognitionException {
		return htmlExpressions(0);
	}

	private HtmlExpressionsContext htmlExpressions(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		HtmlExpressionsContext _localctx = new HtmlExpressionsContext(_ctx, _parentState);
		HtmlExpressionsContext _prevctx = _localctx;
		int _startState = 162;
		enterRecursionRule(_localctx, 162, RULE_htmlExpressions, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1039);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ARABIC:
				{
				setState(1017);
				match(ARABIC);
				setState(1019);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,109,_ctx) ) {
				case 1:
					{
					setState(1018);
					match(COLON);
					}
					break;
				}
				}
				break;
			case IDENTIFIER:
				{
				setState(1021);
				match(IDENTIFIER);
				setState(1023);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,110,_ctx) ) {
				case 1:
					{
					setState(1022);
					match(COLON);
					}
					break;
				}
				}
				break;
			case NUMBER:
				{
				setState(1025);
				match(NUMBER);
				setState(1027);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,111,_ctx) ) {
				case 1:
					{
					setState(1026);
					match(COLON);
					}
					break;
				}
				}
				break;
			case LPAREN:
				{
				setState(1029);
				match(LPAREN);
				setState(1030);
				htmlExpressions(0);
				setState(1031);
				match(RPAREN);
				setState(1033);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,112,_ctx) ) {
				case 1:
					{
					setState(1032);
					match(COLON);
					}
					break;
				}
				}
				break;
			case DATA_BINDING_START:
				{
				setState(1035);
				htmlDataBinding();
				setState(1037);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,113,_ctx) ) {
				case 1:
					{
					setState(1036);
					match(COLON);
					}
					break;
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(1049);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,116,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new HtmlExpressionsContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_htmlExpressions);
					setState(1041);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(1042);
					match(PLUS);
					setState(1043);
					htmlExpressions(0);
					setState(1045);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,115,_ctx) ) {
					case 1:
						{
						setState(1044);
						match(COLON);
						}
						break;
					}
					}
					} 
				}
				setState(1051);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,116,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssKeyContext extends ParserRuleContext {
		public List<TerminalNode> IDENTIFIER() { return getTokens(AngularParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(AngularParser.IDENTIFIER, i);
		}
		public List<TerminalNode> MINUS() { return getTokens(AngularParser.MINUS); }
		public TerminalNode MINUS(int i) {
			return getToken(AngularParser.MINUS, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(AngularParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(AngularParser.NUMBER, i);
		}
		public List<TerminalNode> TYPE() { return getTokens(AngularParser.TYPE); }
		public TerminalNode TYPE(int i) {
			return getToken(AngularParser.TYPE, i);
		}
		public CssKeyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssKey; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCssKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCssKey(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCssKey(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssKeyContext cssKey() throws RecognitionException {
		CssKeyContext _localctx = new CssKeyContext(_ctx, getState());
		enterRule(_localctx, 164, RULE_cssKey);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1052);
			match(IDENTIFIER);
			setState(1056);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==TYPE || ((((_la - 74)) & ~0x3f) == 0 && ((1L << (_la - 74)) & 13194139533313L) != 0)) {
				{
				{
				setState(1053);
				_la = _input.LA(1);
				if ( !(_la==TYPE || ((((_la - 74)) & ~0x3f) == 0 && ((1L << (_la - 74)) & 13194139533313L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(1058);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssValueContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(AngularParser.NUMBER, 0); }
		public TerminalNode IDENTIFIER() { return getToken(AngularParser.IDENTIFIER, 0); }
		public TerminalNode MOD() { return getToken(AngularParser.MOD, 0); }
		public TerminalNode HASHTAG() { return getToken(AngularParser.HASHTAG, 0); }
		public CssValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCssValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCssValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCssValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssValueContext cssValue() throws RecognitionException {
		CssValueContext _localctx = new CssValueContext(_ctx, getState());
		enterRule(_localctx, 166, RULE_cssValue);
		int _la;
		try {
			setState(1066);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(1059);
				match(NUMBER);
				setState(1061);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,118,_ctx) ) {
				case 1:
					{
					setState(1060);
					_la = _input.LA(1);
					if ( !(_la==MOD || _la==IDENTIFIER) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					break;
				}
				}
				break;
			case IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(1063);
				match(IDENTIFIER);
				}
				break;
			case HASHTAG:
				enterOuterAlt(_localctx, 3);
				{
				setState(1064);
				match(HASHTAG);
				setState(1065);
				_la = _input.LA(1);
				if ( !(_la==NUMBER || _la==IDENTIFIER) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssSelectorContext extends ParserRuleContext {
		public List<CssKeyContext> cssKey() {
			return getRuleContexts(CssKeyContext.class);
		}
		public CssKeyContext cssKey(int i) {
			return getRuleContext(CssKeyContext.class,i);
		}
		public List<TerminalNode> COLON() { return getTokens(AngularParser.COLON); }
		public TerminalNode COLON(int i) {
			return getToken(AngularParser.COLON, i);
		}
		public TerminalNode DOT() { return getToken(AngularParser.DOT, 0); }
		public TerminalNode HASHTAG() { return getToken(AngularParser.HASHTAG, 0); }
		public CssSelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssSelector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCssSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCssSelector(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCssSelector(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssSelectorContext cssSelector() throws RecognitionException {
		CssSelectorContext _localctx = new CssSelectorContext(_ctx, getState());
		enterRule(_localctx, 168, RULE_cssSelector);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1069);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DOT || _la==HASHTAG) {
				{
				setState(1068);
				_la = _input.LA(1);
				if ( !(_la==DOT || _la==HASHTAG) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(1071);
			cssKey();
			setState(1076);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COLON) {
				{
				{
				setState(1072);
				match(COLON);
				setState(1073);
				cssKey();
				}
				}
				setState(1078);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssKeyValueContext extends ParserRuleContext {
		public CssKeyContext cssKey() {
			return getRuleContext(CssKeyContext.class,0);
		}
		public TerminalNode COLON() { return getToken(AngularParser.COLON, 0); }
		public List<CssValueContext> cssValue() {
			return getRuleContexts(CssValueContext.class);
		}
		public CssValueContext cssValue(int i) {
			return getRuleContext(CssValueContext.class,i);
		}
		public CssKeyValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cssKeyValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCssKeyValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCssKeyValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCssKeyValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssKeyValueContext cssKeyValue() throws RecognitionException {
		CssKeyValueContext _localctx = new CssKeyValueContext(_ctx, getState());
		enterRule(_localctx, 170, RULE_cssKeyValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1079);
			cssKey();
			setState(1080);
			match(COLON);
			setState(1084);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 87)) & ~0x3f) == 0 && ((1L << (_la - 87)) & 1610612737L) != 0)) {
				{
				{
				setState(1081);
				cssValue();
				}
				}
				setState(1086);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CssContext extends ParserRuleContext {
		public List<CssSelectorContext> cssSelector() {
			return getRuleContexts(CssSelectorContext.class);
		}
		public CssSelectorContext cssSelector(int i) {
			return getRuleContext(CssSelectorContext.class,i);
		}
		public TerminalNode LBRACE() { return getToken(AngularParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(AngularParser.RBRACE, 0); }
		public List<CssKeyValueContext> cssKeyValue() {
			return getRuleContexts(CssKeyValueContext.class);
		}
		public CssKeyValueContext cssKeyValue(int i) {
			return getRuleContext(CssKeyValueContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(AngularParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(AngularParser.COMMA, i);
		}
		public List<TerminalNode> SEMI() { return getTokens(AngularParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(AngularParser.SEMI, i);
		}
		public CssContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_css; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).enterCss(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof AngularParserListener ) ((AngularParserListener)listener).exitCss(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof AngularParserVisitor ) return ((AngularParserVisitor<? extends T>)visitor).visitCss(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CssContext css() throws RecognitionException {
		CssContext _localctx = new CssContext(_ctx, getState());
		enterRule(_localctx, 172, RULE_css);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1087);
			cssSelector();
			setState(1092);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1088);
				match(COMMA);
				setState(1089);
				cssSelector();
				}
				}
				setState(1094);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1095);
			match(LBRACE);
			{
			setState(1096);
			cssKeyValue();
			setState(1101);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,124,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1097);
					match(SEMI);
					setState(1098);
					cssKeyValue();
					}
					} 
				}
				setState(1103);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,124,_ctx);
			}
			setState(1105);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SEMI) {
				{
				setState(1104);
				match(SEMI);
				}
			}

			}
			setState(1107);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 59:
			return additionExpression_sempred((AdditionExpressionContext)_localctx, predIndex);
		case 81:
			return htmlExpressions_sempred((HtmlExpressionsContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean additionExpression_sempred(AdditionExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean htmlExpressions_sempred(HtmlExpressionsContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001y\u0456\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007;\u0002"+
		"<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007@\u0002"+
		"A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007E\u0002"+
		"F\u0007F\u0002G\u0007G\u0002H\u0007H\u0002I\u0007I\u0002J\u0007J\u0002"+
		"K\u0007K\u0002L\u0007L\u0002M\u0007M\u0002N\u0007N\u0002O\u0007O\u0002"+
		"P\u0007P\u0002Q\u0007Q\u0002R\u0007R\u0002S\u0007S\u0002T\u0007T\u0002"+
		"U\u0007U\u0002V\u0007V\u0001\u0000\u0005\u0000\u00b0\b\u0000\n\u0000\f"+
		"\u0000\u00b3\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0003\u0001\u00cd\b\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u00d6"+
		"\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003\u00db\b\u0003"+
		"\u0001\u0003\u0001\u0003\u0003\u0003\u00df\b\u0003\u0001\u0003\u0001\u0003"+
		"\u0003\u0003\u00e3\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0003\u0004\u00ea\b\u0004\u0001\u0005\u0001\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007"+
		"\u00fa\b\u0007\n\u0007\f\u0007\u00fd\t\u0007\u0001\u0007\u0003\u0007\u0100"+
		"\b\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0005"+
		"\b\u0108\b\b\n\b\f\b\u010b\t\b\u0001\t\u0001\t\u0001\t\u0005\t\u0110\b"+
		"\t\n\t\f\t\u0113\t\t\u0001\n\u0001\n\u0005\n\u0117\b\n\n\n\f\n\u011a\t"+
		"\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003"+
		"\u000b\u0122\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u012e\b\f\u0003\f\u0130"+
		"\b\f\u0001\f\u0001\f\u0003\f\u0134\b\f\u0001\f\u0003\f\u0137\b\f\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u013e\b\r\u0003\r\u0140\b\r"+
		"\u0001\r\u0001\r\u0003\r\u0144\b\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0005\u000e\u014e\b\u000e"+
		"\n\u000e\f\u000e\u0151\t\u000e\u0001\u000e\u0003\u000e\u0154\b\u000e\u0003"+
		"\u000e\u0156\b\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0003\u000f\u015d\b\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0003\u0010\u0163\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u016b\b\u0011\u0001\u0011\u0001"+
		"\u0011\u0003\u0011\u016f\b\u0011\u0001\u0012\u0003\u0012\u0172\b\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0003\u0013\u0178\b\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014\u0003\u0014"+
		"\u017f\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u0184\b"+
		"\u0014\u0001\u0014\u0005\u0014\u0187\b\u0014\n\u0014\f\u0014\u018a\t\u0014"+
		"\u0003\u0014\u018c\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0003\u0014"+
		"\u0191\b\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0005\u0015\u01a1\b\u0015\n\u0015"+
		"\f\u0015\u01a4\t\u0015\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016"+
		"\u0005\u0016\u01aa\b\u0016\n\u0016\f\u0016\u01ad\t\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0005\u0017\u01c3\b\u0017\n\u0017\f\u0017\u01c6\t\u0017\u0001\u0017"+
		"\u0001\u0017\u0003\u0017\u01ca\b\u0017\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0005\u0018\u01d0\b\u0018\n\u0018\f\u0018\u01d3\t\u0018\u0003"+
		"\u0018\u01d5\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u01da"+
		"\b\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0003\u0018\u01e0"+
		"\b\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0003\u001a\u01e8\b\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001"+
		"\u001b\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0004\u001e\u01fa\b\u001e\u000b\u001e\f\u001e\u01fb\u0003\u001e"+
		"\u01fe\b\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0003\u001f\u0205\b\u001f\u0001 \u0001 \u0001 \u0001 \u0005 \u020b\b"+
		" \n \f \u020e\t \u0001 \u0001 \u0001!\u0001!\u0001!\u0001!\u0001!\u0001"+
		"\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001#\u0001#\u0001#\u0001"+
		"#\u0003#\u0221\b#\u0001#\u0001#\u0005#\u0225\b#\n#\f#\u0228\t#\u0001#"+
		"\u0001#\u0001$\u0001$\u0001$\u0003$\u022f\b$\u0001%\u0001%\u0001%\u0003"+
		"%\u0234\b%\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0003"+
		"\'\u0247\b\'\u0001(\u0001(\u0001(\u0001(\u0005(\u024d\b(\n(\f(\u0250\t"+
		"(\u0003(\u0252\b(\u0001(\u0001(\u0001)\u0001)\u0001*\u0001*\u0001*\u0003"+
		"*\u025b\b*\u0001+\u0001+\u0001+\u0001+\u0005+\u0261\b+\n+\f+\u0264\t+"+
		"\u0001+\u0003+\u0267\b+\u0003+\u0269\b+\u0001+\u0001+\u0001,\u0001,\u0001"+
		"-\u0001-\u0001-\u0001-\u0003-\u0273\b-\u0001-\u0001-\u0001-\u0001-\u0001"+
		"-\u0003-\u027a\b-\u0001-\u0003-\u027d\b-\u0001.\u0001.\u0003.\u0281\b"+
		".\u0001.\u0001.\u0001.\u0001.\u0001/\u0001/\u0003/\u0289\b/\u0001/\u0001"+
		"/\u0001/\u0001/\u0001/\u0001/\u0001/\u0005/\u0292\b/\n/\f/\u0295\t/\u0003"+
		"/\u0297\b/\u0001/\u0001/\u00010\u00010\u00010\u00010\u00010\u00010\u0001"+
		"0\u00010\u00030\u02a3\b0\u00011\u00011\u00011\u00011\u00011\u00011\u0001"+
		"1\u00011\u00011\u00011\u00011\u00031\u02b0\b1\u00012\u00012\u00032\u02b4"+
		"\b2\u00012\u00012\u00012\u00012\u00013\u00013\u00013\u00013\u00053\u02be"+
		"\b3\n3\f3\u02c1\t3\u00033\u02c3\b3\u00013\u00013\u00014\u00014\u00014"+
		"\u00014\u00014\u00014\u00034\u02cd\b4\u00015\u00015\u00015\u00015\u0001"+
		"5\u00015\u00055\u02d5\b5\n5\f5\u02d8\t5\u00015\u00015\u00016\u00016\u0001"+
		"6\u00016\u00017\u00017\u00017\u00017\u00017\u00057\u02e5\b7\n7\f7\u02e8"+
		"\t7\u00037\u02ea\b7\u00017\u00017\u00017\u00018\u00018\u00018\u00018\u0005"+
		"8\u02f3\b8\n8\f8\u02f6\t8\u00038\u02f8\b8\u00018\u00038\u02fb\b8\u0001"+
		"8\u00018\u00019\u00019\u00019\u00019\u0001:\u0001:\u0001:\u0001:\u0001"+
		":\u0001:\u0001:\u0001:\u0001:\u0001:\u0003:\u030d\b:\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0003;\u0316\b;\u0001;\u0001;\u0001;\u0005"+
		";\u031b\b;\n;\f;\u031e\t;\u0001<\u0001<\u0005<\u0322\b<\n<\f<\u0325\t"+
		"<\u0001<\u0001<\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0003=\u032f"+
		"\b=\u0001>\u0001>\u0001>\u0001>\u0001>\u0001?\u0001?\u0001@\u0001@\u0001"+
		"@\u0001@\u0001@\u0001@\u0001@\u0001@\u0005@\u0340\b@\n@\f@\u0343\t@\u0003"+
		"@\u0345\b@\u0001@\u0001@\u0001@\u0003@\u034a\b@\u0001@\u0001@\u0001@\u0003"+
		"@\u034f\b@\u0001@\u0003@\u0352\b@\u0001@\u0001@\u0001@\u0001A\u0001A\u0001"+
		"A\u0001A\u0001A\u0001A\u0001A\u0005A\u035e\bA\nA\fA\u0361\tA\u0003A\u0363"+
		"\bA\u0001A\u0003A\u0366\bA\u0001B\u0001B\u0001B\u0001B\u0001C\u0001C\u0001"+
		"C\u0001C\u0001C\u0001C\u0001D\u0001D\u0001D\u0001D\u0001E\u0001E\u0005"+
		"E\u0378\bE\nE\fE\u037b\tE\u0001E\u0001E\u0001F\u0001F\u0001F\u0001F\u0001"+
		"F\u0001F\u0005F\u0385\bF\nF\fF\u0388\tF\u0003F\u038a\bF\u0001F\u0001F"+
		"\u0001G\u0001G\u0001G\u0001G\u0001G\u0001G\u0005G\u0394\bG\nG\fG\u0397"+
		"\tG\u0003G\u0399\bG\u0001G\u0001G\u0001H\u0001H\u0001H\u0001H\u0001H\u0001"+
		"H\u0005H\u03a3\bH\nH\fH\u03a6\tH\u0003H\u03a8\bH\u0001H\u0001H\u0001H"+
		"\u0001I\u0005I\u03ae\bI\nI\fI\u03b1\tI\u0001J\u0001J\u0001J\u0005J\u03b6"+
		"\bJ\nJ\fJ\u03b9\tJ\u0001J\u0001J\u0001J\u0003J\u03be\bJ\u0001K\u0001K"+
		"\u0001K\u0001K\u0005K\u03c4\bK\nK\fK\u03c7\tK\u0001K\u0001K\u0001L\u0001"+
		"L\u0001L\u0001L\u0001L\u0001M\u0001M\u0001M\u0001M\u0005M\u03d4\bM\nM"+
		"\fM\u03d7\tM\u0001M\u0003M\u03da\bM\u0001M\u0001M\u0001N\u0001N\u0001"+
		"N\u0001N\u0001N\u0001N\u0001N\u0001N\u0001N\u0001N\u0001N\u0001N\u0003"+
		"N\u03ea\bN\u0001O\u0001O\u0005O\u03ee\bO\nO\fO\u03f1\tO\u0001O\u0001O"+
		"\u0001P\u0001P\u0001P\u0001P\u0001Q\u0001Q\u0001Q\u0003Q\u03fc\bQ\u0001"+
		"Q\u0001Q\u0003Q\u0400\bQ\u0001Q\u0001Q\u0003Q\u0404\bQ\u0001Q\u0001Q\u0001"+
		"Q\u0001Q\u0003Q\u040a\bQ\u0001Q\u0001Q\u0003Q\u040e\bQ\u0003Q\u0410\b"+
		"Q\u0001Q\u0001Q\u0001Q\u0001Q\u0003Q\u0416\bQ\u0005Q\u0418\bQ\nQ\fQ\u041b"+
		"\tQ\u0001R\u0001R\u0005R\u041f\bR\nR\fR\u0422\tR\u0001S\u0001S\u0003S"+
		"\u0426\bS\u0001S\u0001S\u0001S\u0003S\u042b\bS\u0001T\u0003T\u042e\bT"+
		"\u0001T\u0001T\u0001T\u0005T\u0433\bT\nT\fT\u0436\tT\u0001U\u0001U\u0001"+
		"U\u0005U\u043b\bU\nU\fU\u043e\tU\u0001V\u0001V\u0001V\u0005V\u0443\bV"+
		"\nV\fV\u0446\tV\u0001V\u0001V\u0001V\u0001V\u0005V\u044c\bV\nV\fV\u044f"+
		"\tV\u0001V\u0003V\u0452\bV\u0001V\u0001V\u0001V\u0000\u0002v\u00a2W\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c"+
		"\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084"+
		"\u0086\u0088\u008a\u008c\u008e\u0090\u0092\u0094\u0096\u0098\u009a\u009c"+
		"\u009e\u00a0\u00a2\u00a4\u00a6\u00a8\u00aa\u00ac\u0000\u0011\u0002\u0000"+
		"\u001c\u001c\u001e\u001e\u0001\u0000su\u0001\u0000\u001c\u001e\u0002\u0000"+
		"BCEH\u0001\u0000IM\u0002\u0000>ANS\u0002\u0000kmuu\u0002\u0000nnsu\u0001"+
		"\u0000\u000e\u000f\u0002\u0000\u000e\u000euu\u0001\u0000pr\u0003\u0000"+
		"nnssuu\u0003\u0000\u0001\u0001]]uu\u0003\u0000\u000b\u000bJJtu\u0002\u0000"+
		"MMuu\u0001\u0000tu\u0002\u0000QQWW\u04b4\u0000\u00b1\u0001\u0000\u0000"+
		"\u0000\u0002\u00cc\u0001\u0000\u0000\u0000\u0004\u00ce\u0001\u0000\u0000"+
		"\u0000\u0006\u00d7\u0001\u0000\u0000\u0000\b\u00e9\u0001\u0000\u0000\u0000"+
		"\n\u00eb\u0001\u0000\u0000\u0000\f\u00ed\u0001\u0000\u0000\u0000\u000e"+
		"\u00f3\u0001\u0000\u0000\u0000\u0010\u0103\u0001\u0000\u0000\u0000\u0012"+
		"\u010c\u0001\u0000\u0000\u0000\u0014\u0114\u0001\u0000\u0000\u0000\u0016"+
		"\u011d\u0001\u0000\u0000\u0000\u0018\u0127\u0001\u0000\u0000\u0000\u001a"+
		"\u0138\u0001\u0000\u0000\u0000\u001c\u0147\u0001\u0000\u0000\u0000\u001e"+
		"\u0159\u0001\u0000\u0000\u0000 \u015e\u0001\u0000\u0000\u0000\"\u0167"+
		"\u0001\u0000\u0000\u0000$\u0171\u0001\u0000\u0000\u0000&\u0177\u0001\u0000"+
		"\u0000\u0000(\u017c\u0001\u0000\u0000\u0000*\u01a2\u0001\u0000\u0000\u0000"+
		",\u01a5\u0001\u0000\u0000\u0000.\u01c9\u0001\u0000\u0000\u00000\u01cb"+
		"\u0001\u0000\u0000\u00002\u01e1\u0001\u0000\u0000\u00004\u01e4\u0001\u0000"+
		"\u0000\u00006\u01eb\u0001\u0000\u0000\u00008\u01ed\u0001\u0000\u0000\u0000"+
		":\u01ef\u0001\u0000\u0000\u0000<\u01fd\u0001\u0000\u0000\u0000>\u0204"+
		"\u0001\u0000\u0000\u0000@\u0206\u0001\u0000\u0000\u0000B\u0211\u0001\u0000"+
		"\u0000\u0000D\u0216\u0001\u0000\u0000\u0000F\u021c\u0001\u0000\u0000\u0000"+
		"H\u022e\u0001\u0000\u0000\u0000J\u0230\u0001\u0000\u0000\u0000L\u0235"+
		"\u0001\u0000\u0000\u0000N\u0246\u0001\u0000\u0000\u0000P\u0248\u0001\u0000"+
		"\u0000\u0000R\u0255\u0001\u0000\u0000\u0000T\u025a\u0001\u0000\u0000\u0000"+
		"V\u025c\u0001\u0000\u0000\u0000X\u026c\u0001\u0000\u0000\u0000Z\u027c"+
		"\u0001\u0000\u0000\u0000\\\u0280\u0001\u0000\u0000\u0000^\u0288\u0001"+
		"\u0000\u0000\u0000`\u02a2\u0001\u0000\u0000\u0000b\u02af\u0001\u0000\u0000"+
		"\u0000d\u02b3\u0001\u0000\u0000\u0000f\u02b9\u0001\u0000\u0000\u0000h"+
		"\u02cc\u0001\u0000\u0000\u0000j\u02ce\u0001\u0000\u0000\u0000l\u02db\u0001"+
		"\u0000\u0000\u0000n\u02df\u0001\u0000\u0000\u0000p\u02ee\u0001\u0000\u0000"+
		"\u0000r\u02fe\u0001\u0000\u0000\u0000t\u030c\u0001\u0000\u0000\u0000v"+
		"\u0315\u0001\u0000\u0000\u0000x\u031f\u0001\u0000\u0000\u0000z\u032e\u0001"+
		"\u0000\u0000\u0000|\u0330\u0001\u0000\u0000\u0000~\u0335\u0001\u0000\u0000"+
		"\u0000\u0080\u0337\u0001\u0000\u0000\u0000\u0082\u0356\u0001\u0000\u0000"+
		"\u0000\u0084\u0367\u0001\u0000\u0000\u0000\u0086\u036b\u0001\u0000\u0000"+
		"\u0000\u0088\u0371\u0001\u0000\u0000\u0000\u008a\u0375\u0001\u0000\u0000"+
		"\u0000\u008c\u037e\u0001\u0000\u0000\u0000\u008e\u038d\u0001\u0000\u0000"+
		"\u0000\u0090\u039c\u0001\u0000\u0000\u0000\u0092\u03af\u0001\u0000\u0000"+
		"\u0000\u0094\u03bd\u0001\u0000\u0000\u0000\u0096\u03bf\u0001\u0000\u0000"+
		"\u0000\u0098\u03ca\u0001\u0000\u0000\u0000\u009a\u03cf\u0001\u0000\u0000"+
		"\u0000\u009c\u03e9\u0001\u0000\u0000\u0000\u009e\u03eb\u0001\u0000\u0000"+
		"\u0000\u00a0\u03f4\u0001\u0000\u0000\u0000\u00a2\u040f\u0001\u0000\u0000"+
		"\u0000\u00a4\u041c\u0001\u0000\u0000\u0000\u00a6\u042a\u0001\u0000\u0000"+
		"\u0000\u00a8\u042d\u0001\u0000\u0000\u0000\u00aa\u0437\u0001\u0000\u0000"+
		"\u0000\u00ac\u043f\u0001\u0000\u0000\u0000\u00ae\u00b0\u0003\u0002\u0001"+
		"\u0000\u00af\u00ae\u0001\u0000\u0000\u0000\u00b0\u00b3\u0001\u0000\u0000"+
		"\u0000\u00b1\u00af\u0001\u0000\u0000\u0000\u00b1\u00b2\u0001\u0000\u0000"+
		"\u0000\u00b2\u00b4\u0001\u0000\u0000\u0000\u00b3\u00b1\u0001\u0000\u0000"+
		"\u0000\u00b4\u00b5\u0005\u0000\u0000\u0001\u00b5\u0001\u0001\u0000\u0000"+
		"\u0000\u00b6\u00cd\u0003\u0016\u000b\u0000\u00b7\u00cd\u0003\u0018\f\u0000"+
		"\u00b8\u00cd\u0003\u001c\u000e\u0000\u00b9\u00cd\u0003$\u0012\u0000\u00ba"+
		"\u00cd\u0003d2\u0000\u00bb\u00cd\u0003 \u0010\u0000\u00bc\u00cd\u0003"+
		"4\u001a\u0000\u00bd\u00be\u0003^/\u0000\u00be\u00bf\u0005N\u0000\u0000"+
		"\u00bf\u00cd\u0001\u0000\u0000\u0000\u00c0\u00cd\u0003@ \u0000\u00c1\u00cd"+
		"\u0003F#\u0000\u00c2\u00cd\u0003D\"\u0000\u00c3\u00cd\u0003n7\u0000\u00c4"+
		"\u00cd\u0003J%\u0000\u00c5\u00cd\u0003L&\u0000\u00c6\u00cd\u0003\u0080"+
		"@\u0000\u00c7\u00cd\u0003\u0090H\u0000\u00c8\u00cd\u0003\u0004\u0002\u0000"+
		"\u00c9\u00cd\u0003\u0006\u0003\u0000\u00ca\u00cd\u0003\f\u0006\u0000\u00cb"+
		"\u00cd\u0003\u000e\u0007\u0000\u00cc\u00b6\u0001\u0000\u0000\u0000\u00cc"+
		"\u00b7\u0001\u0000\u0000\u0000\u00cc\u00b8\u0001\u0000\u0000\u0000\u00cc"+
		"\u00b9\u0001\u0000\u0000\u0000\u00cc\u00ba\u0001\u0000\u0000\u0000\u00cc"+
		"\u00bb\u0001\u0000\u0000\u0000\u00cc\u00bc\u0001\u0000\u0000\u0000\u00cc"+
		"\u00bd\u0001\u0000\u0000\u0000\u00cc\u00c0\u0001\u0000\u0000\u0000\u00cc"+
		"\u00c1\u0001\u0000\u0000\u0000\u00cc\u00c2\u0001\u0000\u0000\u0000\u00cc"+
		"\u00c3\u0001\u0000\u0000\u0000\u00cc\u00c4\u0001\u0000\u0000\u0000\u00cc"+
		"\u00c5\u0001\u0000\u0000\u0000\u00cc\u00c6\u0001\u0000\u0000\u0000\u00cc"+
		"\u00c7\u0001\u0000\u0000\u0000\u00cc\u00c8\u0001\u0000\u0000\u0000\u00cc"+
		"\u00c9\u0001\u0000\u0000\u0000\u00cc\u00ca\u0001\u0000\u0000\u0000\u00cc"+
		"\u00cb\u0001\u0000\u0000\u0000\u00cd\u0003\u0001\u0000\u0000\u0000\u00ce"+
		"\u00cf\u0005\u0003\u0000\u0000\u00cf\u00d0\u0005>\u0000\u0000\u00d0\u00d1"+
		"\u0003t:\u0000\u00d1\u00d2\u0005?\u0000\u0000\u00d2\u00d5\u0003\u0014"+
		"\n\u0000\u00d3\u00d4\u0005\u0004\u0000\u0000\u00d4\u00d6\u0003\u0014\n"+
		"\u0000\u00d5\u00d3\u0001\u0000\u0000\u0000\u00d5\u00d6\u0001\u0000\u0000"+
		"\u0000\u00d6\u0005\u0001\u0000\u0000\u0000\u00d7\u00d8\u0005\u0005\u0000"+
		"\u0000\u00d8\u00da\u0005>\u0000\u0000\u00d9\u00db\u0003\b\u0004\u0000"+
		"\u00da\u00d9\u0001\u0000\u0000\u0000\u00da\u00db\u0001\u0000\u0000\u0000"+
		"\u00db\u00dc\u0001\u0000\u0000\u0000\u00dc\u00de\u0005N\u0000\u0000\u00dd"+
		"\u00df\u0003t:\u0000\u00de\u00dd\u0001\u0000\u0000\u0000\u00de\u00df\u0001"+
		"\u0000\u0000\u0000\u00df\u00e0\u0001\u0000\u0000\u0000\u00e0\u00e2\u0005"+
		"N\u0000\u0000\u00e1\u00e3\u0003\n\u0005\u0000\u00e2\u00e1\u0001\u0000"+
		"\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000\u00e3\u00e4\u0001\u0000"+
		"\u0000\u0000\u00e4\u00e5\u0005?\u0000\u0000\u00e5\u00e6\u0003\u0014\n"+
		"\u0000\u00e6\u0007\u0001\u0000\u0000\u0000\u00e7\u00ea\u0003\u0018\f\u0000"+
		"\u00e8\u00ea\u0003d2\u0000\u00e9\u00e7\u0001\u0000\u0000\u0000\u00e9\u00e8"+
		"\u0001\u0000\u0000\u0000\u00ea\t\u0001\u0000\u0000\u0000\u00eb\u00ec\u0003"+
		"t:\u0000\u00ec\u000b\u0001\u0000\u0000\u0000\u00ed\u00ee\u0005!\u0000"+
		"\u0000\u00ee\u00ef\u0005>\u0000\u0000\u00ef\u00f0\u0003t:\u0000\u00f0"+
		"\u00f1\u0005?\u0000\u0000\u00f1\u00f2\u0003\u0014\n\u0000\u00f2\r\u0001"+
		"\u0000\u0000\u0000\u00f3\u00f4\u0005\"\u0000\u0000\u00f4\u00f5\u0005>"+
		"\u0000\u0000\u00f5\u00f6\u0003t:\u0000\u00f6\u00f7\u0005?\u0000\u0000"+
		"\u00f7\u00fb\u0005<\u0000\u0000\u00f8\u00fa\u0003\u0010\b\u0000\u00f9"+
		"\u00f8\u0001\u0000\u0000\u0000\u00fa\u00fd\u0001\u0000\u0000\u0000\u00fb"+
		"\u00f9\u0001\u0000\u0000\u0000\u00fb\u00fc\u0001\u0000\u0000\u0000\u00fc"+
		"\u00ff\u0001\u0000\u0000\u0000\u00fd\u00fb\u0001\u0000\u0000\u0000\u00fe"+
		"\u0100\u0003\u0012\t\u0000\u00ff\u00fe\u0001\u0000\u0000\u0000\u00ff\u0100"+
		"\u0001\u0000\u0000\u0000\u0100\u0101\u0001\u0000\u0000\u0000\u0101\u0102"+
		"\u0005=\u0000\u0000\u0102\u000f\u0001\u0000\u0000\u0000\u0103\u0104\u0005"+
		"#\u0000\u0000\u0104\u0105\u0003t:\u0000\u0105\u0109\u0005O\u0000\u0000"+
		"\u0106\u0108\u0003\u0002\u0001\u0000\u0107\u0106\u0001\u0000\u0000\u0000"+
		"\u0108\u010b\u0001\u0000\u0000\u0000\u0109\u0107\u0001\u0000\u0000\u0000"+
		"\u0109\u010a\u0001\u0000\u0000\u0000\u010a\u0011\u0001\u0000\u0000\u0000"+
		"\u010b\u0109\u0001\u0000\u0000\u0000\u010c\u010d\u0005$\u0000\u0000\u010d"+
		"\u0111\u0005O\u0000\u0000\u010e\u0110\u0003\u0002\u0001\u0000\u010f\u010e"+
		"\u0001\u0000\u0000\u0000\u0110\u0113\u0001\u0000\u0000\u0000\u0111\u010f"+
		"\u0001\u0000\u0000\u0000\u0111\u0112\u0001\u0000\u0000\u0000\u0112\u0013"+
		"\u0001\u0000\u0000\u0000\u0113\u0111\u0001\u0000\u0000\u0000\u0114\u0118"+
		"\u0005<\u0000\u0000\u0115\u0117\u0003\u0002\u0001\u0000\u0116\u0115\u0001"+
		"\u0000\u0000\u0000\u0117\u011a\u0001\u0000\u0000\u0000\u0118\u0116\u0001"+
		"\u0000\u0000\u0000\u0118\u0119\u0001\u0000\u0000\u0000\u0119\u011b\u0001"+
		"\u0000\u0000\u0000\u011a\u0118\u0001\u0000\u0000\u0000\u011b\u011c\u0005"+
		"=\u0000\u0000\u011c\u0015\u0001\u0000\u0000\u0000\u011d\u011e\u0005\u001d"+
		"\u0000\u0000\u011e\u0121\u0005u\u0000\u0000\u011f\u0120\u0005O\u0000\u0000"+
		"\u0120\u0122\u0003T*\u0000\u0121\u011f\u0001\u0000\u0000\u0000\u0121\u0122"+
		"\u0001\u0000\u0000\u0000\u0122\u0123\u0001\u0000\u0000\u0000\u0123\u0124"+
		"\u0005D\u0000\u0000\u0124\u0125\u0003b1\u0000\u0125\u0126\u0005N\u0000"+
		"\u0000\u0126\u0017\u0001\u0000\u0000\u0000\u0127\u0128\u0007\u0000\u0000"+
		"\u0000\u0128\u012f\u0005u\u0000\u0000\u0129\u012a\u0005O\u0000\u0000\u012a"+
		"\u012d\u0003T*\u0000\u012b\u012c\u0005V\u0000\u0000\u012c\u012e\u0005"+
		"o\u0000\u0000\u012d\u012b\u0001\u0000\u0000\u0000\u012d\u012e\u0001\u0000"+
		"\u0000\u0000\u012e\u0130\u0001\u0000\u0000\u0000\u012f\u0129\u0001\u0000"+
		"\u0000\u0000\u012f\u0130\u0001\u0000\u0000\u0000\u0130\u0133\u0001\u0000"+
		"\u0000\u0000\u0131\u0132\u0005D\u0000\u0000\u0132\u0134\u0003b1\u0000"+
		"\u0133\u0131\u0001\u0000\u0000\u0000\u0133\u0134\u0001\u0000\u0000\u0000"+
		"\u0134\u0136\u0001\u0000\u0000\u0000\u0135\u0137\u0005N\u0000\u0000\u0136"+
		"\u0135\u0001\u0000\u0000\u0000\u0136\u0137\u0001\u0000\u0000\u0000\u0137"+
		"\u0019\u0001\u0000\u0000\u0000\u0138\u013f\u0005u\u0000\u0000\u0139\u013a"+
		"\u0005O\u0000\u0000\u013a\u013d\u0003T*\u0000\u013b\u013c\u0005V\u0000"+
		"\u0000\u013c\u013e\u0005o\u0000\u0000\u013d\u013b\u0001\u0000\u0000\u0000"+
		"\u013d\u013e\u0001\u0000\u0000\u0000\u013e\u0140\u0001\u0000\u0000\u0000"+
		"\u013f\u0139\u0001\u0000\u0000\u0000\u013f\u0140\u0001\u0000\u0000\u0000"+
		"\u0140\u0143\u0001\u0000\u0000\u0000\u0141\u0142\u0005D\u0000\u0000\u0142"+
		"\u0144\u0003b1\u0000\u0143\u0141\u0001\u0000\u0000\u0000\u0143\u0144\u0001"+
		"\u0000\u0000\u0000\u0144\u0145\u0001\u0000\u0000\u0000\u0145\u0146\u0005"+
		"N\u0000\u0000\u0146\u001b\u0001\u0000\u0000\u0000\u0147\u0148\u0005\n"+
		"\u0000\u0000\u0148\u0149\u0005u\u0000\u0000\u0149\u0155\u0005<\u0000\u0000"+
		"\u014a\u014f\u0003\u001e\u000f\u0000\u014b\u014c\u0005P\u0000\u0000\u014c"+
		"\u014e\u0003\u001e\u000f\u0000\u014d\u014b\u0001\u0000\u0000\u0000\u014e"+
		"\u0151\u0001\u0000\u0000\u0000\u014f\u014d\u0001\u0000\u0000\u0000\u014f"+
		"\u0150\u0001\u0000\u0000\u0000\u0150\u0153\u0001\u0000\u0000\u0000\u0151"+
		"\u014f\u0001\u0000\u0000\u0000\u0152\u0154\u0005P\u0000\u0000\u0153\u0152"+
		"\u0001\u0000\u0000\u0000\u0153\u0154\u0001\u0000\u0000\u0000\u0154\u0156"+
		"\u0001\u0000\u0000\u0000\u0155\u014a\u0001\u0000\u0000\u0000\u0155\u0156"+
		"\u0001\u0000\u0000\u0000\u0156\u0157\u0001\u0000\u0000\u0000\u0157\u0158"+
		"\u0005=\u0000\u0000\u0158\u001d\u0001\u0000\u0000\u0000\u0159\u015c\u0003"+
		"R)\u0000\u015a\u015b\u0005D\u0000\u0000\u015b\u015d\u0007\u0001\u0000"+
		"\u0000\u015c\u015a\u0001\u0000\u0000\u0000\u015c\u015d\u0001\u0000\u0000"+
		"\u0000\u015d\u001f\u0001\u0000\u0000\u0000\u015e\u015f\u0007\u0002\u0000"+
		"\u0000\u015f\u0162\u0005u\u0000\u0000\u0160\u0161\u0005O\u0000\u0000\u0161"+
		"\u0163\u0003T*\u0000\u0162\u0160\u0001\u0000\u0000\u0000\u0162\u0163\u0001"+
		"\u0000\u0000\u0000\u0163\u0164\u0001\u0000\u0000\u0000\u0164\u0165\u0005"+
		"D\u0000\u0000\u0165\u0166\u00032\u0019\u0000\u0166!\u0001\u0000\u0000"+
		"\u0000\u0167\u016a\u0005u\u0000\u0000\u0168\u0169\u0005O\u0000\u0000\u0169"+
		"\u016b\u0003T*\u0000\u016a\u0168\u0001\u0000\u0000\u0000\u016a\u016b\u0001"+
		"\u0000\u0000\u0000\u016b\u016e\u0001\u0000\u0000\u0000\u016c\u016d\u0005"+
		"D\u0000\u0000\u016d\u016f\u0003b1\u0000\u016e\u016c\u0001\u0000\u0000"+
		"\u0000\u016e\u016f\u0001\u0000\u0000\u0000\u016f#\u0001\u0000\u0000\u0000"+
		"\u0170\u0172\u0005\u0002\u0000\u0000\u0171\u0170\u0001\u0000\u0000\u0000"+
		"\u0171\u0172\u0001\u0000\u0000\u0000\u0172\u0173\u0001\u0000\u0000\u0000"+
		"\u0173\u0174\u0003R)\u0000\u0174\u0175\u0003(\u0014\u0000\u0175%\u0001"+
		"\u0000\u0000\u0000\u0176\u0178\u0003R)\u0000\u0177\u0176\u0001\u0000\u0000"+
		"\u0000\u0177\u0178\u0001\u0000\u0000\u0000\u0178\u0179\u0001\u0000\u0000"+
		"\u0000\u0179\u017a\u0005u\u0000\u0000\u017a\u017b\u0003(\u0014\u0000\u017b"+
		"\'\u0001\u0000\u0000\u0000\u017c\u018b\u0005>\u0000\u0000\u017d\u017f"+
		"\u0003~?\u0000\u017e\u017d\u0001\u0000\u0000\u0000\u017e\u017f\u0001\u0000"+
		"\u0000\u0000\u017f\u0180\u0001\u0000\u0000\u0000\u0180\u0188\u0003\"\u0011"+
		"\u0000\u0181\u0183\u0005P\u0000\u0000\u0182\u0184\u0003~?\u0000\u0183"+
		"\u0182\u0001\u0000\u0000\u0000\u0183\u0184\u0001\u0000\u0000\u0000\u0184"+
		"\u0185\u0001\u0000\u0000\u0000\u0185\u0187\u0003\"\u0011\u0000\u0186\u0181"+
		"\u0001\u0000\u0000\u0000\u0187\u018a\u0001\u0000\u0000\u0000\u0188\u0186"+
		"\u0001\u0000\u0000\u0000\u0188\u0189\u0001\u0000\u0000\u0000\u0189\u018c"+
		"\u0001\u0000\u0000\u0000\u018a\u0188\u0001\u0000\u0000\u0000\u018b\u017e"+
		"\u0001\u0000\u0000\u0000\u018b\u018c\u0001\u0000\u0000\u0000\u018c\u018d"+
		"\u0001\u0000\u0000\u0000\u018d\u0190\u0005?\u0000\u0000\u018e\u018f\u0005"+
		"O\u0000\u0000\u018f\u0191\u0003T*\u0000\u0190\u018e\u0001\u0000\u0000"+
		"\u0000\u0190\u0191\u0001\u0000\u0000\u0000\u0191\u0192\u0001\u0000\u0000"+
		"\u0000\u0192\u0193\u0005<\u0000\u0000\u0193\u0194\u0003*\u0015\u0000\u0194"+
		"\u0195\u0005=\u0000\u0000\u0195)\u0001\u0000\u0000\u0000\u0196\u01a1\u0003"+
		"\u0016\u000b\u0000\u0197\u01a1\u0003\u0018\f\u0000\u0198\u01a1\u0003\u001c"+
		"\u000e\u0000\u0199\u01a1\u0003d2\u0000\u019a\u01a1\u0003 \u0010\u0000"+
		"\u019b\u01a1\u0003l6\u0000\u019c\u019d\u0003^/\u0000\u019d\u019e\u0005"+
		"N\u0000\u0000\u019e\u01a1\u0001\u0000\u0000\u0000\u019f\u01a1\u0003n7"+
		"\u0000\u01a0\u0196\u0001\u0000\u0000\u0000\u01a0\u0197\u0001\u0000\u0000"+
		"\u0000\u01a0\u0198\u0001\u0000\u0000\u0000\u01a0\u0199\u0001\u0000\u0000"+
		"\u0000\u01a0\u019a\u0001\u0000\u0000\u0000\u01a0\u019b\u0001\u0000\u0000"+
		"\u0000\u01a0\u019c\u0001\u0000\u0000\u0000\u01a0\u019f\u0001\u0000\u0000"+
		"\u0000\u01a1\u01a4\u0001\u0000\u0000\u0000\u01a2\u01a0\u0001\u0000\u0000"+
		"\u0000\u01a2\u01a3\u0001\u0000\u0000\u0000\u01a3+\u0001\u0000\u0000\u0000"+
		"\u01a4\u01a2\u0001\u0000\u0000\u0000\u01a5\u01a6\u0005<\u0000\u0000\u01a6"+
		"\u01ab\u0003.\u0017\u0000\u01a7\u01a8\u0005P\u0000\u0000\u01a8\u01aa\u0003"+
		".\u0017\u0000\u01a9\u01a7\u0001\u0000\u0000\u0000\u01aa\u01ad\u0001\u0000"+
		"\u0000\u0000\u01ab\u01a9\u0001\u0000\u0000\u0000\u01ab\u01ac\u0001\u0000"+
		"\u0000\u0000\u01ac\u01ae\u0001\u0000\u0000\u0000\u01ad\u01ab\u0001\u0000"+
		"\u0000\u0000\u01ae\u01af\u0005=\u0000\u0000\u01af-\u0001\u0000\u0000\u0000"+
		"\u01b0\u01b1\u0005&\u0000\u0000\u01b1\u01b2\u0005O\u0000\u0000\u01b2\u01ca"+
		"\u0005s\u0000\u0000\u01b3\u01b4\u0005\'\u0000\u0000\u01b4\u01b5\u0005"+
		"O\u0000\u0000\u01b5\u01ca\u0005u\u0000\u0000\u01b6\u01b7\u0005(\u0000"+
		"\u0000\u01b7\u01b8\u0005O\u0000\u0000\u01b8\u01ca\u0005s\u0000\u0000\u01b9"+
		"\u01ba\u0005)\u0000\u0000\u01ba\u01bb\u0005O\u0000\u0000\u01bb\u01ca\u0005"+
		"s\u0000\u0000\u01bc\u01bd\u0005*\u0000\u0000\u01bd\u01be\u0005O\u0000"+
		"\u0000\u01be\u01bf\u0005@\u0000\u0000\u01bf\u01c4\u0003,\u0016\u0000\u01c0"+
		"\u01c1\u0005P\u0000\u0000\u01c1\u01c3\u0003,\u0016\u0000\u01c2\u01c0\u0001"+
		"\u0000\u0000\u0000\u01c3\u01c6\u0001\u0000\u0000\u0000\u01c4\u01c2\u0001"+
		"\u0000\u0000\u0000\u01c4\u01c5\u0001\u0000\u0000\u0000\u01c5\u01c7\u0001"+
		"\u0000\u0000\u0000\u01c6\u01c4\u0001\u0000\u0000\u0000\u01c7\u01c8\u0005"+
		"A\u0000\u0000\u01c8\u01ca\u0001\u0000\u0000\u0000\u01c9\u01b0\u0001\u0000"+
		"\u0000\u0000\u01c9\u01b3\u0001\u0000\u0000\u0000\u01c9\u01b6\u0001\u0000"+
		"\u0000\u0000\u01c9\u01b9\u0001\u0000\u0000\u0000\u01c9\u01bc\u0001\u0000"+
		"\u0000\u0000\u01ca/\u0001\u0000\u0000\u0000\u01cb\u01d4\u0005>\u0000\u0000"+
		"\u01cc\u01d1\u0003\"\u0011\u0000\u01cd\u01ce\u0005P\u0000\u0000\u01ce"+
		"\u01d0\u0003\"\u0011\u0000\u01cf\u01cd\u0001\u0000\u0000\u0000\u01d0\u01d3"+
		"\u0001\u0000\u0000\u0000\u01d1\u01cf\u0001\u0000\u0000\u0000\u01d1\u01d2"+
		"\u0001\u0000\u0000\u0000\u01d2\u01d5\u0001\u0000\u0000\u0000\u01d3\u01d1"+
		"\u0001\u0000\u0000\u0000\u01d4\u01cc\u0001\u0000\u0000\u0000\u01d4\u01d5"+
		"\u0001\u0000\u0000\u0000\u01d5\u01d6\u0001\u0000\u0000\u0000\u01d6\u01d9"+
		"\u0005?\u0000\u0000\u01d7\u01d8\u0005O\u0000\u0000\u01d8\u01da\u0003T"+
		"*\u0000\u01d9\u01d7\u0001\u0000\u0000\u0000\u01d9\u01da\u0001\u0000\u0000"+
		"\u0000\u01da\u01db\u0001\u0000\u0000\u0000\u01db\u01dc\u0005D\u0000\u0000"+
		"\u01dc\u01df\u0005C\u0000\u0000\u01dd\u01e0\u0003b1\u0000\u01de\u01e0"+
		"\u0003t:\u0000\u01df\u01dd\u0001\u0000\u0000\u0000\u01df\u01de\u0001\u0000"+
		"\u0000\u0000\u01e01\u0001\u0000\u0000\u0000\u01e1\u01e2\u0005\u0002\u0000"+
		"\u0000\u01e2\u01e3\u0003(\u0014\u0000\u01e33\u0001\u0000\u0000\u0000\u01e4"+
		"\u01e7\u0005\u0006\u0000\u0000\u01e5\u01e8\u0003b1\u0000\u01e6\u01e8\u0003"+
		">\u001f\u0000\u01e7\u01e5\u0001\u0000\u0000\u0000\u01e7\u01e6\u0001\u0000"+
		"\u0000\u0000\u01e8\u01e9\u0001\u0000\u0000\u0000\u01e9\u01ea\u0005N\u0000"+
		"\u0000\u01ea5\u0001\u0000\u0000\u0000\u01eb\u01ec\u0007\u0003\u0000\u0000"+
		"\u01ec7\u0001\u0000\u0000\u0000\u01ed\u01ee\u0007\u0004\u0000\u0000\u01ee"+
		"9\u0001\u0000\u0000\u0000\u01ef\u01f0\u0007\u0005\u0000\u0000\u01f0;\u0001"+
		"\u0000\u0000\u0000\u01f1\u01f2\u0003b1\u0000\u01f2\u01f3\u00036\u001b"+
		"\u0000\u01f3\u01f4\u0003b1\u0000\u01f4\u01fe\u0001\u0000\u0000\u0000\u01f5"+
		"\u01f9\u0003b1\u0000\u01f6\u01f7\u00038\u001c\u0000\u01f7\u01f8\u0003"+
		"b1\u0000\u01f8\u01fa\u0001\u0000\u0000\u0000\u01f9\u01f6\u0001\u0000\u0000"+
		"\u0000\u01fa\u01fb\u0001\u0000\u0000\u0000\u01fb\u01f9\u0001\u0000\u0000"+
		"\u0000\u01fb\u01fc\u0001\u0000\u0000\u0000\u01fc\u01fe\u0001\u0000\u0000"+
		"\u0000\u01fd\u01f1\u0001\u0000\u0000\u0000\u01fd\u01f5\u0001\u0000\u0000"+
		"\u0000\u01fe=\u0001\u0000\u0000\u0000\u01ff\u0200\u0005>\u0000\u0000\u0200"+
		"\u0201\u0003<\u001e\u0000\u0201\u0202\u0005?\u0000\u0000\u0202\u0205\u0001"+
		"\u0000\u0000\u0000\u0203\u0205\u0003<\u001e\u0000\u0204\u01ff\u0001\u0000"+
		"\u0000\u0000\u0204\u0203\u0001\u0000\u0000\u0000\u0205?\u0001\u0000\u0000"+
		"\u0000\u0206\u0207\u0005\t\u0000\u0000\u0207\u0208\u0005u\u0000\u0000"+
		"\u0208\u020c\u0005<\u0000\u0000\u0209\u020b\u0003B!\u0000\u020a\u0209"+
		"\u0001\u0000\u0000\u0000\u020b\u020e\u0001\u0000\u0000\u0000\u020c\u020a"+
		"\u0001\u0000\u0000\u0000\u020c\u020d\u0001\u0000\u0000\u0000\u020d\u020f"+
		"\u0001\u0000\u0000\u0000\u020e\u020c\u0001\u0000\u0000\u0000\u020f\u0210"+
		"\u0005=\u0000\u0000\u0210A\u0001\u0000\u0000\u0000\u0211\u0212\u0005u"+
		"\u0000\u0000\u0212\u0213\u0005O\u0000\u0000\u0213\u0214\u0003R)\u0000"+
		"\u0214\u0215\u0005N\u0000\u0000\u0215C\u0001\u0000\u0000\u0000\u0216\u0217"+
		"\u0007\u0002\u0000\u0000\u0217\u0218\u0005u\u0000\u0000\u0218\u0219\u0005"+
		"D\u0000\u0000\u0219\u021a\u0003j5\u0000\u021a\u021b\u0005N\u0000\u0000"+
		"\u021bE\u0001\u0000\u0000\u0000\u021c\u021d\u0005\u0001\u0000\u0000\u021d"+
		"\u0220\u0005u\u0000\u0000\u021e\u021f\u0005\r\u0000\u0000\u021f\u0221"+
		"\u0005u\u0000\u0000\u0220\u021e\u0001\u0000\u0000\u0000\u0220\u0221\u0001"+
		"\u0000\u0000\u0000\u0221\u0222\u0001\u0000\u0000\u0000\u0222\u0226\u0005"+
		"<\u0000\u0000\u0223\u0225\u0003H$\u0000\u0224\u0223\u0001\u0000\u0000"+
		"\u0000\u0225\u0228\u0001\u0000\u0000\u0000\u0226\u0224\u0001\u0000\u0000"+
		"\u0000\u0226\u0227\u0001\u0000\u0000\u0000\u0227\u0229\u0001\u0000\u0000"+
		"\u0000\u0228\u0226\u0001\u0000\u0000\u0000\u0229\u022a\u0005=\u0000\u0000"+
		"\u022aG\u0001\u0000\u0000\u0000\u022b\u022f\u0003\u001a\r\u0000\u022c"+
		"\u022f\u0003&\u0013\u0000\u022d\u022f\u0003n7\u0000\u022e\u022b\u0001"+
		"\u0000\u0000\u0000\u022e\u022c\u0001\u0000\u0000\u0000\u022e\u022d\u0001"+
		"\u0000\u0000\u0000\u022fI\u0001\u0000\u0000\u0000\u0230\u0233\u0005\b"+
		"\u0000\u0000\u0231\u0234\u0003F#\u0000\u0232\u0234\u0003@ \u0000\u0233"+
		"\u0231\u0001\u0000\u0000\u0000\u0233\u0232\u0001\u0000\u0000\u0000\u0234"+
		"K\u0001\u0000\u0000\u0000\u0235\u0236\u0005\u0007\u0000\u0000\u0236\u0237"+
		"\u0005<\u0000\u0000\u0237\u0238\u0005u\u0000\u0000\u0238\u0239\u0005="+
		"\u0000\u0000\u0239\u023a\u0005 \u0000\u0000\u023a\u023b\u0005s\u0000\u0000"+
		"\u023b\u023c\u0005N\u0000\u0000\u023cM\u0001\u0000\u0000\u0000\u023d\u023e"+
		"\u0003R)\u0000\u023e\u023f\u0005@\u0000\u0000\u023f\u0240\u0005A\u0000"+
		"\u0000\u0240\u0247\u0001\u0000\u0000\u0000\u0241\u0242\u0005%\u0000\u0000"+
		"\u0242\u0243\u0005B\u0000\u0000\u0243\u0244\u0003R)\u0000\u0244\u0245"+
		"\u0005C\u0000\u0000\u0245\u0247\u0001\u0000\u0000\u0000\u0246\u023d\u0001"+
		"\u0000\u0000\u0000\u0246\u0241\u0001\u0000\u0000\u0000\u0247O\u0001\u0000"+
		"\u0000\u0000\u0248\u0251\u0005@\u0000\u0000\u0249\u024e\u0003R)\u0000"+
		"\u024a\u024b\u0005P\u0000\u0000\u024b\u024d\u0003R)\u0000\u024c\u024a"+
		"\u0001\u0000\u0000\u0000\u024d\u0250\u0001\u0000\u0000\u0000\u024e\u024c"+
		"\u0001\u0000\u0000\u0000\u024e\u024f\u0001\u0000\u0000\u0000\u024f\u0252"+
		"\u0001\u0000\u0000\u0000\u0250\u024e\u0001\u0000\u0000\u0000\u0251\u0249"+
		"\u0001\u0000\u0000\u0000\u0251\u0252\u0001\u0000\u0000\u0000\u0252\u0253"+
		"\u0001\u0000\u0000\u0000\u0253\u0254\u0005A\u0000\u0000\u0254Q\u0001\u0000"+
		"\u0000\u0000\u0255\u0256\u0007\u0006\u0000\u0000\u0256S\u0001\u0000\u0000"+
		"\u0000\u0257\u025b\u0003R)\u0000\u0258\u025b\u0003P(\u0000\u0259\u025b"+
		"\u0003N\'\u0000\u025a\u0257\u0001\u0000\u0000\u0000\u025a\u0258\u0001"+
		"\u0000\u0000\u0000\u025a\u0259\u0001\u0000\u0000\u0000\u025bU\u0001\u0000"+
		"\u0000\u0000\u025c\u0268\u0005@\u0000\u0000\u025d\u0262\u0003b1\u0000"+
		"\u025e\u025f\u0005P\u0000\u0000\u025f\u0261\u0003b1\u0000\u0260\u025e"+
		"\u0001\u0000\u0000\u0000\u0261\u0264\u0001\u0000\u0000\u0000\u0262\u0260"+
		"\u0001\u0000\u0000\u0000\u0262\u0263\u0001\u0000\u0000\u0000\u0263\u0266"+
		"\u0001\u0000\u0000\u0000\u0264\u0262\u0001\u0000\u0000\u0000\u0265\u0267"+
		"\u0005P\u0000\u0000\u0266\u0265\u0001\u0000\u0000\u0000\u0266\u0267\u0001"+
		"\u0000\u0000\u0000\u0267\u0269\u0001\u0000\u0000\u0000\u0268\u025d\u0001"+
		"\u0000\u0000\u0000\u0268\u0269\u0001\u0000\u0000\u0000\u0269\u026a\u0001"+
		"\u0000\u0000\u0000\u026a\u026b\u0005A\u0000\u0000\u026bW\u0001\u0000\u0000"+
		"\u0000\u026c\u026d\u0007\u0007\u0000\u0000\u026dY\u0001\u0000\u0000\u0000"+
		"\u026e\u0273\u0005u\u0000\u0000\u026f\u0273\u0003`0\u0000\u0270\u0273"+
		"\u0005\u000f\u0000\u0000\u0271\u0273\u0005\u000e\u0000\u0000\u0272\u026e"+
		"\u0001\u0000\u0000\u0000\u0272\u026f\u0001\u0000\u0000\u0000\u0272\u0270"+
		"\u0001\u0000\u0000\u0000\u0272\u0271\u0001\u0000\u0000\u0000\u0273\u027d"+
		"\u0001\u0000\u0000\u0000\u0274\u0279\u0005>\u0000\u0000\u0275\u027a\u0005"+
		"u\u0000\u0000\u0276\u027a\u0003`0\u0000\u0277\u027a\u0005\u000f\u0000"+
		"\u0000\u0278\u027a\u0005\u000e\u0000\u0000\u0279\u0275\u0001\u0000\u0000"+
		"\u0000\u0279\u0276\u0001\u0000\u0000\u0000\u0279\u0277\u0001\u0000\u0000"+
		"\u0000\u0279\u0278\u0001\u0000\u0000\u0000\u027a\u027b\u0001\u0000\u0000"+
		"\u0000\u027b\u027d\u0005?\u0000\u0000\u027c\u0272\u0001\u0000\u0000\u0000"+
		"\u027c\u0274\u0001\u0000\u0000\u0000\u027d[\u0001\u0000\u0000\u0000\u027e"+
		"\u027f\u0007\b\u0000\u0000\u027f\u0281\u0005Q\u0000\u0000\u0280\u027e"+
		"\u0001\u0000\u0000\u0000\u0280\u0281\u0001\u0000\u0000\u0000\u0281\u0282"+
		"\u0001\u0000\u0000\u0000\u0282\u0283\u0003Z-\u0000\u0283\u0284\u0005Q"+
		"\u0000\u0000\u0284\u0285\u0005u\u0000\u0000\u0285]\u0001\u0000\u0000\u0000"+
		"\u0286\u0287\u0007\b\u0000\u0000\u0287\u0289\u0005Q\u0000\u0000\u0288"+
		"\u0286\u0001\u0000\u0000\u0000\u0288\u0289\u0001\u0000\u0000\u0000\u0289"+
		"\u028a\u0001\u0000\u0000\u0000\u028a\u028b\u0003Z-\u0000\u028b\u028c\u0005"+
		"Q\u0000\u0000\u028c\u028d\u0005u\u0000\u0000\u028d\u0296\u0005>\u0000"+
		"\u0000\u028e\u0293\u0003b1\u0000\u028f\u0290\u0005P\u0000\u0000\u0290"+
		"\u0292\u0003b1\u0000\u0291\u028f\u0001\u0000\u0000\u0000\u0292\u0295\u0001"+
		"\u0000\u0000\u0000\u0293\u0291\u0001\u0000\u0000\u0000\u0293\u0294\u0001"+
		"\u0000\u0000\u0000\u0294\u0297\u0001\u0000\u0000\u0000\u0295\u0293\u0001"+
		"\u0000\u0000\u0000\u0296\u028e\u0001\u0000\u0000\u0000\u0296\u0297\u0001"+
		"\u0000\u0000\u0000\u0297\u0298\u0001\u0000\u0000\u0000\u0298\u0299\u0005"+
		"?\u0000\u0000\u0299_\u0001\u0000\u0000\u0000\u029a\u029b\u0005u\u0000"+
		"\u0000\u029b\u029c\u0005\u001f\u0000\u0000\u029c\u02a3\u0003R)\u0000\u029d"+
		"\u029e\u0005B\u0000\u0000\u029e\u029f\u0003R)\u0000\u029f\u02a0\u0005"+
		"C\u0000\u0000\u02a0\u02a1\u0005u\u0000\u0000\u02a1\u02a3\u0001\u0000\u0000"+
		"\u0000\u02a2\u029a\u0001\u0000\u0000\u0000\u02a2\u029d\u0001\u0000\u0000"+
		"\u0000\u02a3a\u0001\u0000\u0000\u0000\u02a4\u02b0\u0003,\u0016\u0000\u02a5"+
		"\u02b0\u0003p8\u0000\u02a6\u02b0\u0003X,\u0000\u02a7\u02b0\u0003\\.\u0000"+
		"\u02a8\u02b0\u0003^/\u0000\u02a9\u02b0\u0003V+\u0000\u02aa\u02b0\u0003"+
		"`0\u0000\u02ab\u02b0\u00030\u0018\u0000\u02ac\u02b0\u0003f3\u0000\u02ad"+
		"\u02b0\u0003t:\u0000\u02ae\u02b0\u0005o\u0000\u0000\u02af\u02a4\u0001"+
		"\u0000\u0000\u0000\u02af\u02a5\u0001\u0000\u0000\u0000\u02af\u02a6\u0001"+
		"\u0000\u0000\u0000\u02af\u02a7\u0001\u0000\u0000\u0000\u02af\u02a8\u0001"+
		"\u0000\u0000\u0000\u02af\u02a9\u0001\u0000\u0000\u0000\u02af\u02aa\u0001"+
		"\u0000\u0000\u0000\u02af\u02ab\u0001\u0000\u0000\u0000\u02af\u02ac\u0001"+
		"\u0000\u0000\u0000\u02af\u02ad\u0001\u0000\u0000\u0000\u02af\u02ae\u0001"+
		"\u0000\u0000\u0000\u02b0c\u0001\u0000\u0000\u0000\u02b1\u02b4\u0005u\u0000"+
		"\u0000\u02b2\u02b4\u0003\\.\u0000\u02b3\u02b1\u0001\u0000\u0000\u0000"+
		"\u02b3\u02b2\u0001\u0000\u0000\u0000\u02b4\u02b5\u0001\u0000\u0000\u0000"+
		"\u02b5\u02b6\u0005D\u0000\u0000\u02b6\u02b7\u0003b1\u0000\u02b7\u02b8"+
		"\u0005N\u0000\u0000\u02b8e\u0001\u0000\u0000\u0000\u02b9\u02c2\u0005<"+
		"\u0000\u0000\u02ba\u02bf\u0003h4\u0000\u02bb\u02bc\u0005P\u0000\u0000"+
		"\u02bc\u02be\u0003h4\u0000\u02bd\u02bb\u0001\u0000\u0000\u0000\u02be\u02c1"+
		"\u0001\u0000\u0000\u0000\u02bf\u02bd\u0001\u0000\u0000\u0000\u02bf\u02c0"+
		"\u0001\u0000\u0000\u0000\u02c0\u02c3\u0001\u0000\u0000\u0000\u02c1\u02bf"+
		"\u0001\u0000\u0000\u0000\u02c2\u02ba\u0001\u0000\u0000\u0000\u02c2\u02c3"+
		"\u0001\u0000\u0000\u0000\u02c3\u02c4\u0001\u0000\u0000\u0000\u02c4\u02c5"+
		"\u0005=\u0000\u0000\u02c5g\u0001\u0000\u0000\u0000\u02c6\u02c7\u0005u"+
		"\u0000\u0000\u02c7\u02c8\u0005O\u0000\u0000\u02c8\u02cd\u0003b1\u0000"+
		"\u02c9\u02ca\u0003^/\u0000\u02ca\u02cb\u0005N\u0000\u0000\u02cb\u02cd"+
		"\u0001\u0000\u0000\u0000\u02cc\u02c6\u0001\u0000\u0000\u0000\u02cc\u02c9"+
		"\u0001\u0000\u0000\u0000\u02cdi\u0001\u0000\u0000\u0000\u02ce\u02cf\u0005"+
		"\u0014\u0000\u0000\u02cf\u02d0\u0005u\u0000\u0000\u02d0\u02d1\u0005>\u0000"+
		"\u0000\u02d1\u02d6\u0003b1\u0000\u02d2\u02d3\u0005P\u0000\u0000\u02d3"+
		"\u02d5\u0003b1\u0000\u02d4\u02d2\u0001\u0000\u0000\u0000\u02d5\u02d8\u0001"+
		"\u0000\u0000\u0000\u02d6\u02d4\u0001\u0000\u0000\u0000\u02d6\u02d7\u0001"+
		"\u0000\u0000\u0000\u02d7\u02d9\u0001\u0000\u0000\u0000\u02d8\u02d6\u0001"+
		"\u0000\u0000\u0000\u02d9\u02da\u0005?\u0000\u0000\u02dak\u0001\u0000\u0000"+
		"\u0000\u02db\u02dc\u0005\u0006\u0000\u0000\u02dc\u02dd\u0003t:\u0000\u02dd"+
		"\u02de\u0005N\u0000\u0000\u02dem\u0001\u0000\u0000\u0000\u02df\u02e0\u0007"+
		"\t\u0000\u0000\u02e0\u02e9\u0005>\u0000\u0000\u02e1\u02e6\u0003b1\u0000"+
		"\u02e2\u02e3\u0005P\u0000\u0000\u02e3\u02e5\u0003b1\u0000\u02e4\u02e2"+
		"\u0001\u0000\u0000\u0000\u02e5\u02e8\u0001\u0000\u0000\u0000\u02e6\u02e4"+
		"\u0001\u0000\u0000\u0000\u02e6\u02e7\u0001\u0000\u0000\u0000\u02e7\u02ea"+
		"\u0001\u0000\u0000\u0000\u02e8\u02e6\u0001\u0000\u0000\u0000\u02e9\u02e1"+
		"\u0001\u0000\u0000\u0000\u02e9\u02ea\u0001\u0000\u0000\u0000\u02ea\u02eb"+
		"\u0001\u0000\u0000\u0000\u02eb\u02ec\u0005?\u0000\u0000\u02ec\u02ed\u0005"+
		"N\u0000\u0000\u02edo\u0001\u0000\u0000\u0000\u02ee\u02f7\u0005<\u0000"+
		"\u0000\u02ef\u02f4\u0003r9\u0000\u02f0\u02f1\u0005P\u0000\u0000\u02f1"+
		"\u02f3\u0003r9\u0000\u02f2\u02f0\u0001\u0000\u0000\u0000\u02f3\u02f6\u0001"+
		"\u0000\u0000\u0000\u02f4\u02f2\u0001\u0000\u0000\u0000\u02f4\u02f5\u0001"+
		"\u0000\u0000\u0000\u02f5\u02f8\u0001\u0000\u0000\u0000\u02f6\u02f4\u0001"+
		"\u0000\u0000\u0000\u02f7\u02ef\u0001\u0000\u0000\u0000\u02f7\u02f8\u0001"+
		"\u0000\u0000\u0000\u02f8\u02fa\u0001\u0000\u0000\u0000\u02f9\u02fb\u0005"+
		"P\u0000\u0000\u02fa\u02f9\u0001\u0000\u0000\u0000\u02fa\u02fb\u0001\u0000"+
		"\u0000\u0000\u02fb\u02fc\u0001\u0000\u0000\u0000\u02fc\u02fd\u0005=\u0000"+
		"\u0000\u02fdq\u0001\u0000\u0000\u0000\u02fe\u02ff\u0005u\u0000\u0000\u02ff"+
		"\u0300\u0005O\u0000\u0000\u0300\u0301\u0003b1\u0000\u0301s\u0001\u0000"+
		"\u0000\u0000\u0302\u030d\u0003x<\u0000\u0303\u030d\u0005s\u0000\u0000"+
		"\u0304\u030d\u0005u\u0000\u0000\u0305\u030d\u0003v;\u0000\u0306\u0307"+
		"\u0005>\u0000\u0000\u0307\u0308\u0003t:\u0000\u0308\u0309\u0005?\u0000"+
		"\u0000\u0309\u030d\u0001\u0000\u0000\u0000\u030a\u030d\u0003\\.\u0000"+
		"\u030b\u030d\u0003V+\u0000\u030c\u0302\u0001\u0000\u0000\u0000\u030c\u0303"+
		"\u0001\u0000\u0000\u0000\u030c\u0304\u0001\u0000\u0000\u0000\u030c\u0305"+
		"\u0001\u0000\u0000\u0000\u030c\u0306\u0001\u0000\u0000\u0000\u030c\u030a"+
		"\u0001\u0000\u0000\u0000\u030c\u030b\u0001\u0000\u0000\u0000\u030du\u0001"+
		"\u0000\u0000\u0000\u030e\u030f\u0006;\uffff\uffff\u0000\u030f\u0310\u0005"+
		"s\u0000\u0000\u0310\u0311\u0005I\u0000\u0000\u0311\u0316\u0003t:\u0000"+
		"\u0312\u0313\u0005u\u0000\u0000\u0313\u0314\u0005I\u0000\u0000\u0314\u0316"+
		"\u0003t:\u0000\u0315\u030e\u0001\u0000\u0000\u0000\u0315\u0312\u0001\u0000"+
		"\u0000\u0000\u0316\u031c\u0001\u0000\u0000\u0000\u0317\u0318\n\u0001\u0000"+
		"\u0000\u0318\u0319\u0005I\u0000\u0000\u0319\u031b\u0003t:\u0000\u031a"+
		"\u0317\u0001\u0000\u0000\u0000\u031b\u031e\u0001\u0000\u0000\u0000\u031c"+
		"\u031a\u0001\u0000\u0000\u0000\u031c\u031d\u0001\u0000\u0000\u0000\u031d"+
		"w\u0001\u0000\u0000\u0000\u031e\u031c\u0001\u0000\u0000\u0000\u031f\u0323"+
		"\u0005T\u0000\u0000\u0320\u0322\u0003z=\u0000\u0321\u0320\u0001\u0000"+
		"\u0000\u0000\u0322\u0325\u0001\u0000\u0000\u0000\u0323\u0321\u0001\u0000"+
		"\u0000\u0000\u0323\u0324\u0001\u0000\u0000\u0000\u0324\u0326\u0001\u0000"+
		"\u0000\u0000\u0325\u0323\u0001\u0000\u0000\u0000\u0326\u0327\u0005T\u0000"+
		"\u0000\u0327y\u0001\u0000\u0000\u0000\u0328\u032f\u0003|>\u0000\u0329"+
		"\u032f\u0005u\u0000\u0000\u032a\u032f\u00038\u001c\u0000\u032b\u032f\u0003"+
		"6\u001b\u0000\u032c\u032f\u0003:\u001d\u0000\u032d\u032f\u0005t\u0000"+
		"\u0000\u032e\u0328\u0001\u0000\u0000\u0000\u032e\u0329\u0001\u0000\u0000"+
		"\u0000\u032e\u032a\u0001\u0000\u0000\u0000\u032e\u032b\u0001\u0000\u0000"+
		"\u0000\u032e\u032c\u0001\u0000\u0000\u0000\u032e\u032d\u0001\u0000\u0000"+
		"\u0000\u032f{\u0001\u0000\u0000\u0000\u0330\u0331\u0005U\u0000\u0000\u0331"+
		"\u0332\u0005<\u0000\u0000\u0332\u0333\u0003t:\u0000\u0333\u0334\u0005"+
		"=\u0000\u0000\u0334}\u0001\u0000\u0000\u0000\u0335\u0336\u0007\n\u0000"+
		"\u0000\u0336\u007f\u0001\u0000\u0000\u0000\u0337\u0338\u0005+\u0000\u0000"+
		"\u0338\u0339\u0005>\u0000\u0000\u0339\u033a\u0005<\u0000\u0000\u033a\u033b"+
		"\u0003\u0084B\u0000\u033b\u0344\u0005P\u0000\u0000\u033c\u0341\u0003\u0082"+
		"A\u0000\u033d\u033e\u0005P\u0000\u0000\u033e\u0340\u0003\u0082A\u0000"+
		"\u033f\u033d\u0001\u0000\u0000\u0000\u0340\u0343\u0001\u0000\u0000\u0000"+
		"\u0341\u033f\u0001\u0000\u0000\u0000\u0341\u0342\u0001\u0000\u0000\u0000"+
		"\u0342\u0345\u0001\u0000\u0000\u0000\u0343\u0341\u0001\u0000\u0000\u0000"+
		"\u0344\u033c\u0001\u0000\u0000\u0000\u0344\u0345\u0001\u0000\u0000\u0000"+
		"\u0345\u0346\u0001\u0000\u0000\u0000\u0346\u0349\u0005P\u0000\u0000\u0347"+
		"\u034a\u0003\u0088D\u0000\u0348\u034a\u0003\u0086C\u0000\u0349\u0347\u0001"+
		"\u0000\u0000\u0000\u0349\u0348\u0001\u0000\u0000\u0000\u034a\u034b\u0001"+
		"\u0000\u0000\u0000\u034b\u034e\u0005P\u0000\u0000\u034c\u034f\u0003\u008e"+
		"G\u0000\u034d\u034f\u0003\u008cF\u0000\u034e\u034c\u0001\u0000\u0000\u0000"+
		"\u034e\u034d\u0001\u0000\u0000\u0000\u034f\u0351\u0001\u0000\u0000\u0000"+
		"\u0350\u0352\u0005P\u0000\u0000\u0351\u0350\u0001\u0000\u0000\u0000\u0351"+
		"\u0352\u0001\u0000\u0000\u0000\u0352\u0353\u0001\u0000\u0000\u0000\u0353"+
		"\u0354\u0005=\u0000\u0000\u0354\u0355\u0005?\u0000\u0000\u0355\u0081\u0001"+
		"\u0000\u0000\u0000\u0356\u0357\u0005u\u0000\u0000\u0357\u0365\u0005O\u0000"+
		"\u0000\u0358\u0366\u0007\u000b\u0000\u0000\u0359\u0362\u0005@\u0000\u0000"+
		"\u035a\u035f\u0007\u000b\u0000\u0000\u035b\u035c\u0005P\u0000\u0000\u035c"+
		"\u035e\u0007\u000b\u0000\u0000\u035d\u035b\u0001\u0000\u0000\u0000\u035e"+
		"\u0361\u0001\u0000\u0000\u0000\u035f\u035d\u0001\u0000\u0000\u0000\u035f"+
		"\u0360\u0001\u0000\u0000\u0000\u0360\u0363\u0001\u0000\u0000\u0000\u0361"+
		"\u035f\u0001\u0000\u0000\u0000\u0362\u035a\u0001\u0000\u0000\u0000\u0362"+
		"\u0363\u0001\u0000\u0000\u0000\u0363\u0364\u0001\u0000\u0000\u0000\u0364"+
		"\u0366\u0005A\u0000\u0000\u0365\u0358\u0001\u0000\u0000\u0000\u0365\u0359"+
		"\u0001\u0000\u0000\u0000\u0366\u0083\u0001\u0000\u0000\u0000\u0367\u0368"+
		"\u0005;\u0000\u0000\u0368\u0369\u0005O\u0000\u0000\u0369\u036a\u0005s"+
		"\u0000\u0000\u036a\u0085\u0001\u0000\u0000\u0000\u036b\u036c\u00057\u0000"+
		"\u0000\u036c\u036d\u0005O\u0000\u0000\u036d\u036e\u0005T\u0000\u0000\u036e"+
		"\u036f\u0003\u0092I\u0000\u036f\u0370\u0005T\u0000\u0000\u0370\u0087\u0001"+
		"\u0000\u0000\u0000\u0371\u0372\u00059\u0000\u0000\u0372\u0373\u0005O\u0000"+
		"\u0000\u0373\u0374\u0005s\u0000\u0000\u0374\u0089\u0001\u0000\u0000\u0000"+
		"\u0375\u0379\u0005T\u0000\u0000\u0376\u0378\u0003\u00acV\u0000\u0377\u0376"+
		"\u0001\u0000\u0000\u0000\u0378\u037b\u0001\u0000\u0000\u0000\u0379\u0377"+
		"\u0001\u0000\u0000\u0000\u0379\u037a\u0001\u0000\u0000\u0000\u037a\u037c"+
		"\u0001\u0000\u0000\u0000\u037b\u0379\u0001\u0000\u0000\u0000\u037c\u037d"+
		"\u0005T\u0000\u0000\u037d\u008b\u0001\u0000\u0000\u0000\u037e\u037f\u0005"+
		"8\u0000\u0000\u037f\u0380\u0005O\u0000\u0000\u0380\u0389\u0005@\u0000"+
		"\u0000\u0381\u0386\u0003\u008aE\u0000\u0382\u0383\u0005P\u0000\u0000\u0383"+
		"\u0385\u0003\u008aE\u0000\u0384\u0382\u0001\u0000\u0000\u0000\u0385\u0388"+
		"\u0001\u0000\u0000\u0000\u0386\u0384\u0001\u0000\u0000\u0000\u0386\u0387"+
		"\u0001\u0000\u0000\u0000\u0387\u038a\u0001\u0000\u0000\u0000\u0388\u0386"+
		"\u0001\u0000\u0000\u0000\u0389\u0381\u0001\u0000\u0000\u0000\u0389\u038a"+
		"\u0001\u0000\u0000\u0000\u038a\u038b\u0001\u0000\u0000\u0000\u038b\u038c"+
		"\u0005A\u0000\u0000\u038c\u008d\u0001\u0000\u0000\u0000\u038d\u038e\u0005"+
		":\u0000\u0000\u038e\u038f\u0005O\u0000\u0000\u038f\u0398\u0005@\u0000"+
		"\u0000\u0390\u0395\u0005s\u0000\u0000\u0391\u0392\u0005P\u0000\u0000\u0392"+
		"\u0394\u0005s\u0000\u0000\u0393\u0391\u0001\u0000\u0000\u0000\u0394\u0397"+
		"\u0001\u0000\u0000\u0000\u0395\u0393\u0001\u0000\u0000\u0000\u0395\u0396"+
		"\u0001\u0000\u0000\u0000\u0396\u0399\u0001\u0000\u0000\u0000\u0397\u0395"+
		"\u0001\u0000\u0000\u0000\u0398\u0390\u0001\u0000\u0000\u0000\u0398\u0399"+
		"\u0001\u0000\u0000\u0000\u0399\u039a\u0001\u0000\u0000\u0000\u039a\u039b"+
		"\u0005A\u0000\u0000\u039b\u008f\u0001\u0000\u0000\u0000\u039c\u039d\u0005"+
		"0\u0000\u0000\u039d\u039e\u0005>\u0000\u0000\u039e\u03a7\u0005<\u0000"+
		"\u0000\u039f\u03a4\u0003\u0082A\u0000\u03a0\u03a1\u0005P\u0000\u0000\u03a1"+
		"\u03a3\u0003\u0082A\u0000\u03a2\u03a0\u0001\u0000\u0000\u0000\u03a3\u03a6"+
		"\u0001\u0000\u0000\u0000\u03a4\u03a2\u0001\u0000\u0000\u0000\u03a4\u03a5"+
		"\u0001\u0000\u0000\u0000\u03a5\u03a8\u0001\u0000\u0000\u0000\u03a6\u03a4"+
		"\u0001\u0000\u0000\u0000\u03a7\u039f\u0001\u0000\u0000\u0000\u03a7\u03a8"+
		"\u0001\u0000\u0000\u0000\u03a8\u03a9\u0001\u0000\u0000\u0000\u03a9\u03aa"+
		"\u0005=\u0000\u0000\u03aa\u03ab\u0005?\u0000\u0000\u03ab\u0091\u0001\u0000"+
		"\u0000\u0000\u03ac\u03ae\u0003\u0094J\u0000\u03ad\u03ac\u0001\u0000\u0000"+
		"\u0000\u03ae\u03b1\u0001\u0000\u0000\u0000\u03af\u03ad\u0001\u0000\u0000"+
		"\u0000\u03af\u03b0\u0001\u0000\u0000\u0000\u03b0\u0093\u0001\u0000\u0000"+
		"\u0000\u03b1\u03af\u0001\u0000\u0000\u0000\u03b2\u03b7\u0003\u0096K\u0000"+
		"\u03b3\u03b6\u0003\u0094J\u0000\u03b4\u03b6\u0003\u00a2Q\u0000\u03b5\u03b3"+
		"\u0001\u0000\u0000\u0000\u03b5\u03b4\u0001\u0000\u0000\u0000\u03b6\u03b9"+
		"\u0001\u0000\u0000\u0000\u03b7\u03b5\u0001\u0000\u0000\u0000\u03b7\u03b8"+
		"\u0001\u0000\u0000\u0000\u03b8\u03ba\u0001\u0000\u0000\u0000\u03b9\u03b7"+
		"\u0001\u0000\u0000\u0000\u03ba\u03bb\u0003\u0098L\u0000\u03bb\u03be\u0001"+
		"\u0000\u0000\u0000\u03bc\u03be\u0003\u009aM\u0000\u03bd\u03b2\u0001\u0000"+
		"\u0000\u0000\u03bd\u03bc\u0001\u0000\u0000\u0000\u03be\u0095\u0001\u0000"+
		"\u0000\u0000\u03bf\u03c0\u0005B\u0000\u0000\u03c0\u03c5\u0005u\u0000\u0000"+
		"\u03c1\u03c4\u0003\u009cN\u0000\u03c2\u03c4\u0003\u00a0P\u0000\u03c3\u03c1"+
		"\u0001\u0000\u0000\u0000\u03c3\u03c2\u0001\u0000\u0000\u0000\u03c4\u03c7"+
		"\u0001\u0000\u0000\u0000\u03c5\u03c3\u0001\u0000\u0000\u0000\u03c5\u03c6"+
		"\u0001\u0000\u0000\u0000\u03c6\u03c8\u0001\u0000\u0000\u0000\u03c7\u03c5"+
		"\u0001\u0000\u0000\u0000\u03c8\u03c9\u0005C\u0000\u0000\u03c9\u0097\u0001"+
		"\u0000\u0000\u0000\u03ca\u03cb\u0005B\u0000\u0000\u03cb\u03cc\u0005L\u0000"+
		"\u0000\u03cc\u03cd\u0005u\u0000\u0000\u03cd\u03ce\u0005C\u0000\u0000\u03ce"+
		"\u0099\u0001\u0000\u0000\u0000\u03cf\u03d0\u0005B\u0000\u0000\u03d0\u03d5"+
		"\u0005u\u0000\u0000\u03d1\u03d4\u0003\u009cN\u0000\u03d2\u03d4\u0003\u00a0"+
		"P\u0000\u03d3\u03d1\u0001\u0000\u0000\u0000\u03d3\u03d2\u0001\u0000\u0000"+
		"\u0000\u03d4\u03d7\u0001\u0000\u0000\u0000\u03d5\u03d3\u0001\u0000\u0000"+
		"\u0000\u03d5\u03d6\u0001\u0000\u0000\u0000\u03d6\u03d9\u0001\u0000\u0000"+
		"\u0000\u03d7\u03d5\u0001\u0000\u0000\u0000\u03d8\u03da\u0005L\u0000\u0000"+
		"\u03d9\u03d8\u0001\u0000\u0000\u0000\u03d9\u03da\u0001\u0000\u0000\u0000"+
		"\u03da\u03db\u0001\u0000\u0000\u0000\u03db\u03dc\u0005C\u0000\u0000\u03dc"+
		"\u009b\u0001\u0000\u0000\u0000\u03dd\u03de\u0005^\u0000\u0000\u03de\u03df"+
		"\u0005D\u0000\u0000\u03df\u03ea\u0003t:\u0000\u03e0\u03e1\u0005_\u0000"+
		"\u0000\u03e1\u03e2\u0005D\u0000\u0000\u03e2\u03ea\u0003t:\u0000\u03e3"+
		"\u03e4\u0005>\u0000\u0000\u03e4\u03e5\u0003t:\u0000\u03e5\u03e6\u0005"+
		"?\u0000\u0000\u03e6\u03e7\u0005D\u0000\u0000\u03e7\u03e8\u0003t:\u0000"+
		"\u03e8\u03ea\u0001\u0000\u0000\u0000\u03e9\u03dd\u0001\u0000\u0000\u0000"+
		"\u03e9\u03e0\u0001\u0000\u0000\u0000\u03e9\u03e3\u0001\u0000\u0000\u0000"+
		"\u03ea\u009d\u0001\u0000\u0000\u0000\u03eb\u03ef\u0005Z\u0000\u0000\u03ec"+
		"\u03ee\u0003t:\u0000\u03ed\u03ec\u0001\u0000\u0000\u0000\u03ee\u03f1\u0001"+
		"\u0000\u0000\u0000\u03ef\u03ed\u0001\u0000\u0000\u0000\u03ef\u03f0\u0001"+
		"\u0000\u0000\u0000\u03f0\u03f2\u0001\u0000\u0000\u0000\u03f1\u03ef\u0001"+
		"\u0000\u0000\u0000\u03f2\u03f3\u0005[\u0000\u0000\u03f3\u009f\u0001\u0000"+
		"\u0000\u0000\u03f4\u03f5\u0007\f\u0000\u0000\u03f5\u03f6\u0005D\u0000"+
		"\u0000\u03f6\u03f7\u0005s\u0000\u0000\u03f7\u00a1\u0001\u0000\u0000\u0000"+
		"\u03f8\u03f9\u0006Q\uffff\uffff\u0000\u03f9\u03fb\u0005v\u0000\u0000\u03fa"+
		"\u03fc\u0005O\u0000\u0000\u03fb\u03fa\u0001\u0000\u0000\u0000\u03fb\u03fc"+
		"\u0001\u0000\u0000\u0000\u03fc\u0410\u0001\u0000\u0000\u0000\u03fd\u03ff"+
		"\u0005u\u0000\u0000\u03fe\u0400\u0005O\u0000\u0000\u03ff\u03fe\u0001\u0000"+
		"\u0000\u0000\u03ff\u0400\u0001\u0000\u0000\u0000\u0400\u0410\u0001\u0000"+
		"\u0000\u0000\u0401\u0403\u0005t\u0000\u0000\u0402\u0404\u0005O\u0000\u0000"+
		"\u0403\u0402\u0001\u0000\u0000\u0000\u0403\u0404\u0001\u0000\u0000\u0000"+
		"\u0404\u0410\u0001\u0000\u0000\u0000\u0405\u0406\u0005>\u0000\u0000\u0406"+
		"\u0407\u0003\u00a2Q\u0000\u0407\u0409\u0005?\u0000\u0000\u0408\u040a\u0005"+
		"O\u0000\u0000\u0409\u0408\u0001\u0000\u0000\u0000\u0409\u040a\u0001\u0000"+
		"\u0000\u0000\u040a\u0410\u0001\u0000\u0000\u0000\u040b\u040d\u0003\u009e"+
		"O\u0000\u040c\u040e\u0005O\u0000\u0000\u040d\u040c\u0001\u0000\u0000\u0000"+
		"\u040d\u040e\u0001\u0000\u0000\u0000\u040e\u0410\u0001\u0000\u0000\u0000"+
		"\u040f\u03f8\u0001\u0000\u0000\u0000\u040f\u03fd\u0001\u0000\u0000\u0000"+
		"\u040f\u0401\u0001\u0000\u0000\u0000\u040f\u0405\u0001\u0000\u0000\u0000"+
		"\u040f\u040b\u0001\u0000\u0000\u0000\u0410\u0419\u0001\u0000\u0000\u0000"+
		"\u0411\u0412\n\u0002\u0000\u0000\u0412\u0413\u0005I\u0000\u0000\u0413"+
		"\u0415\u0003\u00a2Q\u0000\u0414\u0416\u0005O\u0000\u0000\u0415\u0414\u0001"+
		"\u0000\u0000\u0000\u0415\u0416\u0001\u0000\u0000\u0000\u0416\u0418\u0001"+
		"\u0000\u0000\u0000\u0417\u0411\u0001\u0000\u0000\u0000\u0418\u041b\u0001"+
		"\u0000\u0000\u0000\u0419\u0417\u0001\u0000\u0000\u0000\u0419\u041a\u0001"+
		"\u0000\u0000\u0000\u041a\u00a3\u0001\u0000\u0000\u0000\u041b\u0419\u0001"+
		"\u0000\u0000\u0000\u041c\u0420\u0005u\u0000\u0000\u041d\u041f\u0007\r"+
		"\u0000\u0000\u041e\u041d\u0001\u0000\u0000\u0000\u041f\u0422\u0001\u0000"+
		"\u0000\u0000\u0420\u041e\u0001\u0000\u0000\u0000\u0420\u0421\u0001\u0000"+
		"\u0000\u0000\u0421\u00a5\u0001\u0000\u0000\u0000\u0422\u0420\u0001\u0000"+
		"\u0000\u0000\u0423\u0425\u0005t\u0000\u0000\u0424\u0426\u0007\u000e\u0000"+
		"\u0000\u0425\u0424\u0001\u0000\u0000\u0000\u0425\u0426\u0001\u0000\u0000"+
		"\u0000\u0426\u042b\u0001\u0000\u0000\u0000\u0427\u042b\u0005u\u0000\u0000"+
		"\u0428\u0429\u0005W\u0000\u0000\u0429\u042b\u0007\u000f\u0000\u0000\u042a"+
		"\u0423\u0001\u0000\u0000\u0000\u042a\u0427\u0001\u0000\u0000\u0000\u042a"+
		"\u0428\u0001\u0000\u0000\u0000\u042b\u00a7\u0001\u0000\u0000\u0000\u042c"+
		"\u042e\u0007\u0010\u0000\u0000\u042d\u042c\u0001\u0000\u0000\u0000\u042d"+
		"\u042e\u0001\u0000\u0000\u0000\u042e\u042f\u0001\u0000\u0000\u0000\u042f"+
		"\u0434\u0003\u00a4R\u0000\u0430\u0431\u0005O\u0000\u0000\u0431\u0433\u0003"+
		"\u00a4R\u0000\u0432\u0430\u0001\u0000\u0000\u0000\u0433\u0436\u0001\u0000"+
		"\u0000\u0000\u0434\u0432\u0001\u0000\u0000\u0000\u0434\u0435\u0001\u0000"+
		"\u0000\u0000\u0435\u00a9\u0001\u0000\u0000\u0000\u0436\u0434\u0001\u0000"+
		"\u0000\u0000\u0437\u0438\u0003\u00a4R\u0000\u0438\u043c\u0005O\u0000\u0000"+
		"\u0439\u043b\u0003\u00a6S\u0000\u043a\u0439\u0001\u0000\u0000\u0000\u043b"+
		"\u043e\u0001\u0000\u0000\u0000\u043c\u043a\u0001\u0000\u0000\u0000\u043c"+
		"\u043d\u0001\u0000\u0000\u0000\u043d\u00ab\u0001\u0000\u0000\u0000\u043e"+
		"\u043c\u0001\u0000\u0000\u0000\u043f\u0444\u0003\u00a8T\u0000\u0440\u0441"+
		"\u0005P\u0000\u0000\u0441\u0443\u0003\u00a8T\u0000\u0442\u0440\u0001\u0000"+
		"\u0000\u0000\u0443\u0446\u0001\u0000\u0000\u0000\u0444\u0442\u0001\u0000"+
		"\u0000\u0000\u0444\u0445\u0001\u0000\u0000\u0000\u0445\u0447\u0001\u0000"+
		"\u0000\u0000\u0446\u0444\u0001\u0000\u0000\u0000\u0447\u0448\u0005<\u0000"+
		"\u0000\u0448\u044d\u0003\u00aaU\u0000\u0449\u044a\u0005N\u0000\u0000\u044a"+
		"\u044c\u0003\u00aaU\u0000\u044b\u0449\u0001\u0000\u0000\u0000\u044c\u044f"+
		"\u0001\u0000\u0000\u0000\u044d\u044b\u0001\u0000\u0000\u0000\u044d\u044e"+
		"\u0001\u0000\u0000\u0000\u044e\u0451\u0001\u0000\u0000\u0000\u044f\u044d"+
		"\u0001\u0000\u0000\u0000\u0450\u0452\u0005N\u0000\u0000\u0451\u0450\u0001"+
		"\u0000\u0000\u0000\u0451\u0452\u0001\u0000\u0000\u0000\u0452\u0453\u0001"+
		"\u0000\u0000\u0000\u0453\u0454\u0005=\u0000\u0000\u0454\u00ad\u0001\u0000"+
		"\u0000\u0000~\u00b1\u00cc\u00d5\u00da\u00de\u00e2\u00e9\u00fb\u00ff\u0109"+
		"\u0111\u0118\u0121\u012d\u012f\u0133\u0136\u013d\u013f\u0143\u014f\u0153"+
		"\u0155\u015c\u0162\u016a\u016e\u0171\u0177\u017e\u0183\u0188\u018b\u0190"+
		"\u01a0\u01a2\u01ab\u01c4\u01c9\u01d1\u01d4\u01d9\u01df\u01e7\u01fb\u01fd"+
		"\u0204\u020c\u0220\u0226\u022e\u0233\u0246\u024e\u0251\u025a\u0262\u0266"+
		"\u0268\u0272\u0279\u027c\u0280\u0288\u0293\u0296\u02a2\u02af\u02b3\u02bf"+
		"\u02c2\u02cc\u02d6\u02e6\u02e9\u02f4\u02f7\u02fa\u030c\u0315\u031c\u0323"+
		"\u032e\u0341\u0344\u0349\u034e\u0351\u035f\u0362\u0365\u0379\u0386\u0389"+
		"\u0395\u0398\u03a4\u03a7\u03af\u03b5\u03b7\u03bd\u03c3\u03c5\u03d3\u03d5"+
		"\u03d9\u03e9\u03ef\u03fb\u03ff\u0403\u0409\u040d\u040f\u0415\u0419\u0420"+
		"\u0425\u042a\u042d\u0434\u043c\u0444\u044d\u0451";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}