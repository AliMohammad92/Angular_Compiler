package src.AST;

import java.util.HashMap;
import java.util.Map;

public class Operator {
    private AllValues left;
    private LogicOperations logic;
    private Map<ArithmeticDecleration, AllValues> rightArithmetic = new HashMap<> ();
    private AllValues right;

    public AllValues getLeft () {
        return left;
    }

    public void setLeft (AllValues left) {
        this.left = left;
    }

    public LogicOperations getLogic () {
        return logic;
    }

    public void setLogic (LogicOperations logic) {
        this.logic = logic;
    }

    public Map<ArithmeticDecleration, AllValues> getRightArithmetic () {
        return rightArithmetic;
    }

    public void setRightArithmetic (Map<ArithmeticDecleration, AllValues> rightArithmetic) {
        this.rightArithmetic = rightArithmetic;
    }

    public AllValues getRight () {
        return right;
    }

    public void setRight (AllValues right) {
        this.right = right;
    }

    @Override
    public String toString () {
        StringBuilder sb = new StringBuilder();

        if (left != null) {
            sb.append(left.toString());
        }

        if (logic != null) {
            sb.append(" ").append (logic.toString ()).append (" ");
            if(right != null) {
                sb.append(right.toString());
            }
        } else if (rightArithmetic.size () > 0) {
            for (Map.Entry<ArithmeticDecleration, AllValues> entry : rightArithmetic.entrySet()) {
                sb.append(" ").append(entry.getKey().toString()).append(" ").append(entry.getValue().toString());
            }
        }

        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (left != null) {
            code.js += left.generateCode().js;
        }

        if (logic != null && right != null) {
            code.js += " " + logic.toString() + " " + right.generateCode().js;
        } else if (rightArithmetic != null) {
            for (Map.Entry<ArithmeticDecleration, AllValues> entry : rightArithmetic.entrySet()) {
                code.js += " " + entry.getKey().toString() + " " + entry.getValue().generateCode().js;
            }
        }

        return code;
    }


}
