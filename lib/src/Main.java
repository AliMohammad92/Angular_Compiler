package src;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import src.AST.*;
import src.SymbolTable.SymbolPrinter;
import src.Error_Handling.SemanticAnalyzer;
import src.gen.src.ANTLR.AngularLexer;
import src.gen.src.ANTLR.AngularParser;

import java.awt.*;
import java.io.*;
import java.lang.Object;

public class Main {
    public static void main(String[] args) throws Exception {

        String inputFile = args.length > 0 ? args[0] : "test/angular2.txt";
        InputStream is = new FileInputStream(inputFile);

        AngularLexer lexer = new AngularLexer(CharStreams.fromStream(is));
        CommonTokenStream tokens = new CommonTokenStream(lexer);

        AngularParser parser = new AngularParser(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new DiagnosticErrorListener());

        ParseTree tree = parser.instruction();
        BaseVisitor visitor = new BaseVisitor();
        Object ast = visitor.visit(tree);
        System.out.println("AST root class: " + ast.getClass().getName());

        System.out.println(" AST Output:");
        System.out.println(ast);

        System.out.println("\n FINAL SYMBOL TABLE:");
        SymbolPrinter printer = new SymbolPrinter();
        printer.printSymbolTable(visitor.getRootScope());

        SemanticAnalyzer analyzer = new SemanticAnalyzer(visitor.getRootScope());
        analyzer.analyze();

        if (!analyzer.getErrors().isEmpty()) {
            System.out.println("\nSemantic analysis finished with errors:");
            for (String error : analyzer.getErrors()) {
                System.out.println("    " + error);
            }
        } else {
            System.out.println(" Semantic analysis passed with no errors.");

            GeneratedCode code = null;

            if (ast instanceof Instruction instruction) {
                code = ((Instruction) ast).generateCode();
            } else {
                System.out.println("️ AST root type not supported for code generation: " + ast.getClass());
                return;
            }

            String fullPage = code.generateFullHTMLPage();
            try (FileWriter writer = new FileWriter("output.html")) {
                writer.write(fullPage);
            }
            System.out.println("\n Full HTML page generated: output.html");

            String filePath = "output.html";

            File file = new File(filePath);
            try {
                Desktop.getDesktop().browse(file.toURI());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
