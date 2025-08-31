package src.AST;

public class AllOptions {
    private java.lang.Object option;
    private String typeName;
    public java.lang.Object getOption () {
        return option;
    }

    public void setOption (java.lang.Object option) {
        this.option = option;
    }


    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }
    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if (option != null) {
            sb.append(option.toString ());
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(option != null) {
            code.js += "// Option: " + option.toString() + "\n";
        }

        if(typeName != null) {
            code.js += "// Type: " + typeName + "\n";
        }

        return code;
    }
}
