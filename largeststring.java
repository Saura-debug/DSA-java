public class largeststring {

    public static String large(String arr[],String largest) {
        for(int i = 1; i<arr.length; i++){
            if(largest.compareTo(arr[i])<0){
               largest = arr[i];
            }
        }
        return largest;
    }
    public static void main (String args []){
        String arr [] = {"mango", "apple", "banana"};
        String largest = "mango";
       System.out.println( large(arr, largest));
    }
    
}
// time complexity O(x*n);