package OOPS;

<<<<<<< HEAD
abstract class Phone {
    abstract void call();   // abstract method
}

class SmartPhone extends Phone {
    public void call() {
        System.out.println("I am calling here");
    }
}

public class Abstruction {
    public static void main(String[] args) {

        Phone p = new SmartPhone();  // ✅ correct
        p.call();

    }
}



//interface
=======
public class Abstruction {
}
>>>>>>> c870940f6495c98bac226f4723abafc89912218b
