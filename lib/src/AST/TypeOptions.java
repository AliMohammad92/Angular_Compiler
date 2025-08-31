package src.AST;

import java.util.ArrayList;
import java.util.List;

public class TypeOptions {
    private String type;

    public String getType () {
        return type;
    }

    public void setType (String type) {
        this.type = type;
    }
    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if (type != null) {
            sb.append(type);
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (type != null) {
            code.js = type;
        }

        return code;
    }



}


