package Pattern;

public class Pattern101row {
    public static void main(String[] args){
        int t=5;
        
        for(int i =0;i<=t;i++){
            for(int j=0;j<=i;j++){
                if(j%2==0 ){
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

/*output
 1
10
101
1010
10101
101010*/
