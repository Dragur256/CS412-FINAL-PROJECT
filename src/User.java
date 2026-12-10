import java.util.ArrayList;

public class User{
    private String username;
    private String password;
    private ArrayList<Equipment> borrowed;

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

    public void rentEquipment(Equipment equipment){
        if(equipment!=null){
            borrowed.add(equipment);
            equipment.borrowEquipment(this);
        }
        else{
            System.out.println("Rented equipment can not be null");
        }
    }
    public Equipment returnEquipment(Equipment equipment){
        if(borrowed.contains(equipment)){
            borrowed.remove(equipment);
            equipment.returnEqupiment();
            return equipment;
        }
        else{
            System.out.println("You are not renting that equipment");
            return null;
        }
    }
}
