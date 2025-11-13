import java.util.*;
class SetB02{
    public static void main(String arg[]){
        HashMap<Integer,String> map = new HashMap<>();
        map.put(50, "Fifty");
        map.put(7, "Seven");
        map.put(22, "TwentyTwo");
        map.put(3, "Three");

        System.out.println("Before Sorting: "+map);

        TreeMap<Integer,String> ts = new TreeMap<>(map);
        System.out.println("After Sorting: "+ts);
    }
}