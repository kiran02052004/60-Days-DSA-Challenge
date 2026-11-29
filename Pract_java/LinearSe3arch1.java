

public class LinearSe3arch1 {
    public static String linearSearch(String menu[],String key){
        for(int i=0;i<menu.length;i++){
            if(menu[i]==key){
                return key;
            }

        }
        return null;
    
        
}
public static void main(String[] args) {
    String menu[]={"dosa","cake","poha","panipuri","momose"};
    String key="cake";
    String index = linearSearch(menu, key);
    if(key==null){
        System.out.println("KEY is not found");
    }else{
        System.out.println("KEY is found :"+index);

    }

}
}
