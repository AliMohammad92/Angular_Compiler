package src.AST;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Json {
    private List<JsonBody> jsonsBodies = new ArrayList<> ();

    public List<JsonBody> getJsonsBodies () {
        return jsonsBodies;
    }

    public void setJsonsBodies (List<JsonBody> jsonsBodies) {
        this.jsonsBodies = jsonsBodies;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("{\n");

        List<String> trimmedJsonsBodies = new ArrayList<> ();
        for (JsonBody jsonBody : jsonsBodies) {
            trimmedJsonsBodies.add(jsonBody.toString ());
        }

        String result = trimmedJsonsBodies.stream()
                .map(s -> "\t" + s)
                .collect(Collectors.joining(",\n"));

        sb.append(result);
        sb.append("\n}");

        return sb.toString();
    }

    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        for (JsonBody body : jsonsBodies) {
            if (body != null) {
                GeneratedCode bodyCode = body.generateCode();
                code.js += bodyCode.js;
                code.html += bodyCode.html;
                code.css += bodyCode.css;
            }
        }

        return code;
    }


}
