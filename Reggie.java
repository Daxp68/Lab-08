import java.util.Scanner;

public class Reggie
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        // SSN
        String ssn = SafeInput.getRegExString(in, "Enter SSN (xxx-xx-xxxx)", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("SSN accepted: " + ssn);

        // M number
        String mnum = SafeInput.getRegExString(in, "Enter UC M number (M#####)", "^(M|m)\\d{5}$");
        System.out.println("M number accepted: " + mnum);

        // Menu choice
        String choice = SafeInput.getRegExString(in, "Enter menu choice (O,S,V,Q)", "^[OoSsVvQq]$");
        System.out.println("Menu choice accepted: " + choice.toUpperCase());

        in.close();
    }
}
