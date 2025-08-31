package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Service {
    private List<ComponentBody> componentBodies = new ArrayList<> ();

    public List<ComponentBody> getComponentBodies () {
        return componentBodies;
    }

    public void setComponentBodies (List<ComponentBody> componentBodies) {
        this.componentBodies = componentBodies;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("INJECTABLE();\n");
        for (ComponentBody body : componentBodies) {
            sb.append(body.toString()).append("\n");
        }
        return sb.toString();
    }

    public String toString1() {
        StringBuilder sb = new StringBuilder ();

        if(componentBodies.size () > 0) {
            List<String> trimmedComponents = new ArrayList<> ();
            for (ComponentBody componentBody : componentBodies) {
                trimmedComponents.add (componentBody.toString ());
            }
            sb.append ("@Injectable({\n\t");
            sb.append(String.join (",\n\t", trimmedComponents));
            sb.append ("\n})");
        }

        return sb.toString ();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (componentBodies != null && !componentBodies.isEmpty()) {
            for (ComponentBody body : componentBodies) {
                if (body != null) {
                    code.merge(body.generateCode());
                }
            }
        }

        return code;
    }


}
