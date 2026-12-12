import java.util.Scanner;

public class Student {

    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age);
        }
    }

    public static void main(String[] args) {

        Student s = new Student();

        s.setAge(20);
        System.out.println("Age: " + s.getAge());

        s.setAge(-5);
        System.out.println("Age: " + s.getAge());
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter Age: ");
        int age = scn.nextInt();
        s.setAge(age);
        System.out.println("Age: " + s.getAge());

    }
}