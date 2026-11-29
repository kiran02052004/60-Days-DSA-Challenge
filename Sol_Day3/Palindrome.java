package Sol_Day3;

public class Palindrome {
    public static void main(String[] args) {
        int n =5;
        // for(int i=0;i<=n;i++){
        //     for(int j=1;j<=n-i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
            for(int i=0;i<=n;i++){
                for(int j =1;j<=n-i;j++){
                    System.out.print(j);


                }
                System.out.println();
            }

        // int original =n;
        // int reversedNumber = 0;
        // while(n !=0){
        //     int digit = n%10;
        //     reversedNumber =reversedNumber*10+digit;
        //     n =n/10;
        // }
        // if (reversedNumber == original) {
        //     System.out.println(" is a palindrome.");
        // } else {
        //     System.out.println( " is not a palindrome.");
        // }
        // int sum=0;
        // while(n!=0){
        //     int rem = n%10;
        //     sum +=rem;
        //     n = n/10;

        // }
        // System.out.println(sum);
    }
}
