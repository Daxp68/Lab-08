import java.util.Scanner;

public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangedInt(in, "Enter birth year", 1950, 2015);
        int month = SafeInput.getRangedInt(in, "Enter birth month", 1, 12);

        int day;
        // group months to day limits: Feb 1-29, Apr/Jun/Sep/Nov -> 1-30, others 1-31
        switch(month)
        {
            case 2:
                day = SafeInput.getRangedInt(in, "Enter day of month", 1, 29);
                break;
            case 4: case 6: case 9: case 11:
            day = SafeInput.getRangedInt(in, "Enter day of month", 1, 30);
            break;
            default:
                day = SafeInput.getRangedInt(in, "Enter day of month", 1, 31);
                break;
        }

        int hour = SafeInput.getRangedInt(in, "Enter hour (1-24)", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter minutes (1-59)", 1, 59);

        System.out.printf("\nDate and Time of Birth: %04d-%02d-%02d %02d:%02d\n", year, month, day, hour, minute);
        in.close();
    }
}
