package src.AST;

import java.util.List;

public class FunctionDeclerationWithinClass {
    private String identifier;
    private boolean isFunction;
    private TypeOptions typeOptions;
    private BaseFunctionDecleration baseFunctionDecleration;

    public FunctionDeclerationWithinClass() {
        this.isFunction = false;
    }

    public boolean isFunction() {
        return isFunction;
    }

    public void setFunction(boolean isFunction) {
        this.isFunction = isFunction;
    }

    public TypeOptions getTypeOptions() {
        return typeOptions;
    }

    public void setTypeOptions(TypeOptions typeOptions) {
        this.typeOptions = typeOptions;
    }

    public BaseFunctionDecleration getBaseFunctionDecleration() {
        return baseFunctionDecleration;
    }

    public void setBaseFunctionDecleration(BaseFunctionDecleration baseFunctionDecleration) {
        this.baseFunctionDecleration = baseFunctionDecleration;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if (isFunction) {
            sb.append("function ");
        }

        if (typeOptions != null) {
            sb.append(typeOptions).append(" ");
        }

        if (baseFunctionDecleration != null) {
            sb.append(baseFunctionDecleration);
        } else {
            sb.append("undefined base function");
        }

        return sb.toString().trim();
    }




    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (isFunction && baseFunctionDecleration != null) {
            String fnName = (identifier != null) ? identifier : "anonymous";
            String params = "";
            if (baseFunctionDecleration.getFunctionVariables() != null) {
                params = String.join(", ",
                        baseFunctionDecleration.getFunctionVariables().stream()
                                .map(java.lang.Object::toString)
                                .toList());
            }

            String bodyJs = "";
            if (baseFunctionDecleration.getFunctionBody() != null) {
                bodyJs = baseFunctionDecleration.getFunctionBody().generateCode().js;
            }

            code.js += "function " + fnName + "(" + params + ") {\n" + bodyJs + "\n}\n";
        }

        return code;
    }

}
