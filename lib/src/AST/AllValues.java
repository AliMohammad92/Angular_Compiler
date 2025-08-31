package src.AST;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AllValues {
    private java.lang.Object value;

    public java.lang.Object getValue() {
        return value;
    }

    public void setValue(java.lang.Object value) {
        this.value = value;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (value != null) {
            sb.append(value.toString());
        }
        return sb.toString();
    }


    private String indent(int level) {
        return "    ".repeat(level);
    }



    public GeneratedCode generateCode() {
        return generateCode(0);
    }

    public GeneratedCode generateCode(int level) {
        GeneratedCode code = new GeneratedCode();

        if (value == null) {
            code.js += "null";
        }
        else if (value instanceof String s) {
            code.js += "\"" + s + "\"";
        }
        else if (value instanceof Number || value instanceof Boolean) {
            code.js += value.toString();
        }
        else if (value instanceof ArrayValues arrayValues) {
            code.js += "[\n";
            List<AllValues> items = arrayValues.getValues();
            for (int i = 0; i < items.size(); i++) {
                GeneratedCode gen = items.get(i).generateCode(level + 1);
                code.js += indent(level + 1) + gen.js.replaceAll("\n", "\n" + indent(level + 1));
                if (i < items.size() - 1) code.js += ",";
                code.js += "\n";
            }
            code.js += indent(level) + "]";
        }
        else if (value instanceof List<?> list) {
            code.js += "[\n";
            for (int i = 0; i < list.size(); i++) {
                AllValues av = new AllValues();
                av.setValue(list.get(i));
                GeneratedCode gen = av.generateCode(level + 1);
                code.js += indent(level + 1) + gen.js.replaceAll("\n", "\n" + indent(level + 1));
                if (i < list.size() - 1) code.js += ",";
                code.js += "\n";
            }
            code.js += indent(level) + "]";
        }
        else if (value instanceof Map<?, ?> map) {
            code.js += "{\n";
            int count = 0;
            for (java.lang.Object keyObj : map.keySet()) {
                String key = keyObj.toString();
                java.lang.Object rawVal = map.get(keyObj);
                AllValues val;
                if (rawVal instanceof AllValues) val = (AllValues) rawVal;
                else {
                    val = new AllValues();
                    val.setValue(rawVal);
                }
                GeneratedCode gen = val.generateCode(level + 1);
                code.js += indent(level + 1) + key + ": " + gen.js.replaceAll("\n", "\n" + indent(level + 1));
                if (++count < map.size()) code.js += ",";
                code.js += "\n";
            }
            code.js += indent(level) + "}";
        }
        else if (value instanceof Json json) {
            code.js += "{\n";
            List<JsonBody> bodies = json.getJsonsBodies();
            for (int i = 0; i < bodies.size(); i++) {
                JsonBody body = bodies.get(i);
                if (body != null) {
                    String key = body.getKey();
                    AllValues val = new AllValues();
                    val.setValue(body.getValue());
                    GeneratedCode gen = val.generateCode(level + 1);
                    code.js += indent(level + 1) + key + ": " + gen.js.replaceAll("\n", "\n" + indent(level + 1));
                    if (i < bodies.size() - 1) code.js += ",";
                    code.js += "\n";
                }
            }
            code.js += indent(level) + "}";
        }
        else {
            code.js += "\"" + value.toString() + "\"";
        }

        return code;
    }

}



