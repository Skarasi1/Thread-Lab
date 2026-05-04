import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class CarQueue {
    private Queue<Integer> queue;
    private Random rand;

    public CarQueue() {
        queue = new LinkedList<>();
        rand = new Random();

        for (int i = 0; i < 6; i++) {
            queue.add(rand.nextInt(4)); 
        }
    }

    public void addToQueue() {
    	Runnable r = new Runnable() {
            public void run() {
                while (true) {
                    try {
                        int direction = rand.nextInt(4);
                        synchronized (queue) {
                            queue.add(direction);
                        }

                        Thread.sleep(1000); 
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };

        Thread t = new Thread(r);
        t.start();
    }

    public Integer deleteQueue() {
        synchronized (queue) {
            return queue.poll(); 
        }
    }
}