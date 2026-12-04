import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UserGUI{
    private JFrame jFrame;
    private JPanel mainPanel;
    private JButton testButton;
    public UserGUI(){
        jFrame=new JFrame();
        testButton=new JButton();
        mainPanel=new JPanel();
    }
    public void initializeUI(){
        mainPanel.setLayout(new BoxLayout(mainPanel,BoxLayout.Y_AXIS));
        testButton.setText("I am a test button!");
        mainPanel.add(testButton);
        jFrame.setLayout(new BorderLayout());
        jFrame.add(mainPanel, BorderLayout.CENTER);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.pack();
        jFrame.setSize(500,400);
        jFrame.setVisible(true);
    }
    public void addActionListenerTestButton(ActionListener listener){
        testButton.addActionListener(listener);
    }
    public void setTextButton(String text){
        testButton.setText(text);
    }
}
