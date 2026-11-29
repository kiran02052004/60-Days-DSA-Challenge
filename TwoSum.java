public class TwoSum {
    public static void main(String[] args){
        int[] arr ={2,5,6,7};
        int target=9;
        int left=0;
        int right=arr.length-1;
        while(left<right){
            int sum =arr[left]+arr[right];
            if(target==sum){
                System.out.println(left+" "+right);
                break;
            }
            else if(sum<target){
                left++;
                
            }
            else{
                right --;
            }
        }
    }
}
