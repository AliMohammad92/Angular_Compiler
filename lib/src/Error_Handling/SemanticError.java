package src.Error_Handling;

public class SemanticError {
    private String message;
    private int line;
    private int column;

    public SemanticError(String message, int line, int column) {
        this.message = message;
        this.line = line;
        this.column = column;
    }

    public String toString() {
        return "Error: " + message + " at line " + line + ", column " + column;
    }
}
