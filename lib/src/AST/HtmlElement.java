package src.AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlElement {
    private HtmlTag tag;
    private List<java.lang.Object> expressions = new ArrayList<>();

    private ClosingHtmlTag closingHtmlTag;

    private SelfClosingTag selfClosingTag;

    public HtmlTag getTag() {
        return tag;
    }

    public void setTag(HtmlTag tag) {
        this.tag = tag;
    }

    public List<java.lang.Object> getExpressions() {
        return expressions;
    }

    public void setExpressions(List<java.lang.Object> expressions) {
        this.expressions = expressions;
    }

    public ClosingHtmlTag getClosingHtmlTag() {
        return closingHtmlTag;
    }

    public void setClosingHtmlTag(ClosingHtmlTag closingHtmlTag) {
        this.closingHtmlTag = closingHtmlTag;
    }

    public SelfClosingTag getSelfClosingTag() {
        return selfClosingTag;
    }

    public void setSelfClosingTag(SelfClosingTag selfClosingTag) {
        this.selfClosingTag = selfClosingTag;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if (tag != null) {
            sb.append(tag.toString());
            sb.append("\n");

            if (expressions.size() > 0) {
                for (java.lang.Object expression : expressions) {
                    String[] lines = expression.toString().split("\n");
                    for (String line : lines) {
                        sb.append("\t").append(line).append("\n");
                    }
                }
            }

            sb.append(closingHtmlTag.toString());
            sb.append("\n");
        } else if (selfClosingTag != null) {
            sb.append(selfClosingTag.toString());
            sb.append("\n");
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();
        if (tag != null) {
            code.html += cleanTag(tag.toString()) + "\n";

            if (expressions != null && !expressions.isEmpty()) {
                for (java.lang.Object expr : expressions) {
                    if (expr instanceof HtmlElement) {
                        code.html += ((HtmlElement) expr).generateCode().html;
                    }
                }
            }

            if (closingHtmlTag != null) {
                code.html += cleanTag(closingHtmlTag.toString());
            }

            code.html += "\n";
        } else if (selfClosingTag != null) {
            code.html += cleanTag(selfClosingTag.toString()) + "\n";
        }

        return code;
    }


    private String cleanTag(String tag) {
        if (tag == null) return "";
        return tag
                .replaceAll("\\*ngFor=\"[^\"]*\"", "")   // يشيل *ngFor
                .replaceAll("\\*ngIf=\"[^\"]*\"", "")    // يشيل *ngIf
                .replaceAll("\\[src\\]=\"[^\"]*\"", "")  // يشيل [src]
                .replaceAll("\\[alt\\]=\"[^\"]*\"", "")  // يشيل [alt]
                .replaceAll("\\{\\{[^}]*\\}\\}", "")    // يشيل {{ }}
                .replaceAll("\\(click\\)=\"[^\"]*\"", "");

    }

}
