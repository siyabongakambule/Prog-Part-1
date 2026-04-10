/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandregistrationtest;
import com.mycompany.registrationandlogin.Login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author kambu
 */
public class LoginTest {
    
    Login user = new Login("siya_", "Kambule20#", "+27679613962");
    
    //username correctly formatted
    @Test
    public void testUsernameCorrect() {
        assertTrue(user.checkUserName());
        
    }
    
    //username incorrect
    @Test
    public void testUsernameIncorrect() {
        Login user2 = new Login("Siyhhhb", "Kambule20#", "+27679613962");
        assertFalse(user2.checkUserName());
        
    }
    
    //password meets complexity
    @Test
    public void testPasswordCorrect() {
        assertTrue(user.checkPasswordComplexity());
    }
    
    //password incorrect
    @Test
    public void testPasswordIncorrect() {
        Login user3 = new Login("siya_", "password", "+27679613962");
        assertFalse(user3.checkPasswordComplexity());
        
    }
    
    //Cellphone correct
    @Test
    public void testCellphoneCorrect() {
        assertFalse(user.checkCellPhoneNumber());
    }
    
    //cellphone incorrect
    @Test
    public void testCellphoneIncorrect() {
        Login user4 = new Login("siya_", "Kambule20#", "0679613962");
        assertFalse(user4.checkCellPhoneNumber());
    }
    
    //login success
    @Test
    public void tesLoginSuccess() {
        assertTrue(user.loginUser("siya_", "Kambule20#"));
    }
    
    
    //login fail
    @Test
    public void testLoginFail() {
        assertFalse(user.loginUser("siya_", "wrongpass"));
    }
    
}
