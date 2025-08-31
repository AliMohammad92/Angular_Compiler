parser grammar AngularParser;

options { tokenVocab = AngularLexer; }

instruction:
      statement* EOF
;

statement
    : constDecleration
    | variableDecleration
    | enumDecleration
    | functionDecleration
    | assignValue
    | functionAssignDecleration
    | returnDecleration
    | objectFunction SEMI
    | interfaceDecleration
    | classDecleration
    | classObjectDecleration
    | functionCall
    | moduleDecleration
    | importModule
    | component
    | service
    | ifStatement
    | forLoop
    | whileLoop
    | switchStatement
     ;


// ----------------------------------

ifStatement: IF LPAREN expression RPAREN block (ELSE block)? ;
forLoop: FOR LPAREN forInit? SEMI expression? SEMI forUpdate? RPAREN block ;
forInit: variableDecleration  | assignValue ;
forUpdate: expression ;
whileLoop: WHILE LPAREN expression RPAREN block ;
switchStatement: SWITCH LPAREN expression RPAREN LBRACE switchCase* switchDefault? RBRACE ;
switchCase: CASE expression COLON statement* ;
switchDefault: DEFAULT COLON statement*  ;
block: LBRACE statement* RBRACE ;

// ----------------------------------
constDecleration: CONST IDENTIFIER (COLON allOptions)? ASSIGN allValues SEMI;
variableDecleration: (LET | VAR) IDENTIFIER (COLON allOptions (VBAR NULL)?)? (ASSIGN allValues)? SEMI?;
variableDeclerationWithinClass: IDENTIFIER (COLON allOptions (VBAR NULL)?)? (ASSIGN allValues)? SEMI;
// ----------------------------------

enumDecleration: ENUM IDENTIFIER LBRACE (enumVariable (COMMA enumVariable)* COMMA?)? RBRACE;
enumVariable: typeOptions (ASSIGN (STRING | NUMBER | IDENTIFIER))?;
// ----------------------------------

functionAssignDecleration: (LET | VAR | CONST) IDENTIFIER (COLON allOptions)? ASSIGN valueFunctionDecleration;
functionVariable: IDENTIFIER (COLON allOptions)? (ASSIGN allValues)?;
functionDecleration: FUNCTION? typeOptions  baseFunctionDecleration;
functionDeclerationWithinClass
    :typeOptions? IDENTIFIER baseFunctionDecleration;
baseFunctionDecleration
    : LPAREN (accessModifiers? functionVariable (COMMA accessModifiers? functionVariable)*)? RPAREN
      (COLON allOptions)?
      LBRACE functionBody RBRACE;
functionBody:
    ( constDecleration
    | variableDecleration
    | enumDecleration
    | assignValue
    | functionAssignDecleration
    | returnStatement
    | objectFunction SEMI
    | functionCall
    )*
;

// ----------------------------------

routeDefinition: '{' routeProperty (',' routeProperty)* '}';

routeProperty
    : PATH COLON STRING
    | COMPONENTR COLON IDENTIFIER
    | REDIRECTTO COLON STRING
    | PATHMATCH COLON STRING
    | CHILDREN COLON LBRACK routeDefinition (COMMA routeDefinition)* RBRACK
    ;

// ----------------------------------


arrowFunction: LPAREN (functionVariable (COMMA functionVariable)*)? RPAREN (COLON allOptions)? ASSIGN GT (allValues | expression);
valueFunctionDecleration:FUNCTION baseFunctionDecleration;
returnDecleration: RETURN (allValues | operatorDecleration) SEMI;
logicOperations: LT | GT | EQ | STRICT_EQ | NEQ | STRICT_NEQ;
arithmeticDecleration: PLUS | MINUS | MUL | SLASH | MOD;
symbols: LPAREN | RPAREN | LBRACK | RBRACK | SEMI | COLON | COMMA | DOT | QUESTION | AT;
operator: allValues logicOperations allValues | allValues (arithmeticDecleration allValues)+;
operatorDecleration: LPAREN operator RPAREN | operator;
// ----------------------------------

interfaceDecleration: INTERFACE IDENTIFIER LBRACE interfaceObject* RBRACE;
interfaceObject: IDENTIFIER COLON typeOptions SEMI;
// ----------------------------------

classObjectDecleration: (LET | VAR | CONST) IDENTIFIER ASSIGN classValue SEMI;
classDecleration: CLASS IDENTIFIER (EXTENDS IDENTIFIER)? LBRACE classBody* RBRACE;
classBody
    : variableDeclerationWithinClass
    | functionDeclerationWithinClass
    | functionCall
;

// ----------------------------------


moduleDecleration: EXPORT (classDecleration | interfaceDecleration);
importModule: IMPORT LBRACE IDENTIFIER RBRACE FROM STRING SEMI;
// ----------------------------------

arrayOptions: typeOptions LBRACK RBRACK | ARRAY LT typeOptions GT;
tupleOptions: LBRACK (typeOptions (COMMA typeOptions)*)? RBRACK;
typeOptions: NUMBER_DT | STRING_DT | BOOLEAN_DT | IDENTIFIER;
allOptions: typeOptions | tupleOptions | arrayOptions;

