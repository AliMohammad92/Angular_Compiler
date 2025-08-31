package src.AST;

public class CssKey {
    private String name; // Represents the main cssKey

    public CssKey() {
    }

    public String getName () {
        return name;
    }

    public void setName (String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(name != null && !name.isEmpty()) {
            code.css += name;
        }

        return code;
    }
}
