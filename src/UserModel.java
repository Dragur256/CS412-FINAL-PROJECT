import java.sql.Connection;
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
}
