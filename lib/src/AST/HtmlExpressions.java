package src.AST;

import java.util.ArrayList;
import java.util.List;

public class HtmlExpressions {
    private java.lang.Object expression;
    private boolean colon = false;
    private HtmlExpressions htmlExpression;
    private boolean brackets = false;

    public java.lang.Object getExpression () {
        return expression;
    }

    public void setExpression (java.lang.Object expression) {
        this.expression = expression;
    }

    public boolean isColon () {
        return colon;
    }

    public void setColon (boolean colon) {
        this.colon = colon;
    }

    public HtmlExpressions getHtmlExpression () {
        return htmlExpression;
    }

    public void setHtmlExpression (HtmlExpressions htmlExpression) {
        this.htmlExpression = htmlExpression;
    }

    public boolean isBrackets () {
        return brackets;
    }

    public void setBrackets (boolean brackets) {
        this.brackets = brackets;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(expression != null) {
            String className = expression.getClass().getSimpleName();
            if(brackets) {
                sb.append("(").append(expression.toString()).append (")");
            } else {
                sb.append(expression.toString ());
            }
        }

        if(htmlExpression != null) {
            sb.append(" + ").append(htmlExpression.toString());
        }

        if(colon) {
            sb.append (";\n");
        }

        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (expression != null) {
            if (expression instanceof HtmlExpressions) {
                code.html += ((HtmlExpressions) expression).generateCode().html;
            } else {
                code.html += expression.toString();
            }

            if (brackets) {
                code.html = "(" + code.html + ")";
            }
        }

        if (htmlExpression != null) {
            code.html += " + " + htmlExpression.generateCode().html;
        }

        if (colon) {
            code.html += ";\n";
        }

        return code;
    }


}
