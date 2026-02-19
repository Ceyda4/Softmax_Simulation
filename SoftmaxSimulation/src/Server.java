import java.util.Random;

class Server {
    private double baseLatency;
    private Random random = new Random();

    public Server(double initialLatency) {
        this.baseLatency = initialLatency;
    }

    public double getLatency() {
        return Math.max(1.0, baseLatency + (random.nextGaussian() * 5.0));
    }

    public void drift() {
        baseLatency = Math.max(10.0, Math.min(300.0, baseLatency + (random.nextGaussian() * 2.0)));
    }
}
