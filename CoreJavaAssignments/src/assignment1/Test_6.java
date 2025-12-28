package assignment1;
class Person {
}

class Student extends Person {
	public String toString() {
        return "I am a Student";
    }
}

public class Test_6 {

    public static void main(String[] args) {

        Student p = new Student();
        System.out.println(p);
    }
}