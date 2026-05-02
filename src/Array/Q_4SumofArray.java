<<<<<<< HEAD
//package Array;
//
//public class Q_4SumofArray {
//    public static void main(String[] args) {
//
//        int arr[] = {1,2,3};
//
//        int sum = 0;
//
//        for(int i = 0;i<arr.length;i++){
//            sum =  sum+arr[i];
//
//        }
//
//        System.out.println(sum);
//    }
//}

package Array;
//public class Q_4SumofArray {
//    public static void main(String[] args) {
//
//        int arr[] = {10,25,30,7,18};
//
//        int max = arr[0];
//              int min = arr[0];
//
//              for(int i=0;i<arr.length;i++){
//                  if(arr[i]>max){
//                      max = arr[i];
//                  }
//                  if(arr[i]<min){
//                      min = arr[i];
//                  }
//
//
//              }
//        System.out.println(max);
//        System.out.println(min);
//
//    }
//}
//


//public class Q_4SumofArray {
//    public static void main(String[] args) {
//
//        int arr[] = {10, 20, 30, 40};
//
//        for (int i = arr.length - 1; i >= 0; i--) {
//            System.out.println(arr[i] + " ");
//        }
//
//    }
//}

public class Q_4SumofArray {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5};

        int even = 0;
        int odd = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i]%2 == 0) {
                even++;

            }else {
                odd++;
            }



        }

        System.out.println("even = "+ even);
        System.out.println("odd = "+ odd);
    }

}

=======
package Array;

public class Q_4SumofArray {
}
>>>>>>> c870940f6495c98bac226f4723abafc89912218b
