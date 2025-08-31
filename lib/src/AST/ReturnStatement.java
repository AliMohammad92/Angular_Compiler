package src.AST;

public class ReturnStatement {
    private Expression expression;

    public Expression getExpression () {
        return expression;
    }

    public void setExpression (Expression expression) {
        this.expression = expression;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(expression != null) {
            sb.append ("return ");
            sb.append (expression.toString ());
            sb.append (";");
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (expression != null) {
            if (expression.getExpression() instanceof HtmlExpressions) {
                HtmlExpressions htmlExpr = (HtmlExpressions) expression.getExpression();
                code.html = "return " + htmlExpr.generateCode().html + ";";
                code.js = "return " + htmlExpr.generateCode().js + ";";
                code.css = "return " + htmlExpr.generateCode().css + ";";
            } else {
                String exprStr = expression.toString();
                code.html = "return " + exprStr + ";";
                code.js = "return " + exprStr + ";";
                code.css = "return " + exprStr + ";";
            }
        }

        return code;
    }






}
