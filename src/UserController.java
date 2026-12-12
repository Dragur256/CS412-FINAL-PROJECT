import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class UserController{
    private UserGUI view;
    private UserModel usrModel;
    private EquipmentModel equipmentModel;
    private User user;
    public UserController(UserGUI view,User user){
        this.view=view;
        this.user=user;
        LoggedUser.loggedUsername=user.getUsername();
        if(user.getType().equals("user")){
            LoggedUser.isAdmin=false;
        }
        else{
            LoggedUser.isAdmin=true;
        }
        this.usrModel=new UserModel();
        this.equipmentModel=new EquipmentModel();
        view.setActionListenerAddButton(new AddActionListenerAddEquipment());
        view.AddSelectAllEquipmentListListener(new EquipmentSelectListener());
        view.AddEditButtonListener(new UpdateButtonListener());
        view.AddDeleteButtonListener(new DeleteButtonListener());
        view.AddRentButtonListener(new RentButtonListener());
        view.AddReturnButtonListener(new ReturnButtonListener());
        view.AddSelectedRentedEquipmentListListener(new RentedSelectListener());
        view.addLogoutButtonListener(new LogoutButtonListener());
        view.addRegisterButtonListener(new RegisterButtonListener());
        getEquipment();
    }
    private class AddActionListenerAddEquipment implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            String name=view.getNameField();
            Equipment eq=new Equipment();
            eq.setName(name);
            eq.setBorrowed(view.getCheckboxState());
            System.out.println(view.getCheckboxState());
            EquipmentModel.insertEquipment(eq);
            getEquipment();
        }
    }
    private void getEquipment(){
        ArrayList<Equipment> equipment=EquipmentModel.getAllEquipment();
        view.showEquipmentList(equipment);
    }
    private class EquipmentSelectListener implements ListSelectionListener{
        @Override
        public void valueChanged(ListSelectionEvent e){
            Equipment chosen=view.getSelectedAllEquipmentList();
            view.clearRentedSelection();
            if(!e.getValueIsAdjusting()){
                if(chosen!=null){
                    view.setNameField(chosen.toString().split(" - ")[0]);
                }
            }
        }
    }
    private class RentedSelectListener implements ListSelectionListener{
        @Override
        public void valueChanged(ListSelectionEvent e){
            Equipment chosen=view.getSelectedRentedEquipmentList();
            view.clearAllSelection();
            if(!e.getValueIsAdjusting()){
                if(chosen!=null){
                    view.setNameField(chosen.toString().split(" - ")[0]);
                }
            }
        }
    }
    private class UpdateButtonListener implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e){
            Equipment chosen=view.getSelectedAllEquipmentList();
            if(chosen==null){
                chosen=view.getSelectedRentedEquipmentList();
            }
            if(chosen!=null){
                String name=view.getNameField();
                EquipmentModel.updateEquipment(chosen,name);
                getEquipment();
            }
        }
    }
    private class LogoutButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.dispose();
            LoginPanel loginView = new LoginPanel();
            new LoginController(loginView);
        }
    }
    private class RegisterButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            String username = view.getUsernameField();
            String password = view.getPasswordField();
            boolean admin=view.getAdminCheckbox();
            if(!username.isEmpty()&&!password.isEmpty()){
                if(admin){
                    User newUser=new User(username,password,"admin");
                    UserModel.registerUser(newUser);
                }
                else{
                    User newUser=new User(username,password,"user");
                    UserModel.registerUser(newUser);
                }
            }
        }
    }
    private class DeleteButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            Equipment chosen=view.getSelectedAllEquipmentList();
            if(chosen==null){
                chosen=view.getSelectedRentedEquipmentList();
            }
            if(chosen!=null){
                EquipmentModel.deleteEquipment(chosen);
                getEquipment();
            }
        }
    }
    private class RentButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            Equipment chosen=view.getSelectedAllEquipmentList();
            LoggedUser usr=new LoggedUser();
            chosen.setChecked(usr);
            EquipmentModel.rentEquipment(chosen);
            getEquipment();
        }
    }
    private class ReturnButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            Equipment chosen=view.getSelectedRentedEquipmentList();
            LoggedUser usr=new LoggedUser();
            chosen.setChecked(usr);
            EquipmentModel.returnEquipment(chosen);
            getEquipment();
        }
    }
    public static void registerUser(User u){
        UserModel.registerUser(u);
    }
}
