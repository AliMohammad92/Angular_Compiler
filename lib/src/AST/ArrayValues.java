package src.AST;

import java.util.ArrayList;
import java.util.List;

public class ArrayValues {
    private List<AllValues> values;

    public List<AllValues> getValues () {
        return values;
    }

    public void setValues (List<AllValues> values) {
        this.values = values;
    }

    public String toString () {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        if(values.size () > 0) {
            List<String> trimmedValues = new ArrayList<> ();
            for (AllValues value : values) {
                trimmedValues.add(value.toString ());
            }
            sb.append(String.join(", ", trimmedValues));
        }

        sb.append("]");
        return sb.toString();
    }




    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        System.out.println("DEBUG: ArrayValues = " + values);

        code.js += "[";
        for (int i = 0; i < values.size(); i++) {
            AllValues val = values.get(i);
            GeneratedCode gen = val.generateCode();
            System.out.println("DEBUG: Array item code = " + gen.js);
            code.js += gen.js;
            if (i < values.size() - 1) code.js += ", ";
        }
        code.js += "]";

        return code;
    }




}
