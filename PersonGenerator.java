import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator {

    public static void main(String[] args) {

        ArrayList<String> people = new ArrayList<String>();
        boolean done = false;
        Scanner in  = new Scanner(System.in);

        /*
        a. ID (a String)
        b. FirstName
        c. LastName
        d. Title (a string like Mr., Mrs., Ms., Dr., etc.)
        e. YearOfBirth (an int)
        */

        String ID = "";
        String FirstName = "";
        String LastName = "";
        String Title = "";
        int YOB = 0;

        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter your ID. [6 Digits]");


        } while (!done);
    }

}
