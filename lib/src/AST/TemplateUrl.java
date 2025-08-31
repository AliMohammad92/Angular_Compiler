package src.AST;

public class TemplateUrl {
    private String html;

    public String getHtml () {
        return html;
    }

    public void setHtml (String html) {
        this.html = html;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(html != null) {
            sb.append("templateUrl: ").append(html);
        }

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (html != null) {
            code.html = "<!-- TemplateUrl: " + html + " -->\n";
        }

        return code;
    }
}
