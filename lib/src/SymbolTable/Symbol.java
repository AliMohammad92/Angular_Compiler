package src.SymbolTable;

import src.AST.AllValues;
import src.AST.ArrayValues;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Symbol {
    private String name;
    private String kind;
    private Object value;
    private String declaredType;
    private SymbolTable innerScope;

    private String valueType;
    private boolean isMutable;
    private int line;

    public Symbol() {}

    public String getName() {
        return name;
    }

    public String setName(String name) {
        this.name = name;
        return name;
    }
    public SymbolTable getInnerScope() {
        return innerScope;
    }



    public String getKind() {
        return kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public String getDeclaredType() {
        return declaredType;
    }

    public void setDeclaredType(String declaredType) {
        this.declaredType = declaredType;
    }


    public String getValueType() {
        return valueType;
    }

    public void setValueType(String valueType) {
        this.valueType = valueType;
    }

    public boolean isMutable() {
        return isMutable;
    }

    public void setMutable(boolean mutable) {
        isMutable = mutable;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line = line;
    }


    @Override
    public String toString() {
        return "Symbol{" +
                "name ='" + name + '\'' +
                ", kind ='" + kind + '\'' +
                ", declaredType ='" + (declaredType != null ? declaredType : "null") + '\'' +
                ", value ='" + (value != null ? value : "null") + '\'' +
                ", line =" + line +
                '}';
    }

}
