import java.util.*;
public class Hash {
    public static void main(String args[]){
      HashSet <Integer> W = new HashSet<>();
      System.out.println(W.size());

        HashMap <String,Integer> hm = new HashMap<>();
        hm.put("Optimus prime", 2);
        hm.put("Ultramagnus", 2);
        hm.put("Wheel jack",3);
        hm.put("Bulkhead", 4);


       
        // System.out.println(hm.remove("Wheel jack"));
        //        System.out.println(hm);
     
        // hm.clear();
        //    System.out.println(hm.size());
        
// for (Map.Entry<String, Integer> entry : hm.entrySet()) {
//     System.out.println(entry.getKey() + " => " + entry.getValue());
// }
for (Map.Entry<String,Integer> entry : hm.entrySet()){
    System.out.println(entry.getKey());
    System.out.print(hm.size());
}   






    }
    
}
