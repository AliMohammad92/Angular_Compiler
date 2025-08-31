package src.AST;

import java.util.ArrayList;
import java.util.List;

public class StringLiteral {
    private List<LiteralExpression> literalExpressions = new ArrayList<> ();

    public List<LiteralExpression> getLiteralExpressions () {
        return literalExpressions;
    }

    public void setLiteralExpressions (List<LiteralExpression> literalExpressions) {
        this.literalExpressions = literalExpressions;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder ();

        if(literalExpressions.size () > 0) {
            List<String> trimmedExpressions = new ArrayList<> ();
            for (LiteralExpression literalExpression : literalExpressions) {
                trimmedExpressions.add (literalExpression.toString ());
            }
            sb.append ('`');
            sb.append(String.join (" ", trimmedExpressions));
            sb.append ('`');
        }

        return sb.toString ();
    }



    public String codeGenerate() {
        StringBuilder sb = new StringBuilder();

        if (!literalExpressions.isEmpty()) {
            List<String> generatedExpressions = new ArrayList<>();
            for (LiteralExpression literalExpression : literalExpressions) {
                // نفترض أن LiteralExpression يمتلك codeGenerate()
                if (literalExpression != null) {
                    generatedExpressions.add(literalExpression.getExpression() instanceof src.AST.LiteralExpression
                            ? ((LiteralExpression) literalExpression.getExpression()).toString()
                            : literalExpression.toString());
                }
            }

            sb.append('`');
            sb.append(String.join(" ", generatedExpressions));
            sb.append('`');
        }

        return sb.toString();
    }




}
