package src.AST;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Css {
    private List<CssSelector> selectors;
    private List<CssKeyValue> keysAndValues;

    // Constructor

    public Css () {
        this.selectors = new ArrayList<> ();
        this.keysAndValues = new ArrayList<> ();
    }

    // Getters and Setters

    public List<CssSelector> getSelectors () {
        return selectors;
    }

    public void setSelectors (List<CssSelector> selectors) {
        this.selectors = selectors;
    }

    public List<CssKeyValue> getKeysAndValues () {
        return keysAndValues;
    }

    public void setKeysAndValues (List<CssKeyValue> keysAndValues) {
        this.keysAndValues = keysAndValues;
    }

    // toString Method
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        List<String> trimmedSelectors = new ArrayList<>();
        for (CssSelector selector : selectors) {
            trimmedSelectors.add(selector.toString ());
        }
        sb.append(String.join(", ", trimmedSelectors));

        sb.append(" {\n");

        List<String> trimmedKeysAndValues = new ArrayList<>();
        for (CssKeyValue keyValue : keysAndValues) {
            trimmedKeysAndValues.add(keyValue.toString ());
        }
//        sb.append(String.join(";\n", trimmedKeysAndValues));

        String result = trimmedKeysAndValues.stream()
                .map(s -> "\t" + s)
                .collect(Collectors.joining(";\n"));

        sb.append(result);
        sb.append("\n}");

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(selectors != null && !selectors.isEmpty() && keysAndValues != null && !keysAndValues.isEmpty()) {
            String selectorStr = selectors.stream()
                    .map(CssSelector::toString)
                    .collect(Collectors.joining(", "));

            String bodyStr = keysAndValues.stream()
                    .map(CssKeyValue::toString)
                    .map(s -> "\t" + s + ";")
                    .collect(Collectors.joining("\n"));

            code.css += selectorStr + " {\n" + bodyStr + "\n}\n";
        }

        return code;
    }

}
