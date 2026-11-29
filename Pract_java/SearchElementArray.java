public class SearchElementArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 33, 4, 5};
        int search=4;
        boolean found =false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                found=true;
                break;
            }
        }
        if(found){
            System.out.println("Element found "+search);
        }
        else{
            System.out.println("-1");
        }
    }
    
}
