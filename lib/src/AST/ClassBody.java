package src.AST;

import java.util.ArrayList;
import java.util.List;

public class ClassBody {
    private List<VariableDeclerationWithinClass> variableDeclarations = new ArrayList<>();
    private List<FunctionDeclerationWithinClass> functionDeclarations = new ArrayList<>();
    private List<FunctionCall> functionCalls = new ArrayList<>();

    public void addVariableDecleration(VariableDeclerationWithinClass variable) {
        variableDeclarations.add(variable);
    }

    public void addFunctionDecleration(FunctionDeclerationWithinClass function) {
        functionDeclarations.add(function);
    }

    public void addFunctionCall(FunctionCall functionCall) {
        functionCalls.add(functionCall);
    }

    public List<VariableDeclerationWithinClass> getVariableDeclarations() {
        return variableDeclarations;
    }

    public List<FunctionDeclerationWithinClass> getFunctionDeclarations() {
        return functionDeclarations;
    }

    public List<FunctionCall> getFunctionCalls() {
        return functionCalls;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("ClassBody: \n");
        for (VariableDeclerationWithinClass var : variableDeclarations) {
            sb.append("  Variable: ").append(var).append("\n");
        }
        for (FunctionDeclerationWithinClass func : functionDeclarations) {
            sb.append("  Function: ").append(func).append("\n");
        }
        for (FunctionCall call : functionCalls) {
            sb.append("  Call: ").append(call).append("\n");
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        for (VariableDeclerationWithinClass var : variableDeclarations) {
            code.merge(var.generateCode());
        }
        for (FunctionDeclerationWithinClass func : functionDeclarations) {
            code.merge(func.generateCode());
        }

        return code;
    }
}
