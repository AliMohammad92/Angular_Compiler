package src.AST;

public class ValueOptions {
    private java.lang.Object value;

    public java.lang.Object getValue() {
        return value;
    }

    public void setValue(java.lang.Object value) {
        this.value = value;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(value != null) {
            sb.append (value);
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (value == null) {
            code.js += "null";
        } else if (value instanceof String s) {
            code.js += "\"" + s + "\"";
        } else if (value instanceof java.util.List list) {
            code.js += "[";
            for (int i = 0; i < list.size(); i++) {
                AllValues av = new AllValues();
                av.setValue(list.get(i));
                code.merge(av.generateCode());
                if (i < list.size() - 1) code.js += ", ";
            }
            code.js += "]";
        } else {
            code.js += value.toString();
        }

        return code;
    }


}
