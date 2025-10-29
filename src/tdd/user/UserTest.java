package tdd.user;
//Junit5

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    void testOFUser() {
        User myUser = new User("Liljana", "password123");
    }

    @Test
    void testSetUserNameTo5Chars() {
        User myUser = new User("Liljana", "password123");
        myUser.setUserName("Lilly");
        assertEquals("Lilly", myUser.getUserName());
    }

    @Test
    void testSetUserNameTo3Chars() {
        User myUser = new User("Liljana", "password123");
        myUser.setUserName("Åsa");
        assertEquals("Liljana", myUser.getUserName());

    }

    @Test
    void testSetUserNameTo4Chars() {
        User myUser = new User("Liljana", "password123");
        myUser.setUserName("Olle");
        assertEquals("Olle", myUser.getUserName());

    }

    @Test
    void testPasswordUpdate() {
        User myUser = new User("Liljana", "password123");
        myUser.setPassword("newpass1");
        assertEquals("newpass1", myUser.getPassword());
    }
    @Test
    void testSortPasswordUpdate(){
        User myUser= new User("Liljana", "password123");
        myUser.setPassword("pass1");
        assertEquals("password123", myUser.getPassword());
    }
    @Test
    void testPasswordLength7Chars(){
        User myUser = new User("Liljana", "password123");
        myUser.setPassword("1234567");
        assertEquals("1234567", myUser.getPassword());
    }
    @Test
    void testPasswordLength20Chars(){
        User myUser = new User("Liljana", "password123");
        myUser.setPassword("01234567890123456789");
        assertEquals("01234567890123456789", myUser.getPassword());
    }
    /* @Test
    void testDefaultTypeOfUser() {
        User myUser = new User("Liljana", "password123");
        assertEquals("normal", myUser.getTypeOfUser());
    }
    @Test
    void testChangeTypeOfUser() {
        User myUser = new User("Liljana", "password123");
        myUser.setTypeOfUser("admin");
        assertEquals("admin", myUser.getTypeOfUser());
    }*/

}
