package src.AST;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class HtmlDataBinding {
    private List<Expression> expressions = new ArrayList<> ();

    public List<Expression> getExpressions () {
        return expressions;
    }

    public void setExpressions (List<Expression> expressions) {
        this.expressions = expressions;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if(expressions.size () > 0) {
            sb.append ("{{ ");

            List<String> trimmedExpressions = new ArrayList<>();
            for (Expression expression : expressions) {
                trimmedExpressions.add(expression.toString ());
            }
            sb.append(String.join(" ", trimmedExpressions));

            sb.append (" }}");
        }

        return sb.toString();
    }



    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (expressions != null && !expressions.isEmpty()) {
            List<String> exprStrings = new ArrayList<>();
            for (Expression expr : expressions) {
                exprStrings.add(expr.toString());
            }
            code.html += "{{ " + String.join(" ", exprStrings) + " }}";
        }

        return code;
    }


}
