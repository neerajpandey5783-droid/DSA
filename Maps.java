import java.util.HashMap;
public class Maps {
    public static void main(String[]args){
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Raghav",25); map.put("Abhinav",35); map.put("vivek",17);// add ke liye use karte hai
        map.put("Deepika",25);
        System.out.println(map+" "+map.size());
        System.out.println(map.remove("vivek"));
        System.out.println(map+" "+map.size());
        System.out.println(map.get("Raghav"));
        map.put("Deepika",20);
        System.out.println(map+" "+map.size());
        System.out.println(map.containsKey("vivek"));// search karne ke liye hote hai
    }
    
}
