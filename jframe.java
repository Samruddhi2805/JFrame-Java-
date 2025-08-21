import javax.swing.*;
import java.awt.*;

public class jframe extends JFrame
{
JLabel msg=new JLabel("This is my first swing program");
jframe()
{
setTitle("This is my frame");
add(msg);
setSize(500,300);
setLayout(new GridLayout(1,1));
setVisible(true);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
public static void main(String args[])
{
new jframe();
}
}