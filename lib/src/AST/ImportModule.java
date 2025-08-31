package src.AST;

public class ImportModule {
    private String identifier;
    private String string;

    public String getIdentifier () {
        return identifier;
    }

    public void setIdentifier (String identifier) {
        this.identifier = identifier;
    }

    public String getString () {
        return string;
    }

    public void setString (String string) {
        this.string = string;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(identifier != null) {
            if(string != null) {
                sb.append("import { ").append(identifier).append(" } from ").append(string).append (';');
            }
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

//        if (identifier != null && string != null) {
//            code.js += "import { " + identifier + " } from " + string + ";";
//        }

        return code;
    }


}
