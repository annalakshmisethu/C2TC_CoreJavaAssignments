package assignment1;
class A2 {
    int x = 15;
}

class B2 extends A2{
    int x = 20;

    public String toString() {
        //System.out.println(x);  
        return "x"+x;
    }
}
    public class Test_4{
    public static void main(String[] args) {
		B2 b = new B2();
		System.out.println(b.toString());
	}
}