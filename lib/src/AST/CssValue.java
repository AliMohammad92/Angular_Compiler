package src.AST;

public class CssValue {
    // Variables for the cssSelector rule
    private String value;

    // Constructor
    public CssValue() {
    }

    // Getters and Setters
    public String getValue () {
        return value;
    }

    public void setValue (String value) {
        this.value = value;
    }
    // toString Method
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(value);
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(value != null && !value.isEmpty()) {
            code.css += value;
        }

        return code;
    }


}
