package src.AST;

import java.util.ArrayList;
import java.util.List;

public class StyleUrls {
    private List<String> styleUrls = new ArrayList<> ();

    public List<String> getStyleUrls () {
        return styleUrls;
    }

    public void setStyleUrls (List<String> styleUrls) {
        this.styleUrls = styleUrls;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append ("styleUrls: [ ");

        if(styleUrls.size () > 0) {
            sb.append(String.join(", ", styleUrls));
        }

        sb.append ("]");

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (styleUrls != null && !styleUrls.isEmpty()) {
            StringBuilder cssLinks = new StringBuilder();
            for (String url : styleUrls) {
                cssLinks.append("@import url('").append(url).append("');\n");
            }
            code.css = cssLinks.toString();
        }

        return code;
    }


}
