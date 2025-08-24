public class count {



    
    public static void main(String args[]){

        int a[] = {3,6,8,2,7,9};
         int max = Integer.MIN_VALUE;
        for(int i =0; i<a.length; i++){
            if(a[i]>max){
                max = a[i];
            }
             

        }
         

        int count[] = new int [max+1];


       for(int i = 0; i<a.length; i++){
          int temp = a[i];
          count[temp]++;
       }

        System.out.println(count);

        for(int i = 0; i<count.length; i++){
            int b = count[i];
           for(int j =0; j<a.length; j++){
            if(b>0){
                for(int k =0; k<= b; k++){
                    a[j] = i;
                }
            }
           }
          
        }
        System.out.println(a);
        
    
}
}
