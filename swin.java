import javax.swing.*;
import java.awt.event.*;

    public class swin {
        public static void main(String[] args){
            JFrame frame = new JFrame("Boton .-.");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400,350);
            JButton button = new JButton("Haz Click");
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JOptionPane.showMessageDialog(frame, "!Genial, precionaste el boton!");
                }
            });
            frame.getContentPane().add(button);
            frame.setVisible(true);
        }
    }