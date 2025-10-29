package tdd.user;


public class User {
    String userName, password;
    String typeOfUser;


    public User(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public void setUserName(String userName) {
        if (userName.length() >= 4) this.userName = userName;
    }

    public void setPassword(String password) {
        if (password != null && password.length() >= 7 && password.length() <= 20)
            this.password = password;
    }
}
