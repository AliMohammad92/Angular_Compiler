package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Html {
    private List<HtmlElement> elements = new ArrayList<>();

    public List<HtmlElement> getElements() {
        return elements;
    }

    public void setElements(List<HtmlElement> elements) {
        this.elements = elements;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        if (elements.size() > 0) {
            for (HtmlElement element : elements) {
                String[] lines = element.toString().split("\n");
                for (String line : lines) {
                    sb.append("\t").append(line).append("\n");
                }
            }
        }

        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (elements != null && !elements.isEmpty()) {
            for (HtmlElement element : elements) {
                if (element != null) {
                    GeneratedCode elementCode = element.generateCode();
                    code.merge(elementCode);
                }
            }
        }
        return code;
    }
}
