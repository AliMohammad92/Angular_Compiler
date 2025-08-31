package src.AST;

public class ConstDecleration {
    private String name;
    private AllOptions type;
    private AllValues value;

    public String getName () {
        return name;
    }

    public void setName (String name) {
        this.name = name;
    }

    public AllOptions getType () {
        return type;
    }

    public void setType (AllOptions type) {
        this.type = type;
    }

    public AllValues getValue () {
        return value;
    }

    public void setValue (AllValues value) {
        this.value = value;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();

        if (name != null) {
            sb.append("const ").append(name);
        }

        if (type != null) {
            sb.append(" :").append(type.toString ());
        }

        if (value != null) {
            sb.append(" =" ).append(value.toString ());
            sb.append(";");
        }

        return sb.toString();
    }



    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(name != null) {
            String val = (value != null) ? value.generateCode().js : "undefined";
            code.js += "const " + name + " = " + val + ";\n";
        }

        return code;
    }

}
