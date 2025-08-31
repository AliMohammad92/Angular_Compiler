package src.AST;

public class ModuleDecleration {
    private java.lang.Object decleration;
    private boolean isExported = false;

    public java.lang.Object getDecleration() {
        return decleration;
    }

    public void setDecleration(java.lang.Object decleration) {
        this.decleration = decleration;
    }

    public void setExported(boolean exported) {
        this.isExported = exported;
    }

    public boolean isExported() {
        return isExported;
    }

    @Override
    public String toString() {
        return "ModuleDecleration{\n" +
                decleration +
                "\n}";
    }


    public GeneratedCode generateCode() {
        GeneratedCode code = new GeneratedCode();

        if (decleration == null) return code;

        if (isExported) {
            code.js += "export ";
        }

        if (decleration instanceof ClassDecleration cls) {
            code.merge(cls.generateCode());
        } else if (decleration instanceof InterfaceDecleration interf) {
            code.merge(interf.generateCode());
        } else if (decleration instanceof FunctionDeclaration fd) {
            code.merge(fd.generateCode());
        } else {
            code.js += decleration.toString();
        }

        return code;
    }

}