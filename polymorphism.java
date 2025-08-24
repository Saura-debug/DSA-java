public class polymorphism {
    
    public static void main(String args[]){
        fun bb = new fun();
       System.out.println(bb.sum(8,9));
       System.out.println(bb.sum(8,8,0));
         System.out.println( bb.sum((float) 2.5,(float)2.5));
      
       deer d = new deer();
       d.eat();

    }
    


}



class animal {
    void eat() {
        System.out.println("eat");
    }
}

class deer extends animal{
    void eat() {
        System.out.println("eat grass");
    }
}

class fun {
    int  sum(int a, int b ){
         return a+b;
    }
    float sum (float a, float b){
        return a+b;
    }
    int sum(int a, int b , int c){
        return a+b+c;
    }
}
