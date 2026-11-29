class ArrayExample{
    void demoArray(){
        int[] array = new int[4];
        float[] wei = new float[4];
        array[0]=17;
        array[1]=28;
        array[2]=37;
        array[3]=90;
        for(int i=0;i<=array.length;i++){
            System.out.println(array[i]);
        }
    }
}
public class Array_practice{
    public static void main(String args[]){
        ArrayExample obj = new ArrayExample();
        obj.demoArray();
        
    }
}