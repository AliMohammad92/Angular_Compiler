package src.AST;

import java.util.List;

public class ClassValue {
    private String identifier;
    private List<AllValues> allValuesList;

    public ClassValue(String identifier, List<AllValues> allValuesList) {
        this.identifier = identifier;
        this.allValuesList = allValuesList;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<AllValues> getAllValuesList() {
        return allValuesList;
    }

    public void setAllValuesList(List<AllValues> allValuesList) {
        this.allValuesList = allValuesList;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append ("new ").append(identifier).append("(");

        for (int i = 0; i < allValuesList.size(); i++) {
            sb.append(allValuesList.get(i));
            if (i < allValuesList.size() - 1) {
                sb.append(", ");
            }
        }

        sb.append(")");
        return sb.toString();
    }



    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        StringBuilder valuesStr = new StringBuilder();
        if(allValuesList != null && !allValuesList.isEmpty()) {
            for(int i = 0; i < allValuesList.size(); i++) {
                valuesStr.append(allValuesList.get(i).generateCode().js); // نفترض AllValues لديه generateCode
                if(i < allValuesList.size() - 1) valuesStr.append(", ");
            }
        }

        String className = (identifier != null) ? identifier : "AnonymousClass";
        code.js += "new " + className + "(" + valuesStr.toString() + ")";

        return code;
    }

}
