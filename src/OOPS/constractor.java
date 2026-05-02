package OOPS;

<<<<<<< HEAD
class Student{
    String name;
    int age;

    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }

//    there are three types of constructor
//    Perametalized constructor
//    Non Perametalized constructor
//    default constructor

//    for ex = non perametalized

    Student(){
        System.out.println("constructor called");
    }

//    for ex = perametalized

    Student(String name,int age){
this.name = name;
this.age = age;
    }
}


public class constractor {
    public static void main(String[] args) {

        Student s1 = new Student("ashutosh",24);

        s1.printInfo();



    }
=======
public class constractor {
>>>>>>> c870940f6495c98bac226f4723abafc89912218b
}
