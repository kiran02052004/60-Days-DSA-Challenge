package Pattern;
import java.util.*;

public class Number1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");

        int t = sc.nextInt();
        for(int i=0;i<=t;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();

        }
sc.close();
    }

    
}
// Number Pattern1
// 1
// 12
// 123
// 1234
// 12345
