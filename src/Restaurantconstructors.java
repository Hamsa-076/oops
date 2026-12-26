class restaurant
{
    String restname;
    String category;
    String dishname;
    String paymentmode;
    String address;
    int quality;
    double price;
    restaurant(String restname,String category,String dishname,String paymentmode,String address,int quality,double price)
    {
        this.restname=restname;
        this.category=category;
        this.dishname=dishname;
        this.paymentmode=paymentmode;
        this.address=address;
        this.quality=quality;
        this.price=price;
    }
    void details()
    {
        System.out.println(restname+" "+category+" "+dishname+" "+paymentmode+" "+address+" "+quality+" "+price);
    }
    void review()
    {
        if(quality >= 5)
        {
            System.out.println("Excellent restaurant!!");
        }
        else if(quality >= 4)
        {
            System.out.println("Good restaurant!!");
        }
        else if(quality >= 3)
        {
            System.out.println("Average restaurant....");
        }
        else
        {
            System.out.println("Poor restaurant....;");
        }
    }
}
public class Restaurantconstructors {
    public static void main(String[] args){
        restaurant r1 = new restaurant("Nandana Palace","South Indian","Dosa","UPI","Bangalore",5, 120);
        restaurant r2 = new restaurant("Empire","Non-Veg","Chicken Biryani","Cash","Bangalore",4,250);
        r1.details();
        r1.review();
        r2.details();
        r2.review();

    }
}
