package Pattern;

public class Pattern101 {
    public static void main(String[] args){
        int t=5;
        for(int i =0;i<=t;i++){
            for(int j=0;j<=i;j++){
                if(i%2==0){
                    System.out.print(1);
                }
                else{
                    System.out.print(0);
                }
            }
            System.out.println();
        }
    }

}
/* output 
1
00
111
0000
11111
000000*/
    