package src.AST;

public class ClosingHtmlTag {
    private String tag;

    public String getTag () {
        return tag;
    }

    public void setTag (String tag) {
        this.tag = tag;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(tag != null) {
            sb.append("</").append(tag).append('>');
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(tag != null && !tag.isEmpty()) {
            code.html += "</" + tag + ">";
        }

        return code;
    }
}
