public class recursionbasic {
    public static void number(int n ){
        if(n == 1){
            System.out.println(1);
            return;
        }
        System.out.println(n);
        number(n-1);
    }

    public static void printinc(int n){
        if(n==1){
            System.out.print(n);
            return;
        }
        printinc(n-1);
        System.out.print(n);

    }

    public static int fib(int n ){
        if(n<2){
            return n;
        }
        return fib(n-1) + fib(n-2);

    }
    public static void main (String[] args){

       fib(6);

    }
     
    
}
