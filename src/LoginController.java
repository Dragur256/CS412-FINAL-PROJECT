import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController{ // Yes this is all from the login example

    private LoginPanel view;

    public LoginController(LoginPanel view) {
        this.view = view;

        view.addActionListenerLogin(new LoginButtonListener());
        view.addActionListenerRegister(new RegisterButtonListener());
    }

    private class LoginButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();
            User user=UserModel.authenticate(username,password);
            if(user!=null){
                showDashboard(user);
            }else{
                System.out.println("Invalid username or password");
            }
        }
    }
    private class RegisterButtonListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            String username = view.getUsername();
            String password = view.getPassword();
            if(!username.isEmpty()&&!password.isEmpty()){
                User newUser=new User(username,password,"user");
                UserModel.registerUser(newUser);
            }
        }
    }
    private void showDashboard(User user) {
        UserGUI dashboard = new UserGUI();
        UserController controller=new UserController(dashboard, user);
        dashboard.initializeUI();
        view.dispose();
    }
}
