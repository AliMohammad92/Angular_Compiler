package src.AST;

import java.util.ArrayList;
import java.util.List;

public class ClassDecleration {
    private String identifier;
    private String extendsIdentifier;
    private List<ClassBody> properties;
    private ClassBody classBody;

    public ClassBody getClassBody() {
        return classBody;
    }

    public void setClassBody(ClassBody classBody) {
        this.classBody = classBody;
    }

    public ClassDecleration() {
        this.properties = new ArrayList<>();
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getExtendsIdentifier() {
        return extendsIdentifier;
    }

    public void setExtendsIdentifier(String extendsIdentifier) {
        this.extendsIdentifier = extendsIdentifier;
    }

    public List<ClassBody> getProperties() {
        return properties;
    }

    public void addProperty(ClassBody property) {
        this.properties.add(property);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ").append(identifier);
        if (extendsIdentifier != null && !extendsIdentifier.isEmpty()) {
            sb.append(" extends ").append(extendsIdentifier);
        }
        sb.append(" {\n");

        for (ClassBody body : properties) {
            if (body != null) {
                String[] lines = body.toString().split("\n");
                for (String line : lines) {
                    sb.append("\t").append(line).append("\n");
                }
            }
        }

        sb.append("}\n");
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();


        for (ClassBody body : properties) {
            if (body != null) {
                code.merge(body.generateCode());
                code.js += "\n";
            }
        }
        return code;
    }


}