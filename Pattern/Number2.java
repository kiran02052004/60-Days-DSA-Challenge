package Pattern;
import java.util.Scanner;
public class Number2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int t = sc. nextInt();

        for(int i=1;i<=t;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println();
        }
sc.close();

    }
}

/*Number2_output
1
22
333
4444
55555*/

 