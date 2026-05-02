package Array;

<<<<<<< HEAD
import java.util.Scanner;

public class Q_3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of input ");
        int n = sc.nextInt();

        int arr [] = new int [n];
        System.out.println("enter the array element");
        for(int i = 0;i<arr.length;i++){
             arr[i] = sc.nextInt();
        }
        System.out.println("find the number");
        int x = sc.nextInt();

        for(int i = 0;i<arr.length;i++){
            if(arr[i] == x){
                System.out.println(arr[i]);
            }
        }

    }
=======
public class Q_3 {
>>>>>>> c870940f6495c98bac226f4723abafc89912218b
}
