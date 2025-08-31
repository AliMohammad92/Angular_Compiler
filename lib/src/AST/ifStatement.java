package src.AST;


import java.util.List;

class IfStatement  {
    public Expression condition;
    public List<Block> thenBlock;
    public List<Block> elseBlock;

    public IfStatement(Expression condition, List<Block> thenBlock, List<Block> elseBlock) {
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseBlock = elseBlock;
    }

    public IfStatement() {

    }

    public void setCondition(java.lang.Object visit) {
    }

    public void setIfBlock(java.lang.Object visit) {
    }

    public void setElseBlock(java.lang.Object visit) {
    }
}