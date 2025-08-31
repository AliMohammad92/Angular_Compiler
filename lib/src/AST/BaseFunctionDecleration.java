package src.AST;

import java.util.ArrayList;
import java.util.List;

public class BaseFunctionDecleration {
    private String identifier;
    private List<AccessModifiers> accessModifiers;
    private List<FunctionVariable> functionVariables;
    private AllOptions allOptions;
    private FunctionBody functionBody;

    public BaseFunctionDecleration() {
        this.accessModifiers = new ArrayList<>();
        this.functionVariables = new ArrayList<>();
    }


    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
    public List<AccessModifiers> getAccessModifiers() {
        return accessModifiers;
    }

    public void addAccessModifier(AccessModifiers accessModifier) {
        this.accessModifiers.add(accessModifier);
    }

    public List<FunctionVariable> getFunctionVariables() {
        return functionVariables;
    }

    public void addFunctionVariable(FunctionVariable functionVariable) {
        this.functionVariables.add(functionVariable);
    }

    public AllOptions getAllOptions() {
        return allOptions;
    }

    public void setAllOptions(AllOptions allOptions) {
        this.allOptions = allOptions;
    }

    public FunctionBody getFunctionBody() {
        return functionBody;
    }

    public void setFunctionBody(FunctionBody functionBody) {
        this.functionBody = functionBody;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("(");
        for (int i = 0; i < functionVariables.size(); i++) {
            if (i < accessModifiers.size() && accessModifiers.get(i) != null) {
                sb.append(accessModifiers.get(i).toString()).append(" ");
            }
            sb.append(functionVariables.get(i).toString());

            if (i < functionVariables.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");

        if (allOptions != null) {
            sb.append(": ").append(allOptions.toString());
        }

        sb.append(" {\n");
        if (functionBody != null) {
            sb.append ("\t").append(functionBody.toString());
        }
        sb.append("\n}");

        return sb.toString();
    }



    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        String params = "";
        for(int i = 0; i < functionVariables.size(); i++) {
            String param = functionVariables.get(i).generateCode().js; // نفترض FunctionVariable لديه generateCode
            if(i < accessModifiers.size() && accessModifiers.get(i) != null) {
                param = "// " + accessModifiers.get(i).getModifier() + "\n" + param;
            }
            if(i > 0) params += ", ";
            params += param;
        }

        String body = (functionBody != null) ? functionBody.generateCode().js : "";

        String funcName = (identifier != null) ? identifier : "anonymousFunc";
        code.js += "function " + funcName + "(" + params + ") {\n" + body + "\n}";

        return code;
    }

}
