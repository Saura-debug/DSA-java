public class digonalsum {

    public static int dignoalsum(int matrix[][]){
        int startrow = 0;
        int endrow = matrix.length -1;
        int startcol = 0; 
        int endcol = matrix[0].length -1;
        int sum = 0;
        while(startrow <= endrow && startcol <= endcol){
            int cell = matrix[startrow][startcol];                        
            sum +=cell;
            startrow ++;
            startcol ++;
        }
        

        return sum;

        

    }

    public static int second(int matrix[][]){
        int startrow = 0;
        int endrow = matrix.length -1;
        int startcol = 0; 
        int endcol = matrix[0].length -1;
        int sum = 0;

        while (startrow <= endrow && endcol >= startcol) {
            int cell = matrix[startrow][endcol];
            sum += cell;
            startrow++;
            endcol--;
            
        }
        return sum;

    }
    public static void main (String[] args) {
        int matrix[][] = {{2,6,9},{5,1,5},{7,6,2}};
        System.out.println((dignoalsum(matrix) + second(matrix)));

    }
}

// this code can be written in with O(n) complexity 
    

