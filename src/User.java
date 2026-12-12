import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class User{
    private String username;
    private String password;
    private String type;
    private ArrayList<Equipment> borrowed;

    public User(){
        username="";
        password="";
        type="user";
    }

    public String getType(){
        return type;
    }

    public void setType(String type){
        this.type=type;
    }

    public User(String username,String password,String type){
        setUsername(username);
        setPassword(password);
        setType(type);
    }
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
            this.password=password;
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
    public void prepareInsertStatement(PreparedStatement ps) throws SQLException{
        ps.setString(1,getUsername());
        ps.setString(2,getPassword());
        ps.setString(3,getType());
    }
}
