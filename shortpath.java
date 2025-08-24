public class shortpath {
    public static float t(String path){
        int x = 0;
        int y = 0;
         for(int i =0;i< path.length(); i++ ){
            char dir = path.charAt(i);
            if(dir == 'N'){
                y++;
            }
            else if(dir == 'S'){
                y--;


            }
            else if(dir == 'E'){
                x++;
            }
            else {
                x--;
            }
         }
         int X = x*x;
         int Y = y*y;
         return (float) Math.sqrt(Y+X);
    }
public static void main (String[] args) {
    String path = "NN";
    System.out.println(t(path));
}}
