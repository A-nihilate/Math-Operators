public class mathStuff {
    static void main() {
        int a = 0;
        int b = 0;
        int c = 0;

        //Adition

        a = 10;
        b = 5;

        c = a + b;
        IO.println("A + B = " + c);
        a += b;
        IO.println("A + B = " + a);

        //fun fact, you can do this
        a = 10;
        IO.println("A + B = " + (a + b) + "\n");//breakin the line with \n

        //Subtraction

        c = a - b;
        IO.println("A - B = " + c);
        a -= b;
        IO.println("A - B = " + a);

        //This also apllies here and in every other one
        a = 10;
        IO.println("A + B = " + (a - b) + "\n");

        //Multiplication

        c = a * b;
        IO.println("A - B = " + c);
        a *= b;
        IO.println("A - B = " + a + "\n");

        //Division

        c = a / b;
        IO.println("A - B = " + c);
        a /= b;
        IO.println("A - B = " + a + "\n");

        //Remainder
        b = 3;
        c = a % b;
        IO.println("A - B = " + c);
        a %= b;
        IO.println("A - B = " + a + "\n");

        //Comparison
        boolean hai = false;
        hai = a > b;
        IO.println("A > B is "+hai);
        hai = a == a;
        IO.println("A = A is "+hai);
        hai = b > a;
        IO.println("B > A is "+hai);
    }
}
