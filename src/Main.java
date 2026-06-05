class Student
{
    int id;
     String name;
     Student (int x, String s1)
     {
         id=x;
         name=s1;
     }
     @Override
     public int CompareTo(Student S)
     {
         if(this.id==S.id)
         {
             return 0;
         }
         else if(this.id>S.id)
         {
             return -1;
         }
         else
         {
             return 1;
         }
     }
}
public class Main
{
    public static void main(String[] args)
    {
        Student s1 = new Student(1,"Sam");
        Student s2 = new Student(2,"Sam");
        System.out.println(s1.CompareTo(s2));
    }
}