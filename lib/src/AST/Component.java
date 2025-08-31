package src.AST;

import java.util.ArrayList;
import java.util.List;

public class Component {
    private Selector selector;
    private TemplateUrl templateUrl;
    private Template template;
    private StyleUrls styleUrls;
    private Styles styles;
    private List<ComponentBody> properties = new ArrayList<> ();

    public Selector getSelector () {
        return selector;
    }

    public void setSelector (Selector selector) {
        this.selector = selector;
    }

    public TemplateUrl getTemplateUrl () {
        return templateUrl;
    }

    public void setTemplateUrl (TemplateUrl templateUrl) {
        this.templateUrl = templateUrl;
    }

    public Template getTemplate () {
        return template;
    }

    public void setTemplate (Template template) {
        this.template = template;
    }

    public StyleUrls getStyleUrl () {
        return styleUrls;
    }

    public void setStyleUrls (StyleUrls styleUrls) {
        this.styleUrls = styleUrls;
    }

    public Styles getStyles () {
        return styles;
    }

    public void setStyles (Styles styles) {
        this.styles = styles;
    }

    public List<ComponentBody> getProperties () {
        return properties;
    }

    public void setProperties (List<ComponentBody> properties) {
        this.properties = properties;
    }


    public String toString1() {
        StringBuilder sb = new StringBuilder();
        sb.append("@Component({\n");
        if(selector != null) {
            sb.append ("\t").append (selector.toString ()).append (",\n");
        }

        List<String> trimmedProperties = new ArrayList<>();
        for (java.lang.Object property : properties) {
            trimmedProperties.add(property.toString ());
        }
        sb.append ("\t").append(String.join(",\n\t", trimmedProperties)).append (",\n");;

        if(templateUrl != null) {
            sb.append ("\t").append (templateUrl.toString ()).append ("\n").append (",\n");;
        }
        if(template != null) {
            sb.append ("\t").append (template.toString ()).append ("\n").append (",\n");;
        }
        if(styleUrls != null) {
            sb.append ("\t").append (styleUrls.toString ()).append ("\n").append ("\n");;
        }
        if(styles != null) {
            sb.append ("\t").append (styles.toString ()).append ("\n").append ("\n");;
        }

        sb.append("\n})\n");
        return sb.toString();
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("@Component({\n");
        if(selector != null) {
            sb.append ("\t").append (selector.toString ()).append (",\n");
        }        if(template != null) {
            sb.append ("\t").append (template.toString ()).append ("\n").append (",\n");;
        }
        if (styleUrls != null) sb.append("\tstyleUrls: ").append(styleUrls).append(",\n");
        sb.append("})");


        if(styles != null) {
            sb.append ("\t").append (styles.toString ()).append ("\n").append ("\n");;
        }
        return sb.toString();
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if(template != null) {
            code.html += template.generateCode().html;
        }

        if(styles != null) {
            code.css += styles.generateCode().css;
        }

        for(ComponentBody prop : properties) {
            if(prop != null) {
                code.merge(prop.generateCode());
            }
        }

        return code;
    }

}