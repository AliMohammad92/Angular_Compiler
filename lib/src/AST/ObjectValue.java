package src.AST;

public class ObjectValue {
    private String thisOrSuper;
    private Object object;
    private String identifier;

    public String getThisOrSuper () {
        return thisOrSuper;
    }

    public void setThisOrSuper (String thisOrSuper) {
        this.thisOrSuper = thisOrSuper;
    }

    public Object getObject () {
        return object;
    }

    public void setObject (Object object) {
        this.object = object;
    }

    public String getIdentifier () {
        return identifier;
    }

    public void setIdentifier (String identifier) {
        this.identifier = identifier;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(object != null) {
            if(thisOrSuper != null) {
                sb.append(thisOrSuper).append('.');
            }

            sb.append(object);

            if(identifier != null) {
                sb.append('.').append(identifier);
            }
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (object != null) {
            code.js += object.generateCode().js;
        }

        if (thisOrSuper != null) {
            code.js = thisOrSuper + "." + code.js;
        }

        if (identifier != null) {
            code.js += "." + identifier;
        }

        return code;
    }
}
