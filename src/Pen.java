
class Pen_Info{
    String color;
    String type;
     public void get_Info(String color, String type){
        this.color=color;
        this.type=type;
     }
     public void print_Info()
     {
         System.out.println(this.color);
         System.out.println(this.type);
     }

}
public class Pen
{
    public static void main(String[] args) {
       Pen_Info obj=new Pen_Info();
       obj.color ="blue";
       obj.type="gel";

       obj.print_Info();

    }
}