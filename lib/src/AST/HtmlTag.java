package src.AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlTag {
    private String tag;
    private List<java.lang.Object> tagData = new ArrayList<>();

    public String getTag () {
        return tag;
    }

    public void setTag (String tag) {
        this.tag = tag;
    }

    public List<java.lang.Object> getTagData () {
        return tagData;
    }

    public void setTagData (List<java.lang.Object> tagData) {
        this.tagData = tagData;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();
        if(tag != null) {
            sb.append('<').append(tag);

            if(tagData.size() > 0) {
                List<String> trimmedTagData = new ArrayList<> ();
                for (java.lang.Object data : tagData) {
                    trimmedTagData.add (data.toString ());
                }
                sb.append(' ').append(String.join (" ", trimmedTagData));
            }

            sb.append('>');
        }
        return sb.toString();
    }
    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (tag != null) {
            code.html += "<" + tag;

            if (tagData.size() > 0) {
                List<String> dataList = new ArrayList<>();
                for (java.lang.Object data : tagData) {
                    if (data instanceof HtmlExpressions) {
                        dataList.add(((HtmlExpressions) data).generateCode().html);
                    } else {
                        dataList.add(data.toString());
                    }
                }
                code.html += " " + String.join(" ", dataList);
            }

            code.html += ">";
        }

        return code;
    }


}
