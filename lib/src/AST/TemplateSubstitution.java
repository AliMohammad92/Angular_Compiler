package src.AST;

public class TemplateSubstitution {
    private Expression expression;

    public Expression getExpression () {
        return expression;
    }

    public void setExpression (Expression expression) {
        this.expression = expression;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(expression != null) {
            sb.append("${").append(expression.toString()).append('}');
        }

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (expression != null) {
            code.html = expression.toString();
        }

        return code;
    }





}
