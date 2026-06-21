
import java.awt.*;
import java.awt.image.BufferedImage;

public class Sprite{
 BufferedImage[] frames;
 int frame=0,tick=0;

 public void update(){
   tick++;
   if(frames!=null && frames.length>0 && tick%8==0)
      frame=(frame+1)%frames.length;
 }
 public void draw(Graphics g,int x,int y,int w,int h){
   if(frames!=null && frames.length>0)
      g.drawImage(frames[frame],x,y,w,h,null);
   else{
      g.setColor(Color.RED);
      g.fillRect(x,y,w,h);
   }
 }
}
