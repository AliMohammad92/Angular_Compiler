package src.AST;

import java.util.Map;
import java.util.Objects;

public class    VariableDeclaration {
    private String scope;
    private String name;
    private AllOptions type;
    private java.lang.Object value;
    private boolean semi = false;

    public String getScope () {
        return scope;
    }

    public void setScope (String scope) {
        this.scope = scope;
    }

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

    public java.lang.Object getValue () {
        return value;
    }

    public void setValue (java.lang.Object value) {
        this.value = value;
    }

    public boolean isSemi () {
        return semi;
    }

    public void setSemi (boolean semi) {
        this.semi = semi;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();

        if (scope != null) {
            sb.append(scope);
        }

        if (name != null) {
            sb.append(" ").append(name);
        }

        if (type != null) {
            sb.append(" :").append(type.toString ());
        }

        if (value != null) {
            sb.append(" = ").append(value.toString ());
        }

        if (semi) {
            sb.append(";");
        }

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (value != null) {
            if (value instanceof HtmlExpressions) {
                code.merge(((HtmlExpressions) value).generateCode());
            }
            else if (value instanceof Style) {
                code.css = value.toString();
            }
            else {
                code.js = value.toString();
            }
        }

        return code;
    }


}
