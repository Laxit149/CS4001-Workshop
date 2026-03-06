import java.util.Scanner;

public class GradeEvaluator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your grade: ");
        int grade = sc.nextInt();

        String result = (grade >= 40) ? "Pass" : "Fail";

        System.out.println("     Result     ");
        System.out.println("Grade:" + grade);
        System.out.println("Status:" + result);

        sc.close();
    }
}