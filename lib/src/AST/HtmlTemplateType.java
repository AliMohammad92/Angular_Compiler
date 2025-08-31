package src.AST;

public class HtmlTemplateType {
    private java.lang.Object key;
    private Expression value;

    private boolean brackets;

    public java.lang.Object getKey () {
        return key;
    }

    public void setKey (java.lang.Object key) {
        this.key = key;
    }

    public Expression getValue () {
        return value;
    }

    public void setValue (Expression value) {
        this.value = value;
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
        if(key != null) {
            if(brackets) {
                sb.append ("(");
                sb.append (key);
                sb.append (")");
            } else {
                sb.append (key);
            }
            sb.append ("=");
            if(value != null) {
                sb.append (value);
            }
        }
        return sb.toString();
    }
    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (key != null) {
            if (brackets) {
                code.html += "(" + key.toString() + ")";
            } else {
                code.html += key.toString();
            }

            code.html += "=";

            if (value != null) {
                code.html += value.toString();
            }
        }

        return code;
    }


}
