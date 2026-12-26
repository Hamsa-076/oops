class product
{
    String name = "Ice Cream";
    double price = 80;
    int quantity = 5;
    double total_price;
    void display()
    {
        System.out.println("Product details are "+name+" "+price+" "+quantity);
    }
    void totalprice()
    {
        total_price = price * quantity;
        System.out.println("total price is "+total_price);
    }
    void offer()
    {
        if(price<=500)
        {
            System.out.println("total price after discount"+ (total_price - 100));
        }
        else
        {
            System.out.println("total price after discount"+ (total_price - 80));
        }
    }
}
public class Zepto {
    public static void main(String[] args) {
        product p1 = new product();
        p1.display();
        p1.totalprice();
        p1.offer();
    }
}
