
import javax.swing.*;
public class Game{
 public static void main(String[] args){
  JFrame f=new JFrame("Mario Platformer V2");
  f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  f.add(new GamePanel());
  f.pack();
  f.setLocationRelativeTo(null);
  f.setVisible(true);
 }
}
