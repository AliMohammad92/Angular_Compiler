package src.AST;

import java.lang.reflect.Type;

public class ArrayOptions {
    private TypeOptions typeOptions;
    private boolean isArray;

    public TypeOptions getTypeOptions () {
        return typeOptions;
    }

    public void setTypeOptions (TypeOptions typeOptions) {
        this.typeOptions = typeOptions;
    }

    public boolean isArray () {
        return isArray;
    }

    public void setArray (boolean array) {
        isArray = array;
    }
    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(typeOptions != null) {
            if (isArray) {
                sb.append ("Array<");
                sb.append (typeOptions.toString ());
                sb.append (">");
            } else {
                sb.append (typeOptions.toString ());
                sb.append ("[]");
            }
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(typeOptions != null) {
            String typeStr = typeOptions.generateCode().js;
            if(isArray) {
                code.js += typeStr + "[]";
            } else {
                code.js += typeStr;
            }
        }

        return code;
    }

}
