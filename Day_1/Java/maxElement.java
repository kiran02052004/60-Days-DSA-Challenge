import java.util.*;
import java.util.Arrays;
public class maxElement {
    public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Give number of elements in the array:");
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         System.out.println("Enter elemens of the array:");
//         for (int i = 0; i < arr.length; i++) {
//             arr[i] = sc.nextInt();
//         }
//         int max = arr[0];
//         for (int i = 0; i < arr.length; i++) {
//             if (max < arr[i]) {
//                 max = arr[i];
//             }
//         }
//         System.out.println("Max Element: " + max);
//         sc.close();

//     }

// }
        // Array Practice
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n= sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
            
        }
        System.out.println(Arrays.toString(arr));
        

    }
    
    
}


