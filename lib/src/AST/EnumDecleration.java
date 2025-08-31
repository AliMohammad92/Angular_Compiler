package src.AST;

import java.util.ArrayList;
import java.util.List;

public class EnumDecleration {
    private String identifier;
    private List<EnumVariable> enumVariables;

    public EnumDecleration() {
        this.enumVariables = new ArrayList<>();
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<EnumVariable> getEnumVariables() {
        return enumVariables;
    }

    public void addEnumVariable(EnumVariable enumVariable) {
        this.enumVariables.add(enumVariable);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("enum ").append(identifier).append(" {\n");
        for (int i = 0; i < enumVariables.size(); i++) {
            sb.append("    ").append(enumVariables.get(i));
            if (i < enumVariables.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }


    public String codeGenerate() {
        StringBuilder sb = new StringBuilder();
        sb.append("enum ").append(identifier).append(" {\n");
        for (int i = 0; i < enumVariables.size(); i++) {
            EnumVariable var = enumVariables.get(i);
            sb.append("    ");
            if (var != null) {
                sb.append(var.codeGenerate());
            }
            if (i < enumVariables.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

}
