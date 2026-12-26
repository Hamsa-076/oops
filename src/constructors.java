class car{
    String name;
    String color;
    String Regno;
    String price;
    car(String name,String color,String Regno,String price)//constructors with parameters//local variable
    {
        this.name = name;
        this.color = color;
        this.Regno = Regno;
        this.price = price;
    }
    void cardetails()
    {
        System.out.println(name+" "+color+" "+Regno+" "+price);
    }
}
public class constructors {
    public static void main(String[] args){
        car c1 = new car("Baleno","White","KA40BH8055","9lk");
        car c2 = new car("Cadillac","Black","KA40BH0001","6cr");
        c1.cardetails();
        c2.cardetails();
    }
}
