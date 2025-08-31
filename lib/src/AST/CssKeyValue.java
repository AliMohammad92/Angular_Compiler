package src.AST;

import java.util.ArrayList;
import java.util.List;

public class CssKeyValue {
    private CssKey key; // Represents the main cssKey
    private List<CssValue> values;

    public CssKeyValue () {
        this.values = new ArrayList<>();
    }

    public CssKey getKey () {
        return key;
    }

    public void setKey (CssKey key) {
        this.key = key;
    }

    public List<CssValue> getValues () {
        return values;
    }

    public void setValues (List<CssValue> values) {
        this.values = values;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append (key.toString ()).append(": ");
        List<String> trimmedValues = new ArrayList<>();
        for (CssValue value : values) {
            trimmedValues.add(value.toString ());
        }
        sb.append(String.join(" ", trimmedValues));
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(key != null && values != null && !values.isEmpty()) {
            String keyStr = key.generateCode().css; // CSS key
            String valueStr = values.stream()
                    .map(v -> v.generateCode().css)
                    .reduce((a, b) -> a + " " + b)
                    .orElse("");
            code.css += keyStr + ": " + valueStr + ";";
        }

        return code;
    }


}
