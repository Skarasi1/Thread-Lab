import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;

/**
   This component draws two car shapes.
*/
public class CarPanel extends JComponent
{  
	private Car car1;
	private int x,y, delay;
	private CarQueue carQueue;
	private Integer direction;
	
	CarPanel(int x1, int y1, int d, CarQueue queue)
	{
		delay = d;
        x=x1;
        y=y1;
        car1 = new Car(x, y, this);
        carQueue = queue;
	}
	public void startAnimation()
	   {
	      class AnimationRunnable implements Runnable
	      {
	         public void run()
	         {
	            try
	            {
	               int dx = 10;
	               int dy = 0;
	               
	               for(int i=0;i<10;i++)
	               {
	            	   direction = carQueue.deleteQueue();
	            	   
	            	   if (direction != null) {
		                   switch(direction)
		                   {
		                      case 0: dx = 0; dy = -10; break;
		                      case 1: dx = 0; dy = 10; break;
		                      case 2: dx = 10; dy = 0; break;
		                      case 3: dx = -10; dy = 0; break;
		                   }
	            	   }
	            	   
	            	   x = x + dx;
	                   y = y + dy;
	                   
	                   if (x < 0 || x > getWidth() - 60)
	                   {
	                      dx = -dx;
	                   }
	                   if (y < 0 || y > getHeight() - 30)
	                   {
	                      dy = -dy;
	                   }
	                   
	            	   repaint();
	            	   Thread.sleep(delay*1000);
	            	   
	               }
	            }
	            catch (InterruptedException exception)
	            {
	            	
	            }
	            finally
	            {
	            	
	            }
	         }
	      }
	      
	      Runnable r = new AnimationRunnable();
	      Thread t = new Thread(r);
	      t.start();
	   }
	
   public void paintComponent(Graphics g)
   {  
      Graphics2D g2 = (Graphics2D) g;

      car1.draw(g2,x,y);    
   }
}