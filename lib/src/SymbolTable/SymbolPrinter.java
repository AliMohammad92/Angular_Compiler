package src.SymbolTable;

import java.util.List;
import java.util.Map;

public class SymbolPrinter {

    public void printSymbolTable(SymbolTable table) {
        printSymbolTableRecursive(table, table.getScopeName(), 0);
    }

    private void printSymbolTableRecursive(SymbolTable table, String scopeName, int level) {
        String indent = "    ".repeat(level);

        System.out.println(indent + "------------------------------------------------------------------------------------");
        System.out.printf(indent + "| %-80s |\n", "SCOPE: " + scopeName);
        System.out.println(indent + "------------------------------------------------------------------------------------");
        System.out.printf(indent + "| %-30s | %-20s | %-14s | %-5s |\n",
                "Name", "Kind", "DeclaredType", "Line");
        System.out.println(indent + "------------------------------------------------------------------------------------");

        for (Map.Entry<String, List<Symbol>> entry : table.getSymbolMap().entrySet()) {
            for (Symbol symbol : entry.getValue()) {
                System.out.printf(indent + "| %-30s | %-20s | %-14s | %-5d |\n",
                        symbol.getName(),
                        symbol.getKind(),
                        symbol.getDeclaredType(),
                        symbol.getLine()
                );
            }
        }

        System.out.println(indent + "------------------------------------------------------------------------------------");


        for (SymbolTable child : table.getChildren()) {
            if (child != null) {
                printSymbolTableRecursive(child, child.getScopeName(), level + 1);
            }
        }
    }


}
