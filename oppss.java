public class oppss {
    public static void main(String args[]){
        pen p = new pen("lala");
        System.out.println(p.color);

    }

    
}

class pen {
    String color;
    int tip;

    pen (String wow){
        color = wow;
    }
}


