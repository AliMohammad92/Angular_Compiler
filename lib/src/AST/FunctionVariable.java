package src.AST;

public class FunctionVariable {
    private String identifier;
    private AllOptions allOptions;
    private AllValues allValues;

    public FunctionVariable() {
    }

    public FunctionVariable(String identifier) {
        this.identifier = identifier;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public AllOptions getAllOptions() {
        return allOptions;
    }

    public void setAllOptions(AllOptions allOptions) {
        this.allOptions = allOptions;
    }

    public AllValues getAllValues() {
        return allValues;
    }

    public void setAllValues(AllValues allValues) {
        this.allValues = allValues;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(identifier);
        if (allOptions != null) {
            sb.append(": ").append(allOptions);
        }
        if (allValues != null) {
            sb.append(" = ").append(allValues);
        }
        return sb.toString();
    }




    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        StringBuilder jsVar = new StringBuilder();
        jsVar.append(identifier != null ? identifier : "undefined");

        if (allValues != null) {
            jsVar.append(" = ").append(allValues.toString());
        }

        jsVar.append(";\n");

        code.js += jsVar.toString();
        return code;
    }

}
