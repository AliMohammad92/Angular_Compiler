package src.AST;

import java.util.ArrayList;
import java.util.List;

public class CssSelector {
    private CssKey name; // Represents the main cssKey

    public CssSelector() {
    }

    public CssKey getName () {

        return name;
    }

    public void setName (CssKey name) {
        this.name = name;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name.toString ());
        return sb.toString();
    }



    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(name != null) {
            code.css += name.generateCode().css;
        }

        return code;
    }

}
