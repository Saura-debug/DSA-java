public class inheritance {
    public static void main(String args[]){
        dog s = new dog();
        s.eat();
        s.live();
        s.legs = 4;
       

    }
    
}

class animal {
    void eat(){
        System.out.println("eat");

    }

    void live(){
        System.out.println("exist");
    }
}
  class mamal extends animal {
    int legs; 
  }

  class dog  extends mamal {

  
    
  }

// class fish extends animal {

//     void swim() {
//         System.out.println("swim");
//     }
// }
