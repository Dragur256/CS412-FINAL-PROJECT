import org.junit.jupiter.api.Test;

import javax.management.relation.RelationNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class UserControllerTest{
    @Test
    public void testBlankUserRegister(){
        User test=new User("","","admin");
        assertThrows(RuntimeException.class,()->UserModel.registerUser(test));
        // If we were able to create users with empty usernames and passwords, it would
        // be possible for people to log into the app without an account.
        // Obviously, not good.
    }
}