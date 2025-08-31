package src.AST;

// قاعدة functionDeclaration
public class FunctionDeclaration {
    private String identifier;
    private TypeOptions typeOption;
    private BaseFunctionDecleration baseFunctionDecleration;

    public FunctionDeclaration() {
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public TypeOptions getTypeOption() {
        return typeOption;
    }

    public void setTypeOption(TypeOptions typeOption) {
        this.typeOption = typeOption;
    }

    public BaseFunctionDecleration getBaseFunctionDecleration() {
        return baseFunctionDecleration;
    }

    public void setBaseFunctionDeclaration(BaseFunctionDecleration baseFunctionDecleration) {
        this.baseFunctionDecleration = baseFunctionDecleration;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("function ").append(typeOption.toString());
        if (baseFunctionDecleration != null) {
            sb.append(baseFunctionDecleration);
        }
        sb.append("\n");
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        String fnName = (identifier != null) ? identifier : "anonymous";
        String typeStr = (typeOption != null) ? typeOption.toString() : "";

        String bodyJs = "";
        if(baseFunctionDecleration != null && baseFunctionDecleration.getFunctionBody() != null) {
            bodyJs = baseFunctionDecleration.getFunctionBody().generateCode().js;
        }

        String params = "";
        if(baseFunctionDecleration != null && baseFunctionDecleration.getFunctionVariables() != null) {
            params = String.join(", ", baseFunctionDecleration.getFunctionVariables().stream()
                    .map(java.lang.Object::toString)
                    .toList());
        }

        code.js += "function " + fnName + "(" + params + ") {\n" + bodyJs + "\n}\n";

        return code;
    }



}
