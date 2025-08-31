package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Style {
    private List<Css> styles = new ArrayList<> ();

    public List<Css> getStyles () {
        return styles;
    }

    public void setStyles (List<Css> styles) {
        this.styles = styles;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(styles.size () > 0) {
            sb.append("`\n");
            for (Css selector : styles) {
                String[] lines = selector.toString().split("\n");
                for (String line : lines) {
                    sb.append("\t").append(line).append("\n");
                }
                sb.append("\n");
            }
            sb.append("`");
        }

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (styles != null && !styles.isEmpty()) {
            StringBuilder cssBuilder = new StringBuilder();
            for (Css css : styles) {
                cssBuilder.append(css.toString()).append("\n");
            }
            code.css += cssBuilder.toString();
        }

        return code;
    }


}
