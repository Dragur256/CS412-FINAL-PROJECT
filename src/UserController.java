import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserController{
    private UserGUI view;
    private UserModel model;
    public UserController(UserGUI view){
        this.view=view;
        this.model=new UserModel();
    }
    private class AddActionListenerTestButton implements ActionListener{
        @Override public void actionPerformed(ActionEvent e){
            view.setTextButton("Ouch!");
        }
    }
}
