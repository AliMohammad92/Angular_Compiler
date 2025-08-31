package src.AST;

public class AssignValue {
    private java.lang.Object left;
    private AllValues right;

    public java.lang.Object getLeft () {
        return left;
    }

    public void setLeft (java.lang.Object left) {
        this.left = left;
    }

    public AllValues getRight () {
        return right;
    }

    public void setRight (AllValues right) {
        this.right = right;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(left != null) {
            sb.append (left);
            sb.append (" = ");
            if(right != null) {
                sb.append (right);
                sb.append (";");
            }
        }
        return sb.toString();
    }




    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(left != null) {
            String leftStr = left.toString();
            String rightStr = (right != null) ? right.generateCode().js : "undefined";
            code.js += "let " + leftStr + " = " + rightStr + ";";
        }

        return code;
    }

}