arrayValues: LBRACK (allValues (COMMA allValues)* COMMA?)? RBRACK;
valueOptions: STRING | NUMBER | BOOLEAN | IDENTIFIER;
// ----------------------------------


object: ((IDENTIFIER | assertionValue | THIS | SUPER) | LPAREN (IDENTIFIER | assertionValue | THIS | SUPER) RPAREN);
objectValue: ((THIS | SUPER) DOT)? object DOT IDENTIFIER;
objectFunction: ((THIS | SUPER) DOT)? object DOT IDENTIFIER LPAREN ((allValues) (COMMA allValues)*)? RPAREN;
// ----------------------------------

assertionValue: IDENTIFIER AS typeOptions | LT typeOptions GT IDENTIFIER;

allValues
        : routeDefinition
        | json
        | valueOptions
        | objectValue
        | objectFunction
        | arrayValues
        | assertionValue
        | arrowFunction
        | interfaceValues
        | expression
        | NULL;

assignValue: (IDENTIFIER | objectValue) ASSIGN allValues SEMI;
interfaceValues: LBRACE (interfaceValue (COMMA interfaceValue)*)? RBRACE;
interfaceValue: IDENTIFIER COLON allValues | objectFunction SEMI;
classValue: NEW IDENTIFIER LPAREN (allValues (COMMA allValues)*) RPAREN;
returnStatement: RETURN expression SEMI;

// ----------------------------------

functionCall: (IDENTIFIER | SUPER) LPAREN (allValues (COMMA allValues)*)? RPAREN SEMI;

json: LBRACE (jsonBody (COMMA jsonBody)*)? COMMA? RBRACE;
jsonBody: IDENTIFIER COLON allValues;

// ----------------------------------

expression
    : stringLiteral
    | STRING
    | IDENTIFIER
    | additionExpression
    | LPAREN expression RPAREN
    | objectValue
    | arrayValues
    ;

additionExpression
    : STRING PLUS expression
    | IDENTIFIER PLUS expression
    | additionExpression PLUS expression
    ;

stringLiteral: LITERAL literalExpression* LITERAL;
literalExpression: templateSubstitution | IDENTIFIER | arithmeticDecleration | logicOperations | symbols | NUMBER;
templateSubstitution: SDOLLAR LBRACE expression RBRACE;

// Access Modifiers

accessModifiers: PUBLIC | PRIVATE | PROTECTED;

// ----------------------------------
// Angular Component / Template / CSS

component: COMPONENT LPAREN LBRACE selector COMMA (componentBody (COMMA componentBody)*)? COMMA (templateUrl | template) COMMA (styleUrls | styles) COMMA? RBRACE RPAREN ;
componentBody: IDENTIFIER COLON ((STRING | IDENTIFIER | BOOLEAN) | (LBRACK ((STRING | IDENTIFIER | BOOLEAN) (COMMA (STRING | IDENTIFIER | BOOLEAN))*)? RBRACK)) ;
selector: SELECTOR COLON STRING;
template: TEMPLATE COLON LITERAL html LITERAL;
templateUrl: TEMPLATEURL COLON STRING;
style: LITERAL css* LITERAL ;
styles: STYLES COLON LBRACK (style (COMMA style)*)? RBRACK ;
styleUrls: STYLEURLS COLON LBRACK (STRING (COMMA STRING)*)? RBRACK ;

service: INJECTABLE LPAREN LBRACE (componentBody (COMMA componentBody)*)? RBRACE RPAREN ;


// ----------------------------------
// HTML Rules

html: htmlElement* ;
htmlElement: htmlTag (htmlElement | htmlExpressions)* closingHtmlTag  | selfClosingTag ;
htmlTag: LT IDENTIFIER (htmlTemplateType | htmlTagData)* GT ;
closingHtmlTag: LT SLASH IDENTIFIER GT ;
selfClosingTag: LT IDENTIFIER (htmlTemplateType | htmlTagData)* SLASH? GT ;
htmlTemplateType: NG_IF ASSIGN expression
                 | NG_FOR ASSIGN expression
                 | LPAREN expression RPAREN ASSIGN expression ;

htmlDataBinding: DATA_BINDING_START expression* DATA_BINDING_END ;
htmlTagData: (PROPERTY_BINDING | IDENTIFIER | CLASS) ASSIGN STRING ;

htmlExpressions
    : ARABIC COLON?
    | IDENTIFIER COLON?
    | NUMBER COLON?
    | LPAREN htmlExpressions RPAREN COLON?
    | htmlExpressions PLUS htmlExpressions COLON?
    | htmlDataBinding COLON?               ;

// ----
// ----------------------------------
// CSS Rules

cssKey: IDENTIFIER (MINUS | IDENTIFIER | NUMBER | TYPE)* ;
cssValue
    : NUMBER (IDENTIFIER | MOD)?
    | IDENTIFIER
    | HASHTAG (IDENTIFIER | NUMBER)         ;
    cssSelector: (DOT | HASHTAG)? cssKey (COLON cssKey)* ;
cssKeyValue: cssKey COLON cssValue* ;
css: cssSelector (COMMA cssSelector)* LBRACE (cssKeyValue (SEMI cssKeyValue)* SEMI?) RBRACE ;
// ----------------------------------
// ----------------------------------
