package src.AST;

public class EnumVariable {
    private TypeOptions typeOptions;
    private String value;

    public TypeOptions getTypeOptions() {
        return typeOptions;
    }

    public void setTypeOptions(TypeOptions typeOptions) {
        this.typeOptions = typeOptions;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (typeOptions != null) {
            sb.append(typeOptions);
            if(value != null) {
                sb.append (" = ").append (value);
            }
        }
        return sb.toString();
    }


    public String codeGenerate() {
        StringBuilder sb = new StringBuilder();
        if (typeOptions != null) {
            sb.append(typeOptions.generateCode());
            if (value != null) {
                sb.append(" = ").append(value);
            }
        }
        return sb.toString();
    }
}
