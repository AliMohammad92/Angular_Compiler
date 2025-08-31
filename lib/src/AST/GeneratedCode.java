package src.AST;

public class GeneratedCode {
    public String html;
    public String css;
    public String js;

    public GeneratedCode() {
        this.html = "";
        this.css = "";
        this.js = "";
    }

    public void merge(GeneratedCode other) {
        if(other == null) return;

        if(other.html != null && !other.html.isEmpty()) {
            this.html += other.html + "\n";
        }

        if(other.css != null && !other.css.isEmpty()) {
            this.css += other.css + "\n";
        }

        if(other.js != null && !other.js.isEmpty()) {
            this.js += other.js + "\n";
        }
    }

//    public String generateFullHTMLPage() {
//        StringBuilder page = new StringBuilder();
//        page.append("<!DOCTYPE html>\n<html>\n<head>\n<meta charset='UTF-8'>\n");
//
//        if (this.css != null && !this.css.isEmpty()) {
//            page.append("<style>\n").append(this.css).append("</style>\n");
//        }
//
//        page.append("</head>\n<body>\n");
//
//        page.append(this.html).append("\n");
//
//        page.append("<script>\n");
//        if (this.js != null && !this.js.isEmpty()) {
//            page.append(this.js).append("\n");
//        }
//
//        page.append(
//                "const productList = document.querySelector(\".product-list\");\n" +
//                        "productList.innerHTML = \"\";"+
//                        "const details = document.querySelector(\".product-details\");\n" +
//                        "\n" +
//                        "products.forEach(product => {\n" +
//                        "    const item = document.createElement(\"div\");\n" +
//                        "    item.className = \"product-item\";\n" +
//                        "\n" +
//                        "    const img = document.createElement(\"img\");\n" +
//                        "    img.className = \"product-img\";\n" +
//                        "    img.src = product.src;\n" +
//                        "    img.alt = product.name;\n" +
//                        "\n" +
//                        "    const name = document.createElement(\"p\");\n" +
//                        "    name.className = \"product-name\";\n" +
//                        "    name.innerText = product.name;\n" +
//                        "\n" +
//                        "    item.appendChild(img);\n" +
//                        "    item.appendChild(name);\n" +
//                        "    productList.appendChild(item);\n" +
//                        "\n" +
//                        "    item.addEventListener(\"click\", () => selectProduct(product));\n" +
//                        "});\n" +
//                        "\n" +
//                        "function selectProduct(product) {\n" +
//                        "    details.style.display = \"block\";\n" +
//                        "    details.querySelector(\".product-title\").innerText = product.name;\n" +
//                        "    details.querySelector(\".product-details-img\").src = product.src;\n" +
//                        "    const desc = details.querySelectorAll(\".product-description\");\n" +
//                        "    desc[0].innerText = product.details;\n" +
//                        "    desc[1].innerText = product.price;\n" +
//                        "}\n"
//        );
//
//        page.append("</script>\n");
//        page.append("</body>\n</html>");
//        return page.toString();
//    }

    public String generateFullHTMLPage() {
        StringBuilder page = new StringBuilder();
        page.append("<!DOCTYPE html>\n<html>\n<head>\n<meta charset='UTF-8'>\n");

        if (this.css != null && !this.css.isEmpty()) {
            page.append("<style>\n").append(this.css).append("</style>\n");
        }

        page.append("</head>\n<body>\n");

        page.append(this.html).append("\n");

        page.append("<script>\n");
        if (this.js != null && !this.js.isEmpty()) {
            page.append(this.js).append("\n");
        }

        page.append(
                "const bookList = document.querySelector(\".book-list\");\n" +
                        "bookList.innerHTML = \"\";\n" +
                        "const details = document.querySelector(\".book-details\");\n" +
                        "\n" +
                        "books.forEach(book => {\n" +
                        "    const item = document.createElement(\"div\");\n" +
                        "    item.className = \"book-item\";\n" +
                        "\n" +
                        "    const img = document.createElement(\"img\");\n" +
                        "    img.className = \"book-img\";\n" +
                        "    img.src = book.cover;\n" +
                        "    img.alt = book.title;\n" +
                        "\n" +
                        "    const name = document.createElement(\"p\");\n" +
                        "    name.className = \"book-title\";\n" +
                        "    name.innerText = book.title;\n" +
                        "\n" +
                        "    item.appendChild(img);\n" +
                        "    item.appendChild(name);\n" +
                        "    bookList.appendChild(item);\n" +
                        "\n" +
                        "    item.addEventListener(\"click\", () => selectBook(book));\n" +
                        "});\n" +
                        "\n" +
                        "function selectBook(book) {\n" +
                        "    details.style.display = \"block\";\n" +
                        "    details.querySelector(\".book-title\").innerText = book.title;\n" +
                        "    details.querySelector(\".book-cover-img\").src = book.cover;\n" +
                        "    details.querySelector(\".book-author\").innerText = book.author;\n" +
                        "    const desc = details.querySelectorAll(\".book-description\");\n" +
                        "    desc[0].innerText = book.description;\n" +
                        "    details.querySelector(\".book-price\").innerText = book.price;\n" +
                        "}\n"
        );

        page.append("</script>\n");
        page.append("</body>\n</html>");
        return page.toString();
    }
}
