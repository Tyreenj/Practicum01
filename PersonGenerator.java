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

        String personRec = "";
        String ID = "";
        String FirstName = "";
        String LastName = "";
        String Title = "";
        int YOB = 0;

        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter your ID. [6 Digits]: ");
            FirstName = SafeInput.getNonZeroLenString(in, "Enter your First Name: ");
            LastName = SafeInput.getNonZeroLenString(in, "Enter your Last Name: ");
            Title = SafeInput.getNonZeroLenString(in, "Enter your Title. [Mr, Mrs, Ms, etc]: ");
            YOB = SafeInput.getRangedInt(in, "Enter your Year of Birth: ", 1000, 9999);

            personRec = ID + ", " + FirstName + ", " + LastName + ", " + Title + ", " + YOB;
            people.add(personRec);

            done = SafeInput.getYNConfirm(in, "Are you done?: ");

            for(String p: people) {
                System.out.println(p);
            }

        } while (!done);
    }

}
