package src.AST;

public class ReturnDecleration {
    private java.lang.Object statement;

    public java.lang.Object getStatement () {
        return statement;
    }

    public void setStatement (java.lang.Object statement) {
        this.statement = statement;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(statement != null) {
            sb.append ("return ");
            sb.append (statement.toString ());
            sb.append (";");
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (statement != null) {
            if (statement instanceof ReturnDecleration) {
                code = ((ReturnDecleration) statement).generateCode();
            } else if (statement instanceof HtmlExpressions) {
                code.html = "return " + ((HtmlExpressions) statement).generateCode().html + ";";
            } else {
                String stmtStr = statement.toString();
                code.js = "return " + stmtStr + ";";
                code.html = "return " + stmtStr + ";";
                code.css = "return " + stmtStr + ";";
            }
        }

        return code;
    }




}
