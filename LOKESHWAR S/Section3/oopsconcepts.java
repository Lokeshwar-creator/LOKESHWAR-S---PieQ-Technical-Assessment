Oops concepts in java
uses classes and objects to model real world entities and their interactions.
Encapsulation: bundling data and methods that operate on that data within a single unit (class) and restricting access to some of the object's components.
Inheritance: Parent-child relationship between classes
child class inherits properties and behaviors of parent class

Polymorphism: ability of an object to take on many forms. It allows objects of different classes to be treated as objects of a common superclass.   
Abstraction: hiding the implementation details and showing only the essential features of an object.

//Example of encapsulation
class A
{
    private int data;
    public void setData(int data)
    {
        this.data=data;
    }
    public int getData()
    {
        return data;
    }
}


//Example of inheritance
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

Example of polymorphism
class add
{
    int add(int a,int b)
    {
        return a+b;
    }
    double add(double a,double b)
    {
        return a+b;
    }
}