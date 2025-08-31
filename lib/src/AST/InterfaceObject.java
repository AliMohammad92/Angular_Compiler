package src.AST;

public class InterfaceObject {
    private String identifier;
    private TypeOptions typeOptions;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public TypeOptions getTypeOptions() {
        return typeOptions;
    }

    public void setTypeOptions(TypeOptions typeOptions) {
        this.typeOptions = typeOptions;
    }

    @Override
    public String toString() {
        return identifier + ": " + typeOptions;
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (identifier != null) {
            code.js += identifier;
        }

        if (typeOptions != null) {
            code.js += ": " + typeOptions.toString();
        } else {
            code.js += ": any";
        }

        code.js += ";\n";

        return code;
    }


}
