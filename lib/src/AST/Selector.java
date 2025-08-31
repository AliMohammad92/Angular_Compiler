package src.AST;

public class Selector {
    private String selector;

    public String getSelector () {
        return selector;
    }

    public void setSelector (String selector) {
        this.selector = selector;
    }
    public String getValue() {
        return getSelector();
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(selector != null) {
            sb.append("selector: ").append(selector);
        }

        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (selector != null) {
            code.css = selector + " {}";
        }

        return code;
    }




}
