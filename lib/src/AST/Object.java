package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Object {
    private java.lang.Object objectName;
    private boolean brackets = false;

    public java.lang.Object getObjectName () {
        return objectName;
    }

    public void setObjectName (java.lang.Object objectName) {
        this.objectName = objectName;
    }

    public boolean isBrackets () {
        return brackets;
    }

    public void setBrackets (boolean brackets) {
        this.brackets = brackets;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(objectName != null) {
            if(isBrackets()) {
                sb.append('(').append(objectName.toString()).append(')');
            } else {
                sb.append (objectName.toString());
            }
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (objectName != null) {
            if (objectName instanceof HtmlExpressions) {
                code.html += ((HtmlExpressions) objectName).generateCode().html;
            } else if (objectName instanceof AllValues) {
                code.js += ((AllValues) objectName).toString();
            } else if (objectName instanceof Object) {
                code.js += ((Object) objectName).generateCode().js;
            } else {
                code.js += objectName.toString();
            }

            if (brackets) {
                code.js = "(" + code.js + ")";
            }
        }

        return code;
    }

}
