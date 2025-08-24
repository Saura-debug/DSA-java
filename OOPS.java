public class OOPS {
    public static void main(String args[]){
        pen p = new pen();
         p.updatcolor("white");
       System.out.println(p.color);

       bankaccount account = new bankaccount();
       account.changepassword("what");
       System.out.println(account.getpassword());
       account.setpassword("raja");
         System.out.println(account.getpassword());


       
      

    }
    
}


class bankaccount {
   private  String username;
  private String password; 
   void changepassword(String news){
    password = news;
   }
   void setpassword(String foe){
    this.password = foe;
   }

   String getpassword() {
    return this.password;
   }
}

class pen {
  String color;
  int Tip;
   void updatcolor(String newcolor) {
    color = newcolor;
   }

   void updatetip(int newtip){
    Tip = newtip;
   }


}
