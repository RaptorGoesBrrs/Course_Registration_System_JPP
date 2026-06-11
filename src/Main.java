import Exceptions.*;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main {
    public static void main(String [] args){
    /// Initialization
    Scanner scanInput = new Scanner(System.in);

    String studentUsername = "";
    String[] availableCourses = {"Math","Gym","Science","Computer","Art"};
    String[] studentCourses = new String[availableCourses.length];

    boolean validName = false;
    boolean userWantToExit = false;
    int indexNumCounter = 0;
    String courseNameInput;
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

        System.out.printf("Welcome %S%n",(studentUsername.toUpperCase()));

    ///Loop  for the menu until the user exit; exception for
        while (!userWantToExit){
            try {
                System.out.printf("===== COURSE MENU =====%n");

                System.out.printf("1. Add Course\n" +
                        "2. View Courses\n" +
                        "3. Search Course\n" +
                        "4. Exit%n");
                System.out.printf("> ");
                int userSel = scanInput.nextInt();
                isSelAvailable(userSel);
                scanInput.nextLine();
                switch (userSel){
                    case 1:
                        if ((indexNumCounter+1)>availableCourses.length){
                            System.out.printf("--------------------%n");
                            System.out.printf("It's too full you cant add more course!%n");
                            break;
                        }else {
                            System.out.printf("--------------------%n");
                            System.out.printf("Input the course name%n");
                            System.out.printf("> ");
                            courseNameInput = scanInput.nextLine();
                            int courseNum = addCourse(courseNameInput,availableCourses);
                            studentCourses[indexNumCounter] = availableCourses[courseNum];
                            indexNumCounter++;
                            break;
                        }
                    case 2:
                        System.out.printf("--------------------%n");
                        outputAllCourses(studentCourses);
                        break;
                    case 3:
                        System.out.printf("--------------------%n");
                        System.out.printf("Input the course name%n");
                        System.out.printf("> ");
                        courseNameInput = scanInput.nextLine();
                        searchCourse(courseNameInput,availableCourses);
                        break;
                    case 4:
                        userWantToExit = true;
                        break;
                }
            }catch (NotAvailableCourse | NotAvailableSelException nae){
                System.out.println("Error: "+ nae.getMessage());
            }catch (InputMismatchException ime){
                System.out.println("Error: you didn't input an available selection");
                scanInput.nextLine();
            }
        }
        System.out.printf("Program ends here%n");
        scanInput.close();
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

    public static void isSelAvailable(int userSel)throws NotAvailableSelException{
        if (userSel != 1 && userSel != 2 && userSel != 3 && userSel !=4){
            throw new NotAvailableSelException("'"+userSel+"' is not an available selection");
        }
    }

    /**
     *
     * @param courseName
     * @param availableCourses
     * @return
     * @throws NotAvailableCourse
     */
    public static int addCourse (String courseName, String[] availableCourses)throws NotAvailableCourse{
            for (int i = 0; i < availableCourses.length; i++) {
                if (courseName.equalsIgnoreCase(availableCourses[i])) {
                    System.out.printf("'%s' has been added %n", availableCourses[i]);
                    return i;
                }
            }
            throw new NotAvailableCourse("'" + courseName + "' is not available! please input real course");

    }

    /**
     *
     * @param studentCourses
     */
    public static void outputAllCourses(String[] studentCourses) {
        for (int i = 0; i < studentCourses.length; i++){
            if (studentCourses[i] == null){
                System.out.printf("%d] Empty%n",(i+1));
            }else {
                System.out.printf("%d] %s%n",(i+1),studentCourses[i]);
            }
        }
    }

    /**
     *
     * @param courseName
     * @param availableCourses
     * @throws NotAvailableCourse
     */
    public static void searchCourse (String courseName, String[] availableCourses)throws NotAvailableCourse{

            for (int i = 0; i < availableCourses.length; i++) {
                if (courseName.equalsIgnoreCase(availableCourses[i])) {
                    System.out.printf("'%s' is available %n", availableCourses[i]);
                    break;
                } else if (availableCourses.length == (i+1)) {
                    throw new NotAvailableCourse("'" + courseName + "' is not available!");
                }

            }

    }
}