class Person{
    String name;
    int age;
}

public class HeapRefTest {
     public static void main(String[] args){
    Person p1 = new Person();
    p1.name = "민수";
    p1.age = 21;

    Person p2 = p1;
    p2.age=22;

    rename(p1,"준호");

    System.out.println("p1.name ="+p1.name + ", p1.age = "+p1.age);
    System.out.println("p2.name ="+p2.name + ", p2.age = "+p2.age);
    }
    static void rename(Person target, String newName){
        target.name=newName;
    }
}