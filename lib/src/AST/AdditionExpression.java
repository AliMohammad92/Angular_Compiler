package src.AST;

public class AdditionExpression {
    private java.lang.Object leftOperand;
    private String operator;
    private Expression rightOperand;

    public java.lang.Object getLeftOperand () {
        return leftOperand;
    }

    public void setLeftOperand (java.lang.Object leftOperand) {
        this.leftOperand = leftOperand;
    }

    public String getOperator () {
        return operator;
    }

    public void setOperator (String operator) {
        this.operator = operator;
    }

    public Expression getRightOperand () {
        return rightOperand;
    }

    public void setRightOperand (Expression rightOperand) {
        this.rightOperand = rightOperand;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if (leftOperand != null) sb.append(leftOperand.toString());
        if (operator != null) sb.append(" ").append(operator).append(" ");
        if (rightOperand != null) sb.append(rightOperand.toString());
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        String left = (leftOperand != null) ? leftOperand.toString() : "";
        String right = (rightOperand != null) ? rightOperand.toString() : "";
        String op = (operator != null) ? operator : "";

        code.js += "(" + left + " " + op + " " + right + ")";
        return code;
    }

}
