package src.AST;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ArrowFunction {
    private List<FunctionVariable> functionVariables; // Using FunctionVariable objects
    private Expression expression;
    private AllValues allValues;
    private AllOptions allOptions;

    public ArrowFunction() {
        this.functionVariables = new ArrayList<>();
    }

    // Getter and Setter for functionVariables
    public List<FunctionVariable> getFunctionVariables() {
        return functionVariables;
    }

    public void setFunctionVariables(List<FunctionVariable> functionVariables) {
        this.functionVariables = functionVariables;
    }

    public void addFunctionVariable(FunctionVariable functionVariable) {
        this.functionVariables.add(functionVariable);
    }

    // Getter and Setter for expression
    public Expression getExpression() {
        return expression;
    }

    public void setExpression(Expression expression) {
        this.expression = expression;
    }

    // Getter and Setter for allValues
    public AllValues getAllValues() {
        return allValues;
    }

    public void setAllValues(AllValues allValues) {
        this.allValues = allValues;
    }

    // Getter and Setter for allOptions
    public AllOptions getAllOptions() {
        return allOptions;
    }

    public void setAllOptions(AllOptions allOptions) {
        this.allOptions = allOptions;
    }

    @Override
    public String toString() {
        String params = functionVariables.stream()
                .map(FunctionVariable::toString)
                .collect(Collectors.joining(", "));

        String returnType = allOptions != null ? ": " + allOptions.toString() : "";

        String body = "";
        if (allValues != null) {
            body = allValues.toString();
        } else if (expression != null) {
            body = expression.toString();
        }

        return "(" + params + ")" + returnType + " => " + body;
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        String params = functionVariables.stream()
                .map(FunctionVariable::generateCode)
                .map(g -> g.js)
                .collect(Collectors.joining(", "));

        String body = "";
        if(allValues != null) {
            body = allValues.generateCode().js;
        } else if(expression != null) {
            body = expression.generateCode().js;
        }

        code.js += "(" + params + ") => " + body;

        return code;
    }

}
