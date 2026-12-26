package t4;

public class MultiFunctionDevice implements Printable, Scannable, Faxable {
    @Override
    public void print() {
        System.out.println("Multi Function Device print...");
    }

    @Override
    public void scan() {
        System.out.println("Multi Function Device scan...");
    }

    @Override
    public void fax() {
        System.out.println("Multi Function Device fax...");
    }
}
