public class Printer implements PrinterInter {
    @Override
    public void print(String message) {
        System.out.println("Printing..." + message);
    }
}
