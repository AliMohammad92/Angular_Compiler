package src.AST;

public class WhileStatement  {
    public final AllValues condition;
    public final Block body;

    public WhileStatement(AllValues condition, Block body) {
        this.condition = condition;
        this.body = body;
    }

//    @Override
//    public String toString() {
//        return "WhileStatement{condition=" + condition + ", body=" + body + "}";
//    }


    @Override
    public String toString() {
        return "WhileStatement{" +
                "condition=" + condition +
                ", body=" + body +
                '}';
    }
}