package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Symbols {
    private String symbol;

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (symbol != null) {
            sb.append (symbol);
        }
        return sb.toString();
    }


    public String codeGenerate() {
        return symbol != null ? symbol : "";
    }

}
