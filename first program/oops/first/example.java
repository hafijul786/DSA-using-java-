public class example{
 public static void main(String[] args) {
    Pen p1=new Pen();
    p1.setColor("Blue");
    System.out.println("the color of Pen is="+p1.color);
    p1.setTip(p1.tip);
    System.out.println(p1.tip);
 }
}
class Pen{
    //properties

    String color;
    int tip;

    void setColor(String newColor){
        color=newColor;

    }
    Void setTip(int newTip){
        tip=newTip;
    }
}
class Student{
    String naame;
    int age;
    float percentage;

    void calcPercentage(int phy,int che,int math){
        percentage=(phy+che+math);
    }

}