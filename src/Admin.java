import java.util.ArrayList;

public class Admin{
    private String username;
    private String password;

    public String getUsername(){
        return username;
    }
    public void setUsername(String username){
        if(username.isEmpty()||username==null){
            System.out.println("Invalid username (can not be empty or null");
        }
        else{
            this.username=username;
        }
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String password){
        if(password.isEmpty()||password==null){
            System.out.println("Invalid password (can not be empty or null");
        }
        else{
            this.password=username;
        }
    }

    public void addEqupiment(Equipment equipment){
        Equipment.equipmentList.add(equipment);
    }
    public void deleteEquipment(Equipment equipment){
        Equipment.equipmentList.remove(equipment);
    }
}
