package src.AST;

public class OperatorDecleration {
    private Operator operator;
    private boolean brackets;

    public Operator getOperator () {
        return operator;
    }

    public void setOperator (Operator operator) {
        this.operator = operator;
    }

    public boolean isBrackets () {
        return brackets;
    }

    public void setBrackets (boolean brackets) {
        this.brackets = brackets;
    }
    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(operator != null) {
            if(brackets) {
                sb.append ('(');
                sb.append (operator.toString ());
                sb.append (')');
            } else {
                sb.append (operator.toString ());
            }
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (operator != null) {
            GeneratedCode operatorCode = operator.generateCode();

            if (brackets) {
                code.js = "(" + operatorCode.js + ")";
                code.html = "(" + operatorCode.html + ")";
                code.css = "(" + operatorCode.css + ")";
            } else {
                code.js = operatorCode.js;
                code.html = operatorCode.html;
                code.css = operatorCode.css;
            }
        }

        return code;
    }

}
