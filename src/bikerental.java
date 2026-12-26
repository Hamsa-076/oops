class Rental
{
    String name;
    String proof;
    int days;
    double pricePerDay;
    double totalprice;
    Rental(String name,String proof,int days,double pricePerDay)
    {
        this.name = name;
        this.proof = proof;
        this.days= days;
        this.pricePerDay= pricePerDay;
    }
    void details()
    {
        System.out.println(name+" "+proof+" "+days+" "+pricePerDay);
    }
    void totalprice()
    {
        totalprice = days * pricePerDay;
        if(days>= 5)
        {
            double result =totalprice-days*(pricePerDay*0.10);
            System.out.println("Price after discount "+result);
        }
        else
        {
            System.out.println(totalprice);
        }
    }
}
public class bikerental {
    public static void main(String[] args) {
        Rental r1 = new Rental("Hamsa","Adhar",10,500);
        Rental r2 = new Rental("Deepika","Adhar",15,600);
        r1.details();
        r2.details();
        r1.totalprice();
    }
}
