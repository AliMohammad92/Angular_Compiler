package src.AST;

import java.util.ArrayList;
import java.util.List;

public class AssertionValue {
    private String identifier;
    private TypeOptions typeOptions;
    private boolean as;

    public String getIdentifier () {
        return identifier;
    }

    public void setIdentifier (String identifier) {
        this.identifier = identifier;
    }

    public TypeOptions getTypeOptions () {
        return typeOptions;
    }

    public void setTypeOptions (TypeOptions typeOptions) {
        this.typeOptions = typeOptions;
    }

    public boolean isAs () {
        return as;
    }

    public void setAs (boolean as) {
        this.as = as;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(identifier != null) {
            if(typeOptions != null) {
                if(isAs ()) {
                    sb.append (identifier).append (" as ").append (typeOptions.toString ());
                } else {
                    sb.append('<').append(typeOptions.toString()).append("> ").append(identifier);
                }
            }
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(identifier != null) {
            String typeStr = (typeOptions != null) ? typeOptions.generateCode().js : "";
            if(isAs()) {
                code.js += "(" + identifier + " as " + typeStr + ")";
            } else {
                code.js += "<" + typeStr + "> " + identifier;
            }
        }

        return code;
    }

}
