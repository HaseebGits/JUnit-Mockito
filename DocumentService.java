public class DocumentService {
    private final Printer printer;

    public DocumentService(Printer printer) {
        this.printer = printer;
    }

    public void printDocument(String content) {
        printer.print(content);
    }
}
