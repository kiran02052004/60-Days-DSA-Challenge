import java.util.*;
public class ArrayList_practice {
    public static  void main(String[] args){

        ArrayList<String> arraylistname= new ArrayList<>();
        arraylistname.add("Kiran");
        arraylistname.add("bhumi");
        arraylistname.add("Yash");
        System.out.println(arraylistname);
        System.out.println("Size : "+arraylistname.size());
        System.out.println("isEmpty : "+arraylistname.isEmpty());
        System.out.println("Contains : "+arraylistname.contains("bhumi"));
        System.out.println("Element at index 1 : "+arraylistname.get(1));
        System.out.println("Rmove at index 0:"+arraylistname.remove(0));
        System.out.println("After removing element at index 0 : "+arraylistname);
        
        System.out.println(arraylistname.size());
        arraylistname.add(1,"sakshi");
        System.out.println("After adding element at index 1 : "+arraylistname);

        ArrayList<Integer> integerlist1 = new ArrayList<>();
        integerlist1.add(1);
        integerlist1.add(10);
        integerlist1.add(30);
        ArrayList<Integer> integerlist2 = new ArrayList<>();
        integerlist2.add(210);
        integerlist2.add(220);
        integerlist2.add(230);

        System.out.println(integerlist1);
        integerlist1.addAll(integerlist2);
        System.out.println("After adding integerlist to arraylistname : "+integerlist1);

        System.out.println(integerlist1.remove(1));
        System.out.println(integerlist1.remove(Integer.valueOf(1)));
        System.out.println("After removing :"+integerlist1);





    }
}
