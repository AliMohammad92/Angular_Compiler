package src.AST;

public class HtmlTagData {
    private String key;
    private String value;

    public String getKey () {
        return key;
    }

    public void setKey (String key) {
        this.key = key;
    }

    public String getValue () {
        return value;
    }

    public void setValue (String value) {
        this.value = value;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(key != null) {
            sb.append (key);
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
            code.html += key + "=";
            if (value != null) {
                code.html += value;
            }
        }

        return code;
    }


}
