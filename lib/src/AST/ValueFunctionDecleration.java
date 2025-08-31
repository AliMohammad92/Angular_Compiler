package src.AST;

public class ValueFunctionDecleration {
    private BaseFunctionDecleration baseFunctionDecleration;

    public BaseFunctionDecleration getBaseFunctionDecleration() {
        return baseFunctionDecleration;
    }

    public void setBaseFunctionDecleration(BaseFunctionDecleration baseFunctionDecleration) {
        this.baseFunctionDecleration = baseFunctionDecleration;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("function ").append(baseFunctionDecleration);
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (baseFunctionDecleration != null) {
            code.js = "function " + baseFunctionDecleration.toString();
        }

        return code;
    }




}
