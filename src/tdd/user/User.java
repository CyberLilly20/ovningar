package tdd.user;


public class User {
    private String userName, password;
    private String typeOfUser = "normal";
    private int loginCount;
    private int solidus;

    public User(String userName, String password) {
        this.userName = userName;
        this.password = password;
        //this.typeOfUser = "normal";
        this.loginCount = 0;
        this.solidus = 5;
    }

    public void login() {
        loginCount++;
        solidus++;
        if (loginCount == 20 && !getTypeOfUser().equals("gold member")) {
            typeOfUser = "gold member";
            solidus += 20;

        }
    }

    public boolean withdrawSolidus(int amount) {
        if (amount <= solidus) {
            solidus -= amount;
            return true;
        }
        return false;
    }

    public boolean buyMerch(String item) {
        int cost = switch (item.toLowerCase()) {
            case "hoodie" -> 20;
            case "t-shirt" -> 15;
            case "stickers" -> 5;
            default -> -1;
        };
        if (cost > 0 && solidus >= cost) {
            solidus -= cost;
            return true;
        }
        return false;
    }


    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getTypeOfUser() {
        return typeOfUser;
    }

    public int getLoginCount() {
        return loginCount;
    }

    public int getSolidus() {
        return solidus;
    }

    public void setUserName(String userName) {
        if (userName.length() >= 4) this.userName = userName;
    }

    public void setPassword(String password) {
        if (password != null &&
                password.length() >= 7 &&
                password.length() <= 20 &&
                password.matches(".*[a-z].*") &&
                password.matches(".*[A-Z].*") &&
                password.matches(".*[!$#&].*")) {

            this.password = password;
        }
    }

    public void setTypeOfUser(String typeOfUser) {
        if (typeOfUser.equals("normal") ||
                typeOfUser.equals("admin") ||
                typeOfUser.equals("super") ||
                typeOfUser.equals("gold member")) {
            this.typeOfUser = typeOfUser;
        }
    }


}
