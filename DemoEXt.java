// User-defined Exception
class MyException extends Exception {
    MyException(String message) {
        super(message);
    }
}

public class DemoEXt {
    public static void main(String[] args) {

        int age = 16;

        try {
            if (age < 18) {
                throw new MyException("Age is less than 18");
            }

            System.out.println("Valid age");

        } catch (MyException e) {
            System.out.println(e.getMessage());
        }
    }
}