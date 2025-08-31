package src.AST;

public class AccessModifiers {
    private String modifier;

    public String getModifier () {
        return modifier;
    }

    public void setModifier (String modifier) {
        this.modifier = modifier;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        sb.append(modifier);
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        code.js += "// Access modifier: " + modifier + "\n";

        return code;
    }

}
