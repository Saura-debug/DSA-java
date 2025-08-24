public class firstletterlarge {

    public static String toUpperCase(String name){
        StringBuilder sb = new StringBuilder(" ");
        sb.append(Character.toUpperCase(name.charAt(0)));

        for(int i = 1; i<name.length(); i++){
            if(name.charAt(i) ==  ' ' && i<name.length()-1){
                sb.append(name.charAt(i));
                i++;
                sb.append(Character.toUpperCase(name.charAt(i)));
            }
            else {
                sb.append(name.charAt(i));
            }
        }
        return sb.toString();

    }
    public static void main(String[] args){
        String name = "My name is sudhanshu pal";
         System.out.print(toUpperCase(name));

    } 
    
}
