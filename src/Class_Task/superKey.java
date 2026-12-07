package Class_Task;

class parent {
    String name;

    parent(String name) {
        this.name = name;
    }
    void print() {
        System.out.println("this is a parent class");
    }
}
class child extends parent {
    int age;

    child(String name, int age) {
       // this.name = name;
        super(name);
        this.age = age;
    }
    @Override
    void print() {
        System.out.println("this is a child class");
    }
}
public class superKey {
    public static void main(String[] args) {
        child c = new child("fahim",20);
        System.out.println(c.name + " " + c.age);
    }

}
