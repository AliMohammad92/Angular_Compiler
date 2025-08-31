package src.AST;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FunctionCall {
    private String identifier;
    private List<AllValues> allValues;

    public FunctionCall() {
        this.allValues = new ArrayList<>();
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public List<AllValues> getAllValues() {
        return allValues;
    }

    public void addAllValue(AllValues allValue) {
        this.allValues.add(allValue);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(identifier).append("(");

        for (int i = 0; i < allValues.size(); i++) {
            sb.append(allValues.get(i));
            if (i < allValues.size() - 1) {
                sb.append(", ");
            }
        }

        sb.append(");");
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        String params = allValues.stream()
                .map(v -> v != null ? v.toString() : "undefined")
                .collect(Collectors.joining(", "));

        code.js += identifier + "(" + params + ");\n";

        return code;
    }
}
