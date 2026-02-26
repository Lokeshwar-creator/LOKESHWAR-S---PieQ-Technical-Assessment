multiple inheritance in java
class A
{
    void display()
    {
        System.out.println("Hello from class A");
    }
}
class B
{
    void display()
    {
        System.out.println("Hello from class B");
    }
}
class C extends A,B
{
    void display()
    {
        System.out.println("Hello from class C");
    }
}
multiple inheritance defines a class that inherits from more than one class.
not supported because of diamond problem.