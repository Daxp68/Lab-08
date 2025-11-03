import java.util.Scanner;

public class DevTest
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        // Test getNonZeroLenString
        String s = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("You entered: \"" + s + "\"");

        // Test getInt
        int i = SafeInput.getInt(in, "Enter an integer");
        System.out.println("Int: " + i);

        // Test getDouble
        double d = SafeInput.getDouble(in, "Enter a double");
        System.out.println("Double: " + d);

        // Test getRangedInt
        int rint = SafeInput.getRangedInt(in, "Enter an int between", 1, 5);
        System.out.println("Ranged int: " + rint);

        // Test getRangedDouble
        double rdouble = SafeInput.getRangedDouble(in, "Enter a double between", 0.5, 2.5);
        System.out.println("Ranged double: " + rdouble);

        // Test getYNConfirm
        boolean y = SafeInput.getYNConfirm(in, "Do you want to continue?");
        System.out.println("Answer: " + y);

        // Test getRegExString (SSN pattern)
        String ssn = SafeInput.getRegExString(in, "Enter SSN (xxx-xx-xxxx)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN: " + ssn);

        // Test prettyHeader
        SafeInput.prettyHeader("Message Centered Here");
        in.close();
    }
}
