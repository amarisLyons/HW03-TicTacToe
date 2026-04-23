import java.util.Scanner;

public class SafeInput {

    /**
     *
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int retVal = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear the newline
                done = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You must enter an integer. You entered: " + trash);
            }
        } while (!done);

        return retVal;
    }
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retVal = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();
                done = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You must enter a double value. You entered: " + trash);
            }
        } while (!done);

        return retVal;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retVal = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear newline

                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter an integer in range [" + low + " - " + high + "]. You entered: " + retVal);
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You must enter an integer. You entered: " + trash);
            }
        } while (!done);

        return retVal;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retVal = 0;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                retVal = pipe.nextDouble();
                pipe.nextLine();

                if (retVal >= low && retVal <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a double in range [" + low + " - " + high + "]. You entered: " + retVal);
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You must enter a double value. You entered: " + trash);
            }
        } while (!done);

        return retVal;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String resp = "";
        boolean done = false;
        boolean retVal = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            resp = pipe.nextLine().trim();

            if (resp.equalsIgnoreCase("y") || resp.equalsIgnoreCase("yes"))
            {
                retVal = true;
                done = true;
            }
            else if (resp.equalsIgnoreCase("n") || resp.equalsIgnoreCase("no"))
            {
                retVal = false;
                done = true;
            }
            else
            {
                System.out.println("You must enter [Y/N] or yes/no. You entered: " + resp);
            }
        } while (!done);

        return retVal;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String retVal = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            retVal = pipe.nextLine();

            if (retVal.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("Input does not match the pattern: " + regEx);
            }
        } while (!done);

        return retVal;
    }
}
