package assignment1;
class E2 {
    private int x = 5;

    int getX() {
        return x;
    }
}

class F2 extends E2 {
    int x = 15;

    void print() {
        System.out.println(super.getX());  // prints parent x
    }
}

public class Test_11 {
    public static void main(String[] args) {
        F2 obj = new F2();
        obj.print();
    }
}