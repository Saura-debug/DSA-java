public class tranpose {
    public static void main(String args[]){
        int arr[][] = {{2,4,9,9}, {8,4,0,7}};
         int newrow = arr[0].length;
         int newcol = arr.length;
          int tranpose[][] = new int[newrow][newcol];
           for(int i =0; i<newrow; i++){
            for(int j =0; j<newcol; j++){
                tranpose[i][j] = arr[j][i];
            }
           }


           for(int i =0; i<newrow; i++){
            for(int j =0; j<newcol; j++){
                System.out.print(tranpose[i][j]);

            }
            System.out.println();
        }



    }
    
}
