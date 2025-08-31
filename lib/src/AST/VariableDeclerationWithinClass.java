package src.AST;

public class VariableDeclerationWithinClass {
    private String identifier;
    private AllOptions allOptions;
    private boolean isNullable;
    private AllValues allValues;
    private String declarationType; // "let", "const", "var"
    private int line;
    private int column;

    public VariableDeclerationWithinClass() {
        this.isNullable = false;
    }

    // Getters and Setters
    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public AllOptions getAllOptions() { return allOptions; }
    public void setAllOptions(AllOptions allOptions) { this.allOptions = allOptions; }

    public boolean isNullable() { return isNullable; }
    public void setNullable(boolean nullable) { isNullable = nullable; }

    public AllValues getAllValues() { return allValues; }
    public void setAllValues(AllValues allValues) { this.allValues = allValues; }

    public String getDeclarationType() { return declarationType; }
    public void setDeclarationType(String declarationType) { this.declarationType = declarationType; }

    public int getLine() { return line; }
    public void setLine(int line) { this.line = line; }

    public int getColumn() { return column; }
    public void setColumn(int column) { this.column = column; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if (declarationType != null) {
            sb.append(declarationType).append(" ");
        }

        sb.append(identifier);

        if (allOptions != null) {
            sb.append(": ").append(allOptions);
            if (isNullable) {
                sb.append(" | null");
            }
        }

        if (allValues != null) {
            sb.append(" = ").append(allValues);
        }

        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

//        if(declarationType != null) code.js += declarationType + " ";
//        if(identifier != null) code.js += identifier;
//        if(allOptions != null) code.js += ": " + allOptions;
//        if(isNullable) code.js += " | null";
        if(allValues != null) code.js += "const "+identifier+" = " +allValues.generateCode().js;

        code.js += ";\n";
        return code;
    }

}
