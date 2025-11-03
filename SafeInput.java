import java.util.Scanner;

public class SafeInput
{
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do
        {
            System.out.print("\n" +prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while(retString.length() == 0);

        return retString;
    }

    /**
     * @param pipe Scanner
     * @param prompt prompt to display
     * @return any int (bulletproofed)
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int ret = 0;
        boolean gotOne = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextInt())
            {
                ret = pipe.nextInt();
                pipe.nextLine(); // clear newline
                gotOne = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("Error: \"" + trash + "\" is not an integer. Try again.");
            }
        } while(!gotOne);
        return ret;
    }

    /**
     * @param pipe Scanner
     * @param prompt prompt to display
     * @return any double (bulletproofed)
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double ret = 0.0;
        boolean gotOne = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextDouble())
            {
                ret = pipe.nextDouble();
                pipe.nextLine(); // clear newline
                gotOne = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("Error: \"" + trash + "\" is not a double. Try again.");
            }
        } while(!gotOne);
        return ret;
    }

    /**
     * @param pipe Scanner
     * @param prompt prompt to display (method appends [low-high])
     * @param low inclusive low
     * @param high inclusive high
     * @return int in [low, high]
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int ret = 0;
        boolean gotOne = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if(pipe.hasNextInt())
            {
                ret = pipe.nextInt();
                pipe.nextLine();
                if(ret >= low && ret <= high)
                {
                    gotOne = true;
                }
                else
                {
                    System.out.println("Error: " + ret + " is not within range.");
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("Error: \"" + trash + "\" is not an integer. Try again.");
            }
        } while(!gotOne);
        return ret;
    }

    /**
     * @param pipe Scanner
     * @param prompt prompt to display (method appends [low-high])
     * @param low inclusive low
     * @param high inclusive high
     * @return double in [low, high]
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double ret = 0.0;
        boolean gotOne = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + "-" + high + "]: ");
            if(pipe.hasNextDouble())
            {
                ret = pipe.nextDouble();
                pipe.nextLine();
                if(ret >= low && ret <= high)
                {
                    gotOne = true;
                }
                else
                {
                    System.out.println("Error: " + ret + " is not within range.");
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("Error: \"" + trash + "\" is not a double. Try again.");
            }
        } while(!gotOne);
        return ret;
    }

    /**
     * @param pipe Scanner
     * @param prompt prompt to display
     * @return true for Y/y, false for N/n (loops until valid)
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response;
        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine().trim();
            if(response.equalsIgnoreCase("Y"))
            {
                return true;
            }
            else if(response.equalsIgnoreCase("N"))
            {
                return false;
            }
            else
            {
                System.out.println("Please enter Y or N.");
            }
        } while(true);
    }

    /**
     * @param pipe Scanner
     * @param prompt prompt to display
     * @param regEx Java regex string
     * @return string that matches regex
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String ret;
        do
        {
            System.out.print("\n" + prompt + ": ");
            ret = pipe.nextLine();
            if(ret.matches(regEx))
            {
                return ret;
            }
            else
            {
                System.out.println("Input does not match required pattern. Try again.");
            }
        } while(true);
    }

    /**
     * Create a pretty header that is always 60 chars wide and has 3 stars at each end of the middle line
     * @param msg message to center
     */
    public static void prettyHeader(String msg)
    {
        int width = 60;
        // top line
        for(int i = 0; i < width; i++) System.out.print('*');
        System.out.println();

        // middle
        String ends = "***";
        int innerWidth = width - (ends.length()*2); // space available for message
        // if message is too long, truncate
        String display = msg;
        if(display.length() > innerWidth) display = display.substring(0, innerWidth);

        int paddingTotal = innerWidth - display.length();
        int paddingLeft = paddingTotal / 2;
        int paddingRight = paddingTotal - paddingLeft;

        System.out.print(ends);
        for(int i = 0; i < paddingLeft; i++) System.out.print(' ');
        System.out.print(display);
        for(int i = 0; i < paddingRight; i++) System.out.print(' ');
        System.out.println(ends);

        // bottom line
        for(int i = 0; i < width; i++) System.out.print('*');
        System.out.println();
    }
}
