import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class Equipment{
    private String name;
    private boolean borrowed;
    private User checked;
    public static ArrayList<Equipment> equipmentList=new ArrayList<>();

    public String getName(){
        return name;
    }
    public void setName(String name){
        if(!name.isEmpty()){
            this.name=name;
        }
        else{
            System.out.println("Equipment name can not be empty.");
        }
    }
    public boolean isBorrowed(){
        return borrowed;
    }
    public void setBorrowed(boolean borrowed){
        this.borrowed=borrowed;
    }
    public User getChecked(){
        return checked;
    }
    public void setChecked(User checked){
        if(checked!=null){
            this.checked=checked;
        }
        else{
            System.out.println("Checked out user cannot be null.");
        }
    }

    public void borrowEquipment(User user){
        if(borrowed){
            System.out.println("This equipment is already checked out.");
        }
        else{
            borrowed=true;
            checked=user;
        }
    }
    public void returnEqupiment(){
        if(!borrowed){
            System.out.println("This item has not been borrowed");
        }
        else{
            borrowed=false;
            checked=null;
        }
    }
    public void prepareInsertStatement(PreparedStatement ps) throws SQLException{
        ps.setString(1,getName());
        ps.setBoolean(2,isBorrowed());
    }
    public void prepareUpdateStatement(PreparedStatement ps,String newName) throws SQLException{
        ps.setString(1,newName);
        ps.setString(2,getName());
    }
    public void prepareDeleteStatement(PreparedStatement ps) throws SQLException{
        ps.setString(1,getName());
        ps.setBoolean(2,borrowed);
    }
    public void prepareRentStatement(PreparedStatement ps) throws SQLException{
        ps.setString(1,LoggedUser.loggedUsername);
        ps.setString(2,getName());
    }

    @Override
    public String toString(){
        if(borrowed){
            return getName()+" - Borrowed by unknown user.";
        }
        else{
            return getName()+" - Available for rental";
        }
    }
}
