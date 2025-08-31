package src.AST;

public class InterfaceValue {
    private String identifier;
    private AllValues allValues;
    private ObjectFunction objectFunction;
    private boolean isFunction;

    public InterfaceValue(String identifier, AllValues allValues) {
        this.identifier = identifier;
        this.allValues = allValues;
        this.isFunction = false;
    }

    public InterfaceValue(ObjectFunction objectFunction) {
        this.objectFunction = objectFunction;
        this.isFunction = true;
    }

    public String getIdentifier() {
        return identifier;
    }

    public AllValues getAllValues() {
        return allValues;
    }

    public ObjectFunction getObjectFunction() {
        return objectFunction;
    }

    public boolean isFunction() {
        return isFunction;
    }

    @Override
    public String toString() {
        if (objectFunction != null) return objectFunction.toString();
        else return identifier + ": " + allValues;
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (isFunction && objectFunction != null) {
            code.js += objectFunction.generateCode().js;
        } else if (allValues != null) {
            code.js += identifier + ": " + allValues.toString() + ";\n";
        } else {
            code.js += identifier + ": any;\n";
        }
        return code;
    }


}