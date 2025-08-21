
import java.util.Scanner;
abstract class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public abstract boolean login(String enteredUsername, String enteredPassword) throws IllegalArgumentException;
}

 class Admin extends User {
     public Admin(String username, String password) {
         super(username, password);
     }

     public boolean login(String enteredUsername, String enteredPassword) throws IllegalArgumentException {
         if (enteredUsername == null || enteredPassword == null) {
             throw new IllegalArgumentException("Username and password cannot be null.");
         }
         if (getUsername().equals(enteredUsername) && getPassword().equals(enteredPassword)) {
             System.out.println("Admin login successful!");
             return true;
         } else {
             System.out.println("Admin login failed: Incorrect credentials.");
             return false;
         }
     }
 }


class Editor extends User {
    public Editor(String username, String password) {
        super(username, password);
    }

    @Override
    public boolean login(String enteredUsername, String enteredPassword) throws IllegalArgumentException {
        if (enteredUsername == null || enteredPassword == null) {
            throw new IllegalArgumentException("Username and password cannot be null.");
        }
        if (getUsername().equals(enteredUsername) && getPassword().equals(enteredPassword)) {
            System.out.println("Editor login successful!");
            return true;
        } else {
            System.out.println("Editor login failed: Incorrect credentials.");
            return false;
        }
    }
}

 class Viewer extends User {
     public Viewer(String username, String password) {
         super(username, password);
     }


     public boolean login(String enteredUsername, String enteredPassword) throws IllegalArgumentException {
         if (enteredUsername == null || enteredPassword == null) {
             throw new IllegalArgumentException("Username and password cannot be null.");
         }
         if (getUsername().equals(enteredUsername) && getPassword().equals(enteredPassword)) {
             System.out.println("Viewer login successful!");
             return true;
         } else {
             System.out.println("Viewer login failed: Incorrect credentials.");
             return false;
         }
     }
 }

     public class UserLogin {
         public static void main(String[] args) {
             // Create user instances with pre-defined credentials
             User adminUser = new Admin("admin1", "adminpass");  //two ota parameter bhako le two ota haleko
             User editorUser = new Editor("editor1", "editpass");
             User viewerUser = new Viewer("viewer1", "viewpass");

             Scanner sc = new Scanner(System.in);

             // Testing Admin login
             System.out.println("\n--- Admin Login ---");
             System.out.print("Enter Admin username: ");
             String adminUsername = sc.nextLine();
             System.out.print("Enter Admin password: ");
             String adminPassword = sc.nextLine();
             adminUser.login(adminUsername, adminPassword);

             // Testing Editor login
             System.out.println("\n--- Editor Login ---");
             System.out.print("Enter Editor username: ");
             String editorUsername = sc.nextLine();
             System.out.print("Enter Editor password: ");
             String editorPassword = sc.nextLine();
             editorUser.login(editorUsername, editorPassword);

             // Test Viewer login
             System.out.println("\n--- Viewer Login ---");
             System.out.print("Enter Viewer username: ");
             String viewerUsername = sc.nextLine();
             System.out.print("Enter Viewer password: ");
             String viewerPassword = sc.nextLine();
             viewerUser.login(viewerUsername, viewerPassword);

             sc.close();
         }
     }



