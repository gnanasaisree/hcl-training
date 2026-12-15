
class Person {
    protected String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Trainee extends Person {
    private String track;

    public Trainee(String name) {
        this(name, 22, "Java Fullstack"); // constructor chaining with this
    }

    public Trainee(String name, int age, String track) {
        super(name, age); // calling parent constructor with super
        this.track = track;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // calling parent method with super
        System.out.println("Track: " + track);
    }
}

public class OopConceptsDemo {
    public static void main(String[] args) {
        Trainee t1 = new Trainee("Ravi");
        Trainee t2 = new Trainee("Sneha", 24, "Java FS + React");
        t1.displayInfo();
        t2.displayInfo();
    }
}
