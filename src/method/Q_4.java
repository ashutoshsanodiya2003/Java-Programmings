package method;

<<<<<<< HEAD
import java.util.Scanner;

public class Q_4 {

    public static void calculateFactorial(int n) {
        int factorial = 1;

        for (int i = n; i >= 1; i--) {
            factorial = factorial * i;

        }
        System.out.println("number of factorial " + factorial);
    }


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        calculateFactorial(n);


    }
=======
public class Q_4 {
>>>>>>> c870940f6495c98bac226f4723abafc89912218b
}
