package src.AST;

public class Template {
    private Html html;

    public Html getHtml () {
        return html;
    }

    public void setHtml (Html html) {
        this.html = html;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(html != null) {
            sb.append("template: `\n").append(html.toString()).append ("`");
        }

        return sb.toString();
    }





    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (html != null) {

            code.html += html.generateCode().html;
        }

        return code;
    }

}
