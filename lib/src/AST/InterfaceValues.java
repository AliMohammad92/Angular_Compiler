package src.AST;

import java.util.ArrayList;
import java.util.List;

public class InterfaceValues {
    private List<InterfaceValue> interfaceValues;

    public InterfaceValues() {
        this.interfaceValues = new ArrayList<>();
    }

    public List<InterfaceValue> getInterfaceValues() {
        return interfaceValues;
    }

    public void addInterfaceValue(InterfaceValue interfaceValue) {
        this.interfaceValues.add(interfaceValue);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i = 0; i < interfaceValues.size(); i++) {
            sb.append(interfaceValues.get(i));
            if (i < interfaceValues.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        for (InterfaceValue value : interfaceValues) {
            if (value != null) {
                GeneratedCode valueCode = value.generateCode();
                code.js += valueCode.js;
                code.html += valueCode.html;
                code.css += valueCode.css;
            }
        }

        return code;
    }


}
