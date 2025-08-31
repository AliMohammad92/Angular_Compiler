package src.AST;

public class JsonBody {
    private String key;
    private AllValues value;

    public String getKey () {
        return key;
    }

    public void setKey (String key) {
        this.key = key;
    }

    public AllValues getValue () {
        return value;
    }

    public void setValue (AllValues value) {
        this.value = value;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(key != null) {
            sb.append (key);
            sb.append (": ");
            if(value != null) {
                sb.append (value);
            }
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();
          java.lang.Object value = null;
        if (value != null) {
            if (value instanceof HtmlExpressions) {
                code.html += ((HtmlExpressions) value).generateCode().html;
            } else if (value instanceof AllValues) {
                code.js += ((AllValues) value).toString();
            } else {
                code.js += value.toString();
            }
        }

        return code;
    }

}
