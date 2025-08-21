abstract class Account {
    protected String username;
    protected String password;

    public abstract void login();

    // Add setters and getters to allow for setting and retrieving credentials
    public void setCredentials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }
}

// Subclasses
class GoogleAccount extends Account {
    @Override
    public void login() {
        System.out.println("Logging into Google account with username: " + getUsername());
    }
}

class FacebookAccount extends Account {
    @Override
    public void login() {
        System.out.println("Logging into Facebook account with username: " + getUsername());
    }
}

class TwitterAccount extends Account {
    @Override
    public void login() {
        System.out.println("Logging into Twitter account with username: " + getUsername());
    }
}

public class AccountSystem {
    public static void main(String[] args) {
        // Create an object for each account type
        Account google = new GoogleAccount();
        google.setCredentials("user@gmail.com", "password123");
        google.login();

        Account facebook = new FacebookAccount();
        facebook.setCredentials("user123", "pass456");
        facebook.login();

        Account twitter = new TwitterAccount();
        twitter.setCredentials("@myhandle", "pass789");
        twitter.login();
    }
}