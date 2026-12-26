class bus
{
    String name ;
    String gender;
    String source;
    String destination;
    String date;
    double price;
    bus(String name,String gender,String source,String destination,String date,double price)
    {
        this.name=name;
        this.gender=gender;
        this.source=source;
        this.destination=destination;
        this.date=date;
        this.price=price;
    }
    void details()
    {
        System.out.println(name+" "+gender+" "+source+" to "+destination+" "+date+" "+price);
    }
    void checkRoute() {
        if (source != destination) {
            System.out.println("Valid route");
        } else {
            System.out.println("InValid route");
        }
    }
}
public class busbooking {
    public static void main(String[] args){
        bus b1 = new bus("Deepika","Female","Bengaluru","Udupi","March 20",1500);
        bus b2 = new bus("Hamsa","Female","Bengaluru","Mandya","March 21",1200);
        b1.details();
        b1.checkRoute();
        b2.details();
        b2.checkRoute();
    }
}
