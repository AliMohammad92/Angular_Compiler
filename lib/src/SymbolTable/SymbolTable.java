package src.SymbolTable;

import java.util.*;

public class SymbolTable {
    private SymbolTable parent; // لإدارة النطاق الأعلى
    private Map<String, List<Symbol>> symbols;

    public List<SymbolTable> getChildren() {
        return children;
    }

    private String scopeName;

    private List<SymbolTable> children = new ArrayList<>();

    public SymbolTable(SymbolTable parent) {
        this.parent = parent;
        this.symbols = new HashMap<>();
    }


    public void setScopeName(String scopeName) {
        this.scopeName = scopeName;
    }

    public String getScopeName() {
        return scopeName;
    }

    // ⬅️ إضافة رمز
    public void addSymbol(Symbol symbol) {
        symbols.computeIfAbsent(symbol.getName(), k -> new ArrayList<>()).add(symbol);
    }

    public Map<String, List<Symbol>> getSymbolMap() {
        return symbols;
    }


    public List<Symbol> lookupLocal(String name) {
        return symbols.getOrDefault(name, new ArrayList<>());
    }

    public Symbol lookup(String name) {
        List<Symbol> symbolList = symbols.get(name);
        if (symbolList != null && !symbolList.isEmpty()) {
            return symbolList.get(symbolList.size() - 1);
        } else if (parent != null) {
            return parent.lookup(name);
        }
        return null;
    }

    public void addChildScope(SymbolTable child) {
        children.add(child);
    }


    public SymbolTable getRoot() {
        SymbolTable current = this;
        while (current.getParent() != null) {
            current = current.getParent();
        }
        return current;
    }

    public SymbolTable getParent() {
        return parent;
    }

    public List<Symbol> getSymbols() {
        List<Symbol> all = new ArrayList<>();
        for (List<Symbol> list : symbols.values()) {
            all.addAll(list);
        }
        return all;
    }

    @Override
    public String toString() {
        return "SymbolTable{" +
                "parent=" + parent +
                ", symbols=" + symbols +
                '}';
    }

}








