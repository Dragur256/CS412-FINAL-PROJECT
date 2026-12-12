import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EquipmentModelTest{
    @Test
    public void addBlankEquipment(){
        Equipment equipment=new Equipment();
        assertThrows(RuntimeException.class,()->EquipmentModel.insertEquipment(equipment));
        // Inserting non-initialized equipment could cause it to be stuck in the database, unable to call delete queries on it from inside the app.
        // Waste of data space.
    }
}