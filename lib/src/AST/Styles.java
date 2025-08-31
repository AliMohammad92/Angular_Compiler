package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Styles {
    private List<Style> styles = new ArrayList<> ();

    public List<Style> getStyles () {
        return styles;
    }

    public void setStyles (List<Style> styles) {
        this.styles = styles;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append ("styles: [ ");

        if(styles.size () > 0) {
            List<String> trimmedStyles = new ArrayList<>();
            for (Style style : styles) {
                trimmedStyles.add(style.toString ());
            }
            sb.append(String.join(", ", trimmedStyles));
        }

        sb.append ("]");

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (styles != null && !styles.isEmpty()) {
            for (Style style : styles) {
                if (style != null) {
                    code.merge(style.generateCode());
                }
            }
        }

        return code;
    }



}
