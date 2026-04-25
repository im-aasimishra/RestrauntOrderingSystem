import javax.swing.*;
import java.awt.*;

public class TextFieldArea extends JFrame{
    private JTextField TextField;
    private JPasswordField passwordField;

    public TextFieldArea(){
        super("Testing JFieldArea");
        setLayout(new FlowLayout());

        TextField = new JFieldArea(10);
        add(TextField);

        passwordField = new JPasswordField("Hidden text");
        add(passwordField);

        TextFieldHandler handler = new TextFieldHandler();
        TextField.addActionListener(handler);
        passwordField.addActionListener(handler);
    }

    private class TestFieldHandler implements ActionList{

    }
}
