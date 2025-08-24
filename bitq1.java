public class bitq1 {

    public static void oddeven(int n ){
        int bitmask = 1;
        if((n & bitmask)  == 1){
            System.out.println("you number is odd");

        }else {
            System.out.println("your name is even");
        }
    }

    public static int getbit(int a, int i ){
        int bitmask = (a<<i);
        if((bitmask & a)== 0){
            return 0;
        } else {
            return 1;
        }

    }

    public static int setbit(int a , int i){
        int bitwise = 1<<i;
        return a | bitwise;

    }


    public static int clearbit(int a, int i){
        int bitwise = ~(1<<i);
        return a & bitwise;




    }

    public static int clearlastithbit(int a , int i){
        int bitwise = ~0 <<i;
        return a & bitwise;

    }
    public static int updatebit(int a, int i , int newbit){
        a = clearbit(a, i);
        int bitmask = newbit<<i;
        return bitmask | a;
    }
    public static int clearbitbetween(int a, int i, int j ){
        int b = ((~0)<<(j+1));
        int c = (1<<i) - 1;
        int bitmaks = b|c;
        return a & bitmaks;   }
        public static boolean poweoftwo(int a){
            if((a&a-1)== 0){
                return true;
            } else {
                return false;
            }
        }

        public static int countsetbit(int a){
            int count =0;
            while(a>0) {
                if((a&1) != 0) {
                   count++;   
                }
                a = a>>1;
            }
            return count;
        }
        public static int fastexponential(int a , int n ){
            int ans = 1;
            while(a>0){
                if((n&1)!= 0){
                    ans = a*ans;

                }
                a = a*a;
               n =   (n>>1);
            }

            return ans;
        }
    public static void main(String args[]){
       System.out.println(updatebit(3, 1,0));
    }
    
}
