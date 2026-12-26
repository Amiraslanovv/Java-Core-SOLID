package t10;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));
        System.out.println(calc.add(2, 3, 4));
        System.out.println(calc.add(2.5, 3.5));

        Calculator sciCalc = new ScientificCalculator();
        System.out.println("Scientific Calculator result: "+sciCalc.add(5, 7));
    }
}