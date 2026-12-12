import java.sql.*;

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
                password TEXT NOT NULL,
                type TEXT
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
        String cmd="INSERT INTO user (username,password,type) VALUES(?,?,?)";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(cmd);
            u.prepareInsertStatement(preparedStatement);
            if(u.getUsername()==null||u.getPassword()==null){
                throw new RuntimeException("Attempted to register an invalid user");
            }
            preparedStatement.execute();
            System.out.println("REGISTERED USER: "+u.getUsername());
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
    public static User authenticate(String username, String password) {
        User user = findUser(username);
        if(user!=null&&user.getPassword().equals(password)){
            return user;
        }
        return null;

    }
    private static User findUser(String username) {
        if(username==null){
            return null;
        }
        String sql = """
                SELECT username, password, type
                FROM user
                WHERE username = ?
                """;

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return new User(
                        resultSet.getString("username"),
                        resultSet.getString("password"),
                        resultSet.getString("type")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException("Could not look up user", e);
        }

        return null;
    }
}
