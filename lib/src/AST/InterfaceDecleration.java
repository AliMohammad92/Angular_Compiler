package src.AST;

import java.util.ArrayList;
import java.util.List;

public class InterfaceDecleration {
    private String identifier;
    private List<InterfaceObject> interfaceObjects;

    public InterfaceDecleration() {
        this.interfaceObjects = new ArrayList<>();
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<InterfaceObject> getInterfaceObjects() {
        return interfaceObjects;
    }

    public void addInterfaceObject(InterfaceObject interfaceObject) {
        this.interfaceObjects.add(interfaceObject);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("interface ").append(identifier).append(" {\n");
        for (int i = 0; i < interfaceObjects.size(); i++) {
            sb.append("    ").append(interfaceObjects.get(i));
            if (i < interfaceObjects.size() - 1) {
                sb.append(";");
            }
            sb.append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        code.js += "interface " + identifier + " {\n";

        for (InterfaceObject obj : interfaceObjects) {
            if (obj != null) {
                code.js += "    " + obj.generateCode().js;
            }
        }

        code.js += "}\n";

        return code;
    }


}
