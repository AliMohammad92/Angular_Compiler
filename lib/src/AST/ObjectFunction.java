package src.AST;

import java.util.ArrayList;
import java.util.List;

public class ObjectFunction {
    private String thisOrSuper;
    private Object object;
    private String identifier;
    private List<AllValues> allValues = new ArrayList<> ();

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

    public List<AllValues> getAllValues () {
        return allValues;
    }

    public void setAllValues (List<AllValues> allValues) {
        this.allValues = allValues;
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

            sb.append('(');

            if(allValues.size () > 0) {
                List<String> trimmedValues = new ArrayList<>();
                for (AllValues allValue : allValues) {
                    trimmedValues.add(allValue.toString ());
                }
                sb.append(String.join(", ", trimmedValues));
            }

            sb.append(')');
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

        code.js += "(";
        List<String> valuesCode = new ArrayList<>();
        for (AllValues value : allValues) {
            if (value != null) {
                valuesCode.add(value.toString());
            }
        }
        code.js += String.join(", ", valuesCode);
        code.js += ");";

        return code;
    }
}
