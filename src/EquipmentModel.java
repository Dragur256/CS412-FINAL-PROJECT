import java.sql.*;
import java.util.ArrayList;

public class EquipmentModel{
    private static Connection connection;
    private static ArrayList<Equipment> equipment=new ArrayList<>();
    public EquipmentModel(){
        try{
            connection=EquipmentDatabaseConnection.getConnection();
            createTableIfNotExists();
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    private static void createTableIfNotExists(){
        String cmd="""
                CREATE TABLE IF NOT EXISTS equipment(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                equipmentName TEXT NOT NULL,
                rented BOOLEAN NOT NULL,
                rentedUsrname TEXT,
                checkoutDate TEXT,
                checkinDate TEXT
                )
                """;
        try{
            Statement statement=connection.createStatement();
            statement.execute(cmd);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public static boolean insertEquipment(Equipment e){
        String cmdInsert="INSERT INTO equipment (equipmentName,rented,rentedUsrname,checkoutDate,checkinDate) VALUES(?,?,null,?,?);";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(cmdInsert);
            e.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();
            System.out.println("INSERTED RECORD");
            return true;
        }catch(SQLException exc){
            throw new RuntimeException(exc);
        }
    }
    public static ArrayList<Equipment> getAllEquipment(){
        String cmdSelect = "SELECT equipmentName,rented,rentedUsrname FROM equipment";
        try{
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery(cmdSelect);
            equipment.clear();
            while(resultSet.next()){
                Equipment eq=new Equipment();
                eq.setName(resultSet.getString("equipmentName"));
                eq.setBorrowed(resultSet.getBoolean("rented"));
                User user=new User();
                if(resultSet.getString("rentedUsrname")!=null){
                    user.setUsername(resultSet.getString("rentedUsrname"));
                }
                eq.setChecked(user);
                equipment.add(eq);
            }
            resultSet.close();
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return equipment;
    }
    public static void updateEquipment(Equipment eq,String newName){
        String cmdUpdate="UPDATE equipment SET equipmentName=?,rented=? WHERE equipmentName=?";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(cmdUpdate);
            eq.prepareUpdateStatement(preparedStatement,newName);
            preparedStatement.execute();
            System.out.println("UPDATED "+eq.getName());
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public static void deleteEquipment(Equipment eq){
        String cmdDelete="DELETE FROM equipment WHERE equipmentName=? AND rented=?";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(cmdDelete);
            eq.prepareDeleteStatement(preparedStatement);
            preparedStatement.execute();
            System.out.println("DELETED "+eq.getName());
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public static void rentEquipment(Equipment eq){
        String cmdRent="UPDATE equipment SET rented=1,rentedUsrname=? WHERE equipmentName=?";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(cmdRent);
            eq.prepareRentStatement(preparedStatement);
            preparedStatement.execute();
            System.out.println("RENTED "+eq.getName());
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public static void returnEquipment(Equipment eq){
        String cmdRent="UPDATE equipment SET rented=0,rentedUsrname=null WHERE equipmentName=?";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(cmdRent);
            eq.prepareReturnStatement(preparedStatement);
            preparedStatement.execute();
            System.out.println("RENTED "+eq.getName());
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
