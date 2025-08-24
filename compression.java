public class compression {
    public static String compression(String raw){
        String naw = " " ;
        for(int i = 0; i<raw.length(); i++){
            Integer count = 1;
            while(i<raw.length()-1 && raw.charAt(i)== raw.charAt(i+1)){
                count ++;
                i++;
            }
            naw += raw.charAt(i);
            if(count>1){
                naw += count.toString();
            }


        }
        return naw;
    }
    public static void main(String args[]){
        String raw = "aaaabb";
        System.out.print(compression(raw));
    }
}