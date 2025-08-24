public class interfac {

    public static void main(String args[]){
        king k = new king();
        k.moves();
        
    }
    
}

interface chess{
    public void moves();

}

  class queen implements chess {
      public void moves(){
        System.out.println("left,right,up,down,(all directions) ");
      }
  }

    class king  implements chess {
      public void moves(){
        System.out.println("left,right,up,down, one step only(all directions) ");
      }
  }

    class rook implements chess {
      public void moves(){
        System.out.println("left,right,up,down ");
      }
  }

      class horse implements chess {
      public void moves(){
        System.out.println("2 steps forword and one left and right ");
      }
  }