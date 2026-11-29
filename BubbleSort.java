
public class BubbleSort {
    public static void BubbleSort(int arr[]){
        for(int turn =0;turn<arr.length;turn++){
            int swap=0;
            for(int i=0;i<arr.length-1-turn;i++){
                if(arr[i]>arr[i+1]){
                    int temp = arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;

                }
                
                
            }
            swap++;
            System.out.println(swap);
        }
        
         }
        public static void printarr(int arr[]){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[j]+" ");
            }
        }
   
    public static void main(String[] arr){
        int arr1[]={1,2,3,4,5};
        
        BubbleSort(arr1);
        printarr(arr1);


    }
}
