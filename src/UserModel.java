import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class UserModel{
    private static Connection connection;

    public UserModel(){
        try{
            connection=UserDatabaseConnection.getConnection();
            createTableIfNotExists();
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    private static void createTableIfNotExists(){
        String cmd="""
                CREATE TABLE IF NOT EXISTS user(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                username TEXT NOT NULL,
                password TEXT NOT NULL
                )
                """;
        try{
            Statement statement=connection.createStatement();
            statement.execute(cmd);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public static void registerUser(User u){
        String cmd="INSERT INTO user (username,password) VALUES(?,?)";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(cmd);
            u.prepareInsertStatement(preparedStatement);
            preparedStatement.execute();
            System.out.println("REGISTERED USER: "+u.getUsername());
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
