package src.AST;

public class ClassObjectDecleration {
    private String declarationType;
    private String identifier;
    private ClassValue classValue;

    public String getDeclarationType() {
        return declarationType;
    }

    public void setDeclarationType(String declarationType) {
        this.declarationType = declarationType;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public ClassValue getClassValue() {
        return classValue;
    }

    public void setClassValue(ClassValue classValue) {
        this.classValue = classValue;
    }

    @Override
    public String toString() {
        return declarationType + " " + identifier + " = " + classValue + ";";
    }



    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        String declType = (declarationType != null) ? declarationType : "let";
        String objName = (identifier != null) ? identifier : "anonymousObj";

        String objValue = (classValue != null) ? classValue.generateCode().js : "{}";

        code.js += declType + " " + objName + " = " + objValue + ";";

        return code;
    }

}