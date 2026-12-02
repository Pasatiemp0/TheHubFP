import java.util.Random;
import java.util.concurrent.BlockingQueue;

public class FabricaPaquete implements Runnable {
    private final BlockingQueue<Package> queue;
    private final Random random = new Random();
    private volatile boolean running = true;

    public FabricaPaquete(BlockingQueue<Package> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (running && !Thread.currentThread().isInterrupted()) {
            try {
                Package p = next();          // 生成
                queue.put(p);                // 入队
                Thread.sleep(200);           // 模拟到达间隔
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public Package next() {                  // 也能单独测试
        Tamano tamano = randomEnum(Tamano.class);
        Rapidez urgency = random.nextDouble() < 0.2 ? Urgency.URGENT : Urgency.NORMAL;
        
        return new Package(nextId(), size, urgency);
    }
}
