package src.AST;

import java.util.ArrayList;
import java.util.List;

public class SelfClosingTag {
    private String tag;
    private List<java.lang.Object> tagData = new ArrayList<>();
    private boolean div = false;

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public List<java.lang.Object> getTagData() {
        return tagData;
    }

    public void setTagData(List<java.lang.Object> tagData) {
        this.tagData = tagData;
    }

    public boolean isDiv() {
        return div;
    }

    public void setDiv(boolean div) {
        this.div = div;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (tag != null) {
            sb.append('<').append(tag);

            if (tagData.size() > 0) {
                List<String> trimmedTagData = new ArrayList<>();
                for (java.lang.Object data : tagData) {
                    trimmedTagData.add(data.toString());
                }
                sb.append(' ').append(String.join(" ", trimmedTagData));
            }
            if (isDiv()) {
                sb.append('/');
            }
            sb.append('>');
        }
        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (tag != null) {
            StringBuilder htmlBuilder = new StringBuilder();
            htmlBuilder.append('<').append(tag);

            if (tagData.size() > 0) {
                List<String> trimmedTagData = new ArrayList<>();
                for (java.lang.Object data : tagData) {
                    if (data instanceof HtmlExpressions) {
                        htmlBuilder.append(' ')
                                .append(((HtmlExpressions) data).generateCode().html);
                    } else {
                        htmlBuilder.append(' ').append(data.toString());
                    }
                }
            }

            if (div) {
                htmlBuilder.append('/');
            }
            htmlBuilder.append('>');

            code.html = htmlBuilder.toString();
            code.css = "";
            code.js = "";
        }

        return code;
    }


}
