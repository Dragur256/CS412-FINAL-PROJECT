import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;

public class Equipment{
    private String name;
    private boolean borrowed;
    private User checked=new User();
    private DateTimeFormatter format=DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private String checkoutTime=LocalDateTime.now().format(format).toString();
    private String checkInTime=LocalDateTime.now().plusWeeks(1).format(format).toString();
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
        ps.setString(3,checkoutTime);
        ps.setString(4,checkInTime);
    }
    public void prepareUpdateStatement(PreparedStatement ps,String newName) throws SQLException{
        ps.setString(1,newName);
        ps.setBoolean(2,isBorrowed());
        ps.setString(3,getName());
    }
    public void prepareDeleteStatement(PreparedStatement ps) throws SQLException{
        ps.setString(1,getName());
        ps.setBoolean(2,borrowed);
    }
    public void prepareRentStatement(PreparedStatement ps) throws SQLException{
        ps.setString(1,LoggedUser.loggedUsername);
        ps.setString(2,getName());
    }
    public void prepareReturnStatement(PreparedStatement ps) throws SQLException{
        ps.setString(1,getName());
    }

    @Override
    public String toString(){
        if(borrowed){
            return getName()+" - Borrowed by: "+checked.getUsername()+" on "+checkoutTime+" - Returns on "+checkInTime;
        }
        else{
            return getName()+" - Available for rental";
        }
    }
}
