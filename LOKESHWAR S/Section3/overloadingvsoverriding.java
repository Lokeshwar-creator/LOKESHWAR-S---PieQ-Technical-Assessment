Overloading vs Overriding in Java
Overloading-Same method name but different parameters
Overriding-Same method name and same parameters but different implementation

Example of overloading
class A
{
    void display()
    {
        System.out.println("Hello");
    }
    void display(int a)
    {
        System.out.println("Hello "+a);
    }
}


Example of overriding
class A
{
    void display()
    {
        System.out.println("Hello");
    }
}       
class B extends A
{
    void display()
    {
        System.out.println("Hello from B");
    }
}
class Main
{
    public static void main(String[]args)
    {
        A a=new A();
        a.display(); // Hello
        B b=new B();
        b.display(); // Hello from B
    }
}