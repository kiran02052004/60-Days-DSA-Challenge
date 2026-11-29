import java.util.*;
public class Duplicate{
    public static void main(String[] args){
        int[] nums={11,3,3,4,2,65,87};
        boolean[] found= new boolean[nums.length];
        
        for(int i=0;i<nums.length;i++){
            if(found[i]==true){
                continue;
            }
            int count=1;
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count ++;
                    found[j]=true;

                }
               
            }
            System.out.println(nums[i]+" is repeated "+count+" times");
        }

    }
}