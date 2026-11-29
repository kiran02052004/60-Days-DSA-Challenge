public class MaxSubArray {
    
    public static void subArray(int numbers[]){
        int currSum =0;
        int maxSum=Integer.MIN_VALUE;

        // int sum=0;
        for(int i =0;i<numbers.length;i++){
            int start=i;
            for(int j=i;j<numbers.length;j++){
                int end =j;
                currSum =0;
                for(int k=start;k<=end;k++){
                    System.out.print(numbers[k]+" ");
                    currSum += numbers[k];
                    
                }
                System.out.println(" Max Sum of SubArry "+maxSum);
                if(maxSum <currSum){
                    maxSum =currSum;
                }
                // sum +=numbers[i];
                
                // System.out.println("Total Sum of SubArry "+sum);
                // ts++;
            }
            // System.out.println();
            
        }
        
        
    }
    public static void main(String[] args) {
        int numbers[] ={2, 4, -6, 8, -10, 12, -14};
      subArray(numbers);
    }
}

