package access;

public class ObjectDemo implements Cloneable {

    final int num;
    String name;

    // Constructor
    public ObjectDemo(int num, String val) {
        this.num = num;
        this.name = val;
    }

    // HashCode
    @Override
    public int hashCode() {
        return num;
    }

    // Equals
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        ObjectDemo other = (ObjectDemo) obj;

        return this.num == other.num;
    }

    // Clone
    @Override
    public ObjectDemo clone()
            throws CloneNotSupportedException {

        return (ObjectDemo) super.clone();
    }

    // ToString
    @Override
    public String toString() {

        return "Number: " + num + ", Name: " + name;
    }

    public static void main(String[] args)
            throws CloneNotSupportedException {

        ObjectDemo obj = new ObjectDemo(35, "Saket");

        ObjectDemo obj2 = new ObjectDemo(45, "Shivani");

        ObjectDemo obj3 = obj2;

        ObjectDemo obj4 = new ObjectDemo(35, "Saket");

        // HashCode
        System.out.println("----- HashCode -----");

        System.out.println(obj.hashCode());
        System.out.println(obj2.hashCode());
        System.out.println(obj4.hashCode());

        // Reference Comparison
        System.out.println("----- Reference Comparison -----");

        System.out.println(obj == obj2);
        System.out.println(obj2 == obj3);
        System.out.println(obj == obj4);

        // Logical Comparison
        System.out.println("----- Equals -----");

        System.out.println(obj.equals(obj2));
        System.out.println(obj2.equals(obj3));
        System.out.println(obj.equals(obj4));

        // ToString
        System.out.println("----- ToString -----");

        System.out.println(obj);
        System.out.println(obj2);

        // Clone
        System.out.println("----- Clone -----");

        ObjectDemo obj5 = obj.clone();

        System.out.println(obj5);
        System.out.println(obj == obj5);
        System.out.println(obj.equals(obj5));

        // GetClass
        System.out.println("----- GetClass -----");

        System.out.println(obj.getClass());
        System.out.println(obj.getClass().getSimpleName());
    }
}