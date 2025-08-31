package src.Error_Handling;


import src.AST.*;
import src.SymbolTable.*;

import java.lang.Object;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class SemanticAnalyzer {

    private SymbolTable rootScope;
    private List<String> errors = new ArrayList<>();

    public SemanticAnalyzer(SymbolTable rootScope) {
        this.rootScope = rootScope;
    }

    public void analyze() {
        checkMissingTypeDeclarations(rootScope);
        checkDuplicateDeclarations(rootScope);
        checkListsElement(rootScope);
//        checkTypeAssignments(rootScope);
        checkCommonModuleUsage(rootScope);

    }



    private void checkCommonModuleUsage(SymbolTable globalScope) {
        boolean commonModuleImported = isCommonModuleImported(globalScope);

        for (SymbolTable scope : globalScope.getChildren()) {
            if (!scope.getScopeName().contains("@Component")) continue;

            boolean hasNgIf = false;
            boolean hasNgFor = false;

            for (Symbol symbol : scope.getSymbols()) {
                if ("html-tag".equals(symbol.getKind())) {
                    String tag = symbol.getName();
                    if (tag.contains("*ngIf")) hasNgIf = true;
                    if (tag.contains("*ngFor")) hasNgFor = true;
                }
            }

            boolean foundInImports = false;
            for (Symbol symbol : scope.getSymbols()) {
                if ("property".equals(symbol.getKind()) && "imports".equals(symbol.getName())) {
                    Object val = symbol.getDeclaredType();
                    if (val instanceof String s) {
                        foundInImports = s.contains("CommonModule");
                    } else if (val instanceof List<?> list) {
                        @SuppressWarnings("unchecked")
                        List<String> imports = (List<String>) list;
                        foundInImports = imports.contains("CommonModule");
                    }
                }
            }

            if ((hasNgIf || hasNgFor) && !foundInImports) {
                report(null, " CommonModule is used in @Component but not imported from '@angular/common'.");
            }
            if ((hasNgIf || hasNgFor) && foundInImports && !commonModuleImported) {
                report(null, " CommonModule is imported in @Component but missing in global imports from '@angular/common'.");
            }
        }
    }




    private boolean isCommonModuleInComponentImports(SymbolTable componentScope) {
        for (Symbol symbol : componentScope.getSymbols()) {
            if ("property".equals(symbol.getKind()) && "imports".equals(symbol.getName())) {
                Object val = symbol.getDeclaredType();

                if (val instanceof List) {
                    @SuppressWarnings("unchecked")
                    List<String> imports = (List<String>) val;
                    return imports.contains("CommonModule");
                } else if (val instanceof String str) {
                    return str.contains("CommonModule");
                }
            }
        }
        return false;
    }


    private boolean isCommonModuleImported(SymbolTable globalScope) {
        for (Symbol symbol : globalScope.getSymbols()) {
            if ("import".equals(symbol.getKind())
                    && "CommonModule".equals(symbol.getName())
                    && ("@angular/common".equals(symbol.getValue()) || symbol.getDeclaredType() == "module")) {
                return true;
            }
        }
        return false;
    }

    private void report(Symbol symbol, String message) {
        String formatted = String.format("Line : %s",
                message);
        errors.add(formatted);
    }

    public List<String> getErrors() {
        return errors;
    }

    private void checkDuplicateDeclarations(SymbolTable table) {
        if (table.getScopeName().contains("@Component")) {
            return;
        }

        Map<String, Integer> seen = new HashMap<>();
        for (Symbol symbol : table.getSymbols()) {
            String key = symbol.getName() + ":" + symbol.getDeclaredType();
            seen.put(key, seen.getOrDefault(key, 0) + 1);

            if (seen.get(key) > 1) {
                report(symbol, "Duplicate declaration of '" + symbol.getName() + " DeclaredType :" +
                        symbol.getDeclaredType() + "' in the same scope:" + table.getScopeName());
            }
        }

        for (SymbolTable child : table.getChildren()) {
            checkDuplicateDeclarations(child);
        }
    }


    private void checkListsElement(SymbolTable table) {
        for (Symbol symbol : table.getSymbols()) {

            if (symbol.getValue() instanceof AllValues allValue) {
                Object innerValue = allValue.getValue();
                if (innerValue instanceof ArrayValues array) {
                    List<Object> elements = array.getValues().stream()
                            .map(AllValues::getValue)
                            .collect(Collectors.toList());

                    if (!elements.isEmpty()) {
                        String firstType = getType(elements.get(0));
                        for (Object element : elements) {
                            String currentType = getType(element);
                            if (!currentType.equals(firstType)) {

                                report(symbol, " ListsElement Array : " +
                                        symbol.getName() + "' contains mixed types : expected: " + firstType);
                                //+ " but found : " + currentType
                                break;
                            }
                        }
                    }
                }
            }

        }
        for (SymbolTable child : table.getChildren()) {
            checkListsElement(child);
        }
    }


    private void checkMissingTypeDeclarations(SymbolTable table) {
        for (Symbol symbol : table.getSymbols()) {
            if (symbol.getKind().equals("property") || symbol.getKind().equals("variable")) {
                if (symbol.getDeclaredType() == null || symbol.getDeclaredType().equals("unknown")) {
                    report(symbol, "Missing or unknown type declaration for '" + symbol.getName() + "'");
                }
            }
        }

        for (SymbolTable child : table.getChildren()) {
            checkMissingTypeDeclarations(child);
        }
    }

    private String getType(Object value) {
        if (value == null) return "null";
        if (value instanceof AllValues allVal) return getType(allVal.getValue());
        if (value instanceof ValueOptions vo) return getType(vo.getValue());
        if (value instanceof TypeOptions to) {
            Object t = to.getType();
            return t instanceof String ? (String) t : "unknown";
        }
        if (value instanceof src.AST.Object obj) {
            Object n = obj.getObjectName();
            return n == null ? "null" : n.toString();
        }
        if (value instanceof ArrayValues arr) {
            List<Object> elements = arr.getValues().stream().map(AllValues::getValue).toList();
            if (elements.isEmpty()) return "array<empty>";
            String firstType = getType(elements.get(0));
            boolean allSame = elements.stream().allMatch(e -> getType(e).equals(firstType));
            return allSame ? "array<" + firstType + ">" : "array<mixed>";
        }
        if (value instanceof String) return "string";
        if (value instanceof Integer || value instanceof Double) return "number";
        if (value instanceof Boolean) return "boolean";
        if (value instanceof Map) return "object";
        return "unknown";
    }


    private void checkTypeAssignments(SymbolTable table) {
        if (table.getScopeName().contains("@Component")) return;

        for (Symbol symbol : table.getSymbols()) {
            if (symbol.getKind().equals("property") || symbol.getKind().equals("variable")) {
                Object valueObj = symbol.getValue();
                String valueType = getType(valueObj);
                String declaredType = symbol.getDeclaredType();

                if (declaredType != null && valueType != null) {
                    if (!isTypeCompatible(declaredType, valueType)) {
                        report(symbol, "TypeAssignments '" + symbol.getName() +
                                "': cannot assign type '" + valueType + "' to '" + declaredType + "'.");
                    }

                }
            }
        }

        for (SymbolTable child : table.getChildren()) {
            checkTypeAssignments(child);
        }
    }

    private boolean isTypeCompatible(String declared, String actual) {
        if (declared == null || actual == null) return true;

        String[] parts = declared.split("\\|");
        for (String part : parts) {
            part = part.trim();
            if (part.equals(actual)) return true;
            if ("null".equals(actual) && part.equals("null")) return true;
        }

        // دعم array types
        if (declared.endsWith("[]") && actual.startsWith("array")) return true;

        return false;
    }
}
