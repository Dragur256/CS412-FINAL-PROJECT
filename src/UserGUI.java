import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionListener;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class UserGUI{
    private JFrame jFrame;
    private JLabel myRentedLabel,rentedLabel,allLabel,checkboxLabel,usernameLabel,passwordLabel,adminLabel;
    private JPanel mainPanel,adminPanel,namePanel,adminBar,userBar,registerPanel;
    private JButton addButton,deleteButton,editButton,rentButton,returnButton,logoutButton,registerButton;
    private JScrollPane topPane,allEquipment;
    private JTextField nameField,usernameField,passwordField;
    private JCheckBox rentedBox,adminBox;
    private JList<Equipment> equipmentList,rentedList;
    private DefaultListModel<Equipment> equipmentListModel,rentedModel;
    public UserGUI(){
        jFrame=new JFrame();
        equipmentListModel=new DefaultListModel<>();
        rentedModel=new DefaultListModel<>();
        equipmentList=new JList<>(equipmentListModel);
        rentedList=new JList<>(rentedModel);
        rentedBox=new JCheckBox();
        adminBox=new JCheckBox();
        usernameField=new JTextField(15);
        registerButton=new JButton("Register user");
        passwordField=new JTextField(15);
        namePanel=new JPanel();
        adminBar=new JPanel();
        mainPanel=new JPanel();
        adminPanel=new JPanel();
        registerPanel=new JPanel();
        logoutButton=new JButton("Logout");
        userBar=new JPanel();
        usernameLabel=new JLabel("Username: ");
        passwordLabel=new JLabel("Password: ");
        adminLabel=new JLabel("Admin? ");
        rentButton=new JButton("Rent Selected");
        returnButton=new JButton("Return Selected");
        myRentedLabel=new JLabel("My Equipment:");
        rentedLabel=new JLabel("Rented Equipment:");
        checkboxLabel=new JLabel("Rented?");
        allLabel=new JLabel("All Equipment:");
        addButton=new JButton("Add");
        deleteButton=new JButton("Delete selected");
        editButton=new JButton("Edit selected");
        topPane=new JScrollPane(rentedList);
        allEquipment=new JScrollPane(equipmentList);
        nameField=new JTextField(15);
    }
    public void initializeUI(){
        namePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        namePanel.add(new JLabel("Equipment Name:"));
        namePanel.add(nameField);
        adminPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        adminPanel.add(checkboxLabel);
        adminPanel.add(rentedBox);
        adminPanel.add(addButton);
        adminPanel.add(editButton);
        adminPanel.add(deleteButton);
        adminBar.setLayout(new BorderLayout());
        adminBar.add(namePanel,BorderLayout.WEST);
        adminBar.add(adminPanel,BorderLayout.EAST);
        userBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        userBar.add(rentButton);
        userBar.add(returnButton);

        mainPanel.setLayout(new BoxLayout(mainPanel,BoxLayout.Y_AXIS));
        topPane.setPreferredSize(new Dimension(500,200));
        allEquipment.setPreferredSize(new Dimension(500,200));
        mainPanel.add(rentedLabel);
        mainPanel.add(topPane);
        mainPanel.add(allLabel);
        mainPanel.add(allEquipment);
        mainPanel.add(logoutButton);

        registerPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        registerPanel.add(usernameLabel);
        registerPanel.add(usernameField);
        registerPanel.add(passwordLabel);
        registerPanel.add(passwordField);
        registerPanel.add(adminLabel);
        registerPanel.add(adminBox);
        registerPanel.add(registerButton);

        jFrame.setLayout(new BorderLayout());
        if(LoggedUser.isAdmin){
            jFrame.add(adminBar,BorderLayout.NORTH);
            jFrame.add(registerPanel,BorderLayout.SOUTH);
        }
        else{
            jFrame.add(userBar,BorderLayout.NORTH);
        }
        jFrame.add(mainPanel, BorderLayout.CENTER);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.pack();
        jFrame.setSize(700,600);
        jFrame.setVisible(true);
    }
    public String getNameField(){
        return nameField.getText();
    }
    public void setActionListenerAddButton(ActionListener listener){
        addButton.addActionListener(listener);
    }
    public void showEquipmentList(ArrayList<Equipment> equipment){
        equipmentListModel.clear();
        rentedModel.clear();
        for(Equipment e:equipment){
            if(e.isBorrowed()){
                if(LoggedUser.isAdmin){
                    rentedModel.addElement(e);
                }
                if(e.getChecked().getUsername().equals(LoggedUser.loggedUsername)){
                    rentedModel.addElement(e);
                }
            }
            else{
                equipmentListModel.addElement(e);
            }
        }
    }
    public Equipment getSelectedAllEquipmentList(){
        return equipmentList.getSelectedValue();
    }
    public Equipment getSelectedRentedEquipmentList(){
        return rentedList.getSelectedValue();
    }
    public void AddSelectAllEquipmentListListener(ListSelectionListener listener){
        equipmentList.addListSelectionListener(listener);
    }
    public void AddSelectedRentedEquipmentListListener(ListSelectionListener listener){
        rentedList.addListSelectionListener(listener);
    }
    public void AddDeleteButtonListener(ActionListener listener){
        deleteButton.addActionListener(listener);
    }
    public void AddEditButtonListener(ActionListener listener){
        editButton.addActionListener(listener);
    }
    public void AddRentButtonListener(ActionListener listener){
        rentButton.addActionListener(listener);
    }
    public void AddReturnButtonListener(ActionListener listener){
        returnButton.addActionListener(listener);
    }
    public void setNameField(String name){
        nameField.setText(name);
    }
    public boolean getCheckboxState(){
        return rentedBox.isSelected();
    }
    public void clearAllSelection(){
        equipmentList.clearSelection();
    }
    public void clearRentedSelection(){
        rentedList.clearSelection();
    }
    public void addLogoutButtonListener(ActionListener listener){
        logoutButton.addActionListener(listener);
    }
    public void dispose(){
        jFrame.dispose();
    }
    public String getUsernameField(){
        return usernameField.getText();
    }
    public String getPasswordField(){
        return passwordField.getText();
    }
    public boolean getAdminCheckbox(){
        return adminBox.isSelected();
    }
    public void addRegisterButtonListener(ActionListener listener){
        registerButton.addActionListener(listener);
    }
}
