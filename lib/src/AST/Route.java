package src.AST;

import src.SymbolTable.SymbolTable;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Route {
    public enum PathMatch { FULL, PREFIX };

    private String html;
    private String path;
    private String componentName;
    private String redirectTo;
    private PathMatch pathMatch;
    private final List<Route> children = new ArrayList<>();

    private SymbolTable localTable;

    public String getHtml () {
        return html;
    }

    public void setHtml (String html) {
        this.html = html;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getComponentName() {
        return componentName;
    }
    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public String getRedirectTo() {
        return redirectTo;
    }

    public void setRedirectTo(String redirectTo) {
        this.redirectTo = redirectTo;
    }

    public PathMatch getPathMatch() {
        return pathMatch;
    }

    public void setPathMatch(PathMatch pathMatch) {
        this.pathMatch = pathMatch;
    }

    public void addChild(Route child) {
        children.add(child);
    }

    public List<Route> getChildren() { return children; }


    @Override
    public String toString() {
        String nl = System.lineSeparator();
        StringBuilder sb = new StringBuilder("Route{").append(nl);
        if (path != null)
            sb.append("  path: ").append(path).append(nl);
        if (componentName != null)
            sb.append("  componentName: ").append(componentName).append(nl);
        if (redirectTo != null)
            sb.append("  redirectTo: ").append(redirectTo).append(nl);
        if (pathMatch != null)
            sb.append("  pathMatch: ").append(pathMatch).append(nl);
        if (!children.isEmpty())
            sb.append("  children: ").append(children.size()).append(" route(s)").append(nl);
        return sb.append('}').toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (html != null) {
            code.html = "<!-- TemplateUrl: " + html + " -->\n";
        }

        return code;
    }
}
