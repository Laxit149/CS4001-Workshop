public class MathOperations {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        int arithmetic = a + b;
        System.out.println("Arithmetic: " + arithmetic);

        int x = 5;
        x++;
        System.out.println("Unary: " + x);

        int c = 10;
        c += 5;
        System.out.println("Assignment: " + c);

        boolean relational = a > b;
        System.out.println("Relational: " + relational);

        boolean logical = (a > b && b > 0);
        System.out.println("Logical: " + logical);

        String result = (a > b) ? "True" : "False";
        System.out.println("Ternary: " + result);
    }
}