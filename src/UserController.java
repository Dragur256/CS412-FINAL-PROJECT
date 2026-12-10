import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserController implements ActionListener{
    private UserGUI view;
    private UserModel model;
    public UserController(UserGUI view){
        this.view=view;
        this.model=new UserModel();
        view.addActionListenerTestButton(this);
    }
        @Override public void actionPerformed(ActionEvent e){
            view.setTextButton("Ouch!");
    }
}
