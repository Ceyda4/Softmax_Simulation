public class Main {
    public static void main(String[] args) {
        int k = 5;
        int steps = 10000;
        Server[] servers = new Server[k];
        for (int i = 0; i < k; i++) servers[i] = new Server(20 + i * 20);

        SoftmaxLoadBalancer lb = new SoftmaxLoadBalancer(k);
        double totalSM = 0, totalRand = 0, totalRR = 0;
        int rrIdx = 0;

        for (int t = 0; t < steps; t++) {
            // Softmax
            int smS = lb.selectServer();
            double smL = servers[smS].getLatency();
            lb.update(smS, smL);
            totalSM += smL;

            // Random & Round Robin
            totalRand += servers[(int)(Math.random()*k)].getLatency();
            totalRR += servers[rrIdx++ % k].getLatency();

            for (Server s : servers) s.drift();
        }

        System.out.println("Softmax Latency: " + (int)totalSM + "ms");
        System.out.println("Random Latency: " + (int)totalRand + "ms");
        System.out.println("Round-Robin Latency: " + (int)totalRR + "ms");
    }
}
