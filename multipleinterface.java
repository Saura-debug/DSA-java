public class multipleinterface {
    public static void main (String args[]){
        bear babu = new bear();
        babu.flesh();
        babu.plant();

    }
    
}

 interface carnivore {
    public void flesh();

 }
 
 interface herbivore  {
    public void plant();
 }


 class bear implements herbivore,carnivore{
   public void flesh(){
  System.out.println("yeah i eat flesh");
    }
    public void plant(){
        System.out.println("yeah i eat plants too");
    }
 }
