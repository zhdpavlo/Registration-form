import javax.swing.*; //allows me to create an app
import java.awt.*; //allows me to create objects in the app
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ContactForm extends JFrame {

    JTextField name_field, email_field;
    JRadioButton male,female;
    JCheckBox check;
    String checkBoxMessage;

    public ContactForm(int width, int height){

        super("Contact Form");
        super.setBounds(200, 100, width,height);//position and size
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //action by closing window
        if(width<550 || height < 300){
        JOptionPane.showMessageDialog(null, "You set too small size of the window :(", "Error", JOptionPane.PLAIN_MESSAGE);
        dispose();
        return;
        }else{
        Container container = super.getContentPane();//all objects will save here
        container.setLayout(new GridLayout(5,2,2,10));//how the objects will be placed

        JLabel name = new JLabel("Write down the name");
        name_field = new JTextField("",1);
        JLabel email = new JLabel("Write down email");
        email_field = new JTextField("@",1);


        container.add(name);
        container.add(name_field);
        container.add(email);
        container.add(email_field);

        male = new JRadioButton("male");
        female = new JRadioButton("female");
        check = new JCheckBox("Do you agree with our conditions?", true);
        JButton send_button = new JButton("Send");



        male.setSelected(true);
        container.add(male);
        container.add(female);

        ButtonGroup group = new ButtonGroup();//so the user can choose only one option between them two
        group.add(male);
        group.add(female);

        container.add(check);
        container.add(send_button);

        send_button.addActionListener(new ButtonEventManager());}
    }

    class ButtonEventManager implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent actionEvent) {
            String name = name_field.getText();
            String email = email_field.getText();

            String isMale = "Male";
            if(!male.isSelected()){
                isMale = "Female";
            }
            boolean checkBox = check.isSelected();
            if(checkBox){
                 checkBoxMessage = "Yes";
            }else checkBoxMessage = "No";
            JOptionPane.showMessageDialog(null, "Your e-mail: " + email + "\nYour sex:" + isMale + "\nDo you agree?\t" + checkBoxMessage, "Hello "  + name, JOptionPane.PLAIN_MESSAGE);

        }
    }

}
