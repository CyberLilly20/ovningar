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
        myUser.setPassword("new#Pass1");
        assertEquals("new#Pass1", myUser.getPassword());
    }

    @Test
    void testSortPasswordUpdate() {
        User myUser = new User("Liljana", "password123");
        myUser.setPassword("new#Pass1");
        assertEquals("new#Pass1", myUser.getPassword());
    }

    @Test
    void testPasswordLength7Chars() {
        User myUser = new User("Liljana", "password123");
        myUser.setPassword("new#Pass1");
        assertEquals("new#Pass1", myUser.getPassword());
    }

    @Test
    void testPasswordLength20Chars() {
        User myUser = new User("Liljana", "password123");
        myUser.setPassword("Pass#0123456789");
        assertEquals("Pass#0123456789", myUser.getPassword());
    }

    @Test
    void testDefaultTypeOfUser() {
        User myUser = new User("Liljana", "password123");
        assertEquals("normal", myUser.getTypeOfUser());
    }

    @Test
    void testChangeTypeOfUser() {
        User myUser = new User("Liljana", "password123");
        myUser.setTypeOfUser("admin");
        assertEquals("admin", myUser.getTypeOfUser());
    }

    @Test
    void testValidTypeOfUserValues() {
        User myUser = new User("Liljana", "password123");

        myUser.setTypeOfUser("admin");
        assertEquals("admin", myUser.getTypeOfUser());

        myUser.setTypeOfUser("super");
        assertEquals("super", myUser.getTypeOfUser());

        myUser.setTypeOfUser("super");
        assertEquals("super", myUser.getTypeOfUser());
    }

    @Test
    void testInvalidTypeOfUser() {
        User myUser = new User("Liljana", "password123");

        myUser.setTypeOfUser("guest");
        assertEquals("normal", myUser.getTypeOfUser());
    }

    @Test
    void testPasswordWithSpecialChar() {
        User myUser = new User("Liljana", "password123!");
        myUser.setPassword("newPass#1");
        assertEquals("newPass#1", myUser.getPassword());

    }

    @Test
    void testPasswordNoSpecialChar() {
        User myUser = new User("Liljana", "password123!");
        myUser.setPassword("newPass123");
        assertEquals("password123!", myUser.getPassword());

    }

    @Test
    void testPasswordWithUpperLowerAndSpecialChar() {
        User myUser = new User("Liljana", "password$123");
        myUser.setPassword("Secure#Pass1");
        assertEquals("Secure#Pass1", myUser.getPassword());
    }

    @Test
    void testPasswordMissingUppercase() {
        User myUser = new User("Liljana", "password$123");
        myUser.setPassword("secure#pass1"); // saknar versal
        assertEquals("password$123", myUser.getPassword()); // ska inte ändras
    }

    @Test
    void testPasswordMissingLowercase() {
        User myUser = new User("Liljana", "Start$123");
        myUser.setPassword("SECURE#123"); // saknar gemen
        assertEquals("Start$123", myUser.getPassword());
    }

    @Test
    void testPasswordMissingSpecialChar() {
        User myUser = new User("Liljana", "Start$123");
        myUser.setPassword("SecurePass1"); // saknar !$#&
        assertEquals("Start$123", myUser.getPassword());
    }

    @Test
    void testSetTypeOfUserToGoldMember() {
        User myUser = new User("Liljana", "Start$123A");
        myUser.setTypeOfUser("gold member");
        assertEquals("gold member", myUser.getTypeOfUser());
    }

    @Test
    void testGoldMemberAfter20Logins() {
        User myUser = new User("Liljana", "Start$123");

        for (int i = 0; i < 20; i++) {
            myUser.login();
        }
        assertEquals(20, myUser.getLoginCount());
        assertEquals("gold member", myUser.getTypeOfUser());
    }

    @Test
    void testSolidusBalance() {
        User myUser = new User("Liljana", "Start$123A");
        assertEquals(5, myUser.getSolidus());
    }

    @Test
    void testSolidusIncreaseOnLogin() {
        User myUser = new User("Liljana", "Start$123A");
        myUser.login();
        assertEquals(6, myUser.getSolidus());
    }

    @Test
    void testGoldMemberGetBonusSolidus() {
        User myUser = new User("Liljana", "Start$123A");
        for (int i = 0; i < 20; i++) {
            myUser.login();
        }
        assertEquals("gold member", myUser.getTypeOfUser());
        assertEquals(45, myUser.getSolidus());
    }

    @Test
    void testWithdrawSolidusSuccess() {
        User myUser = new User("Liljana", "Start$123A");
        boolean result = myUser.withdrawSolidus(3);
        assertTrue(result);
        assertEquals(2, myUser.getSolidus());
    }

    @Test
    void testWithdrawSolidusFailure() {
        User myUser = new User("Liljana", "Start$123A");
        boolean result = myUser.withdrawSolidus(10);
        assertFalse(result);
        assertEquals(5, myUser.getSolidus());
    }

    @Test
    void testBuyHoodieSuccess() {
        User myUser = new User("Liljana", "Start$123A");

        for (int i = 0; i < 20; i++) myUser.login();

        boolean result = myUser.buyMerch("hoodie");
        assertTrue(result);
        assertEquals(25, myUser.getSolidus());
    }
    @Test
    void testBuyTshirtFailure() {
        User myUser = new User("Liljana", "Start$123A");

        boolean result = myUser.buyMerch("t-shirt");
        assertFalse(result);
        assertEquals(5, myUser.getSolidus());
    }
    @Test
    void testBuyInvalidItem() {
        User myUser = new User("Liljana", "Start$123A");

        boolean result = myUser.buyMerch("mug");
        assertFalse(result);
        assertEquals(5, myUser.getSolidus());
    }

}
