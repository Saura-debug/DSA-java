import java.util.*;
public class assign2darray {


    public static void main(String args[]){
    //      int arr[][] = {{4,7,8},{8,8,7}};
    //      int num = 0;

    // for(int i =0; i<arr.length; i++){
    //     for(int j =0; j<arr[0].length; j++){
    //         if(arr[i][j] == 7){
    //            num++;
    //         }
    //     }
    // }

    // System.out.println(num);
    Scanner sc = new Scanner(System.in);
    // length of the array
    int sumofsecondarray = 0;
    int rowlength = sc.nextInt();
    int collength = sc.nextInt();
    int arr[][] = new int[3][3];
    for(int i = 0; i<rowlength; i++){
        for(int j =0; j<collength; j++){
            arr[i][j] = sc.nextInt();
        }
    };
    for(int j =1; j<=1; j++){
        for(int k =0; k<collength; k++){
            sumofsecondarray +=arr[j][k];

            // for efficient answer we can solve it by using only one loop  by iterating in length only while keeping the row constant [1];
        }
    }

    System.out.println(sumofsecondarray);









    

    }
   
}
