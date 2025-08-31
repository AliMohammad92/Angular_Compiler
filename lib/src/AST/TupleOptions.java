package src.AST;

import java.util.ArrayList;
import java.util.List;

public class TupleOptions {
    private List<TypeOptions> typeOptions;

    public List<TypeOptions> getTypeOptions () {
        return typeOptions;
    }

    public void setTypeOptions (List<TypeOptions> typeOptions) {
        this.typeOptions = typeOptions;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        List<String> trimmedOptions = new ArrayList<> ();
        for (TypeOptions typeOption : typeOptions) {
            trimmedOptions.add(typeOption.toString ());
        }
        sb.append(String.join(", ", trimmedOptions));


        sb.append("]");
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (typeOptions != null && !typeOptions.isEmpty()) {
            List<String> optionStrings = new ArrayList<>();
            for (TypeOptions opt : typeOptions) {
                optionStrings.add(opt.toString());
            }
            code.js = "[" + String.join(", ", optionStrings) + "]";
        }

        return code;
    }




}
