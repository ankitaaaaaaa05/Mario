
public class Camera{
 public int x=0;
 public void follow(Player p){ x=Math.max(0,p.x-400); }
}
