public class newcons {
  public static void main(String args[]){
    Student s1 = new Student();
    s1.Name = "sudhanshu pal";
    s1.Roll = 2423;
    s1.Password = "xyz";
    s1.marks[0] = 35;
    s1.marks[1] = 55;
    s1.marks[2] = 78;
      Student s2 = new Student(s1);
      s2.Password = "llll";
      s1.marks[2] = 100;
      for(int i = 0; i<3; i++){
        System.out.println(s2.marks[i]);
      }
    
    

  }





}

class Student {
    String Name; 
    int Roll; 
    String Password;
    int  marks[];

   Student(Student s1){
    this.Name = s1.Name;
      this.Roll = s1.Roll;
      marks = new int[3];
      for(int i = 0; i<marks.length; i++){
        this.marks[i] = s1.marks[i];
      }

      


   }
   Student(){
    marks = new int[3];

   }

    // Student(String name ){
    //     Name = name;

    // }
    // Student(int roll){
    //     Roll = roll;

    // }
}