class java
{
    public void greet()// method declaration
    {
        System.out.println("Hello Rakshitha");
    }
    public void add(int a, int b)
    {
        System.out.println(a+b);//parameters
    }
    public int sub(int a, int b)
    {
            return a + b;
    }
}
public class declaremethods {
    public static void main(String[] args)
        {
            java obj1=new java();//method call
            obj1.greet();
            obj1.add(11,10);// arguments
            System.out.println(obj1.sub(8,9));
        }
}
