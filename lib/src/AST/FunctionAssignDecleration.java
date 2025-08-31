package src.AST;

public class FunctionAssignDecleration {
    private String variableType; // LET, VAR, CONST
    private String identifier;
    private AllOptions allOptions;
    public ValueFunctionDecleration valueFunctionDecleration;

    public String getVariableType() {
        return variableType;
    }

    public void setVariableType(String variableType) {
        this.variableType = variableType;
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

    public ValueFunctionDecleration getValueFunctionDecleration() {
        return valueFunctionDecleration;
    }

    public void setValueFunctionDecleration(ValueFunctionDecleration valueFunctionDecleration) {
        this.valueFunctionDecleration = valueFunctionDecleration;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(variableType).append(" ").append(identifier);

        if (allOptions != null) {
            sb.append(": ").append(allOptions);
        }

        sb.append(" = ").append(valueFunctionDecleration).append(";");
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        String typeStr = (variableType != null) ? variableType.toLowerCase() : "let";

        String valueStr = (valueFunctionDecleration != null) ? valueFunctionDecleration.generateCode().js : "undefined";

        code.js += typeStr + " " + identifier + " = " + valueStr + ";\n";

        return code;
    }
}
