public class abstractinput {

    public static void main(String args[]){
        dog tommy = new dog();
        tommy.eat();
        tommy.walk();

        germanshephord german = new germanshephord();
        System.out.println(tommy.color);



    }
    
}




abstract class  animal 
{  String color;
    void eat(){
        System.out.println("yes we all alnimals do one thing same and that is eating ");

    }

    animal(){
        color = "brown";  
    }
    abstract void walk();

    
}


class dog extends animal {
    
     void walk() {
        System.out.println("Hii i am tommy and have four legs");
       
         
         
     } 
     
     void changecolor (){
        color = "dark brown";
     }
     dog(){
        System.out.println("wow, this dog is also doing his wor");
     }
}

class germanshephord extends dog {
    germanshephord(){
        System.out.println("i am the best dog you have ever seen");
    }
}
