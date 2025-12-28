package assignment1;
class A3 {
    void display() {
        System.out.println("A display");
    }
}

class B3 extends A3 {

    void show() {
        System.out.println("B display");
    }
}
public class Test_5{
    public static void main(String[] args) {
        B3 obj = new B3();
        obj.display(); 
        obj.show();    
    }
}