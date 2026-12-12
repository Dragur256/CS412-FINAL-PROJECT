import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserModelTest{
    @Test
    public void testSearchForNullName(){
        assertThrows(NullPointerException.class,()->UserModel.authenticate("","123"));
        // Say, even though we made sure it can't, an empty user entered the database anyway.
        // We want to make sure that we can't search for one regardless.
    }
}