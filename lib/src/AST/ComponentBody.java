package src.AST;

import java.util.ArrayList;
import java.util.List;

public class ComponentBody {
    private String name;
    private List<String> values = new ArrayList<> ();

    public String getName () {
        return name;
    }

    public void setName (String name) {
        this.name = name;
    }

    public List<String> getValues () {
        return values;
    }

    public void setValues (List<String> values) {
        this.values = values;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if(name != null) {
            sb.append(name).append(": ");

            List<String> trimmedValues = new ArrayList<>();
            for (java.lang.Object value : values) {
                if(value != null) {
                    trimmedValues.add(value.toString ());
                }
            }

            if(name.equals ("imports")) {
                sb.append ('[').append(String.join(", ", trimmedValues)).append (']');
            } else {
                if(values.size () > 1) {
                    sb.append ('[').append(String.join(", ", trimmedValues)).append (']');
                } else {
                    sb.append(String.join(", ", trimmedValues));
                }
            }
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (name != null) {
            if (name.equals("imports")) {
                code.js += "const " + name + " = [" + String.join(", ", values) + "];\n";
            }
            else if (name.equals("event-binding")) {
                if (values.size() == 2) {
                    String className = values.get(0);
                    String handler = values.get(1);
                    code.js +=
                            "const items = document.getElementsByClassName(\"" + className + "\");\n" +
                                    "for (let i = 0; i < items.length; i++) {\n" +
                                    "  items[i].addEventListener(\"click\", () => " + handler + "(/* params */));\n" +
                                    "}\n";
                }
            }
            else {
                if (values.size() > 1) {
                    code.js += "const " + name + " = [" + String.join(", ", values) + "];\n";
                } else if (values.size() == 1) {
                    code.js += "const " + name + " = " + values.get(0) + ";\n";
                }
            }
        }

        return code;
    }

}
