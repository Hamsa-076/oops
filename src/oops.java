class person
{
    String name = "Hamsa";
    int age = 21;
}
class dog
{
    String name = "Charlie";
    String color = "Brown";
}
public class oops {
    public static void main(String[] args) {
        person p1 = new person();
        System.out.println(p1.name);
        System.out.println(p1.age);
        dog d = new dog();
        System.out.println(d.name+" "+d.color);
    }

}
