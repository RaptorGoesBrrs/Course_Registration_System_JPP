import Exceptions.*;
import java.util.Scanner;
public class Main {
    public static void main(String [] args){
    /// Initialization
    Scanner scanInput = new Scanner(System.in);

    String studentUsername = "";
    String[] availableCourses = {"Math","Gym","Science","Computer","Art"};
    String[] studentCourses = new String[availableCourses.length];

    boolean validName = false;
    boolean userWantToExit = false;

    /// Loop until username is valid; Exception if the user has a number on it
        while (!validName){
            try {
                System.out.printf("Input ur username%n");
                System.out.printf("> ");
                String usernameInput = scanInput.nextLine();
                isUsernameValid(usernameInput);
                validName = true;
            }catch (NotRealNameExcpetion e){
                System.out.printf("Error: %s%n",e.getMessage());
            }finally {
                System.out.printf("-----------------------%n");
            }
        }

        System.out.printf("Welcome %s",studentUsername.toUpperCase());

    ///Loop  for the menu until the user exit; exception for
    }

    /**
     *
     * @param username
     * @throws NotRealNameExcpetion
     */
    public static void isUsernameValid(String username)throws NotRealNameExcpetion{

        if (!username.matches("[a-zA-Z]+")){
            throw new NotRealNameExcpetion("'"+username+"' is not real name!");
        }
    }

    public static void 
}