import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class EquipmentModel{
    private static Connection connection;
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
                rentedUsrId INTEGER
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
        String cmdInsert="INSERT INTO equipment (equipmentName,rented,rentedUsrId) VALUES(?,false,null);";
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
}
