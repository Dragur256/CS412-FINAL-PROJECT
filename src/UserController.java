import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class UserController{
    private UserGUI view;
    private UserModel usrModel;
    private EquipmentModel equipmentModel;
    public UserController(UserGUI view){
        this.view=view;
        this.usrModel=new UserModel();
        this.equipmentModel=new EquipmentModel();
        view.setActionListenerAddButton(new AddActionListenerAddEquipment());
        getEquipment();
    }
    private class AddActionListenerAddEquipment implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            String name=view.getNameField();
            Equipment eq=new Equipment();
            eq.setName(name);
            EquipmentModel.insertEquipment(eq);
            getEquipment();
        }
    }
    private void getEquipment(){
        ArrayList<Equipment> equipment=EquipmentModel.getAllEquipment();
        view.showEquipmentList(equipment);
    }
}
