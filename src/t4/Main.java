package t4;

public class Main {
    public static void main(String[] args) {
        Printable basicPrinter = new BasicPrinter();
        MultiFunctionDevice device = new MultiFunctionDevice();
        basicPrinter.print();
        device.print();
        device.scan();
        device.fax();
        ReportSaver reportSaver = new ReportSaver();
        reportSaver.save("report.txt", "Java Core & SOLID");
    }
}