package Polymorphism;

public class Numbers {
    int sum(int a, int b)
    {
        System.out.println("Sum is :" + (a+b));
        return a+b;
    }

    int sum(int a, int b, int c)
    {
        System.out.println("Sum is :" + (a+b+c));
        return a+b+c;
    }

    public static void main(String[] args) {
        Numbers obj = new Numbers();
        obj.sum(2,5);
        obj.sum(1,5,9);
    }
}
