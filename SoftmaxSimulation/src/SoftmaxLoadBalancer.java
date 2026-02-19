class SoftmaxLoadBalancer {
    private double[] qValues;
    private double alpha = 0.1;
    private double tau = 5.0;

    public SoftmaxLoadBalancer(int k) {
        this.qValues = new double[k];
    }

    public int selectServer() {
        double[] probs = new double[qValues.length];
        double sumExp = 0;
        for (int i = 0; i < qValues.length; i++) {
            probs[i] = Math.exp(qValues[i] / tau);
            sumExp += probs[i];
        }
        double r = Math.random() * sumExp;
        double cumulative = 0;
        for (int i = 0; i < probs.length; i++) {
            cumulative += probs[i];
            if (r <= cumulative) return i;
        }
        return 0;
    }

    public void update(int id, double latency) {
        double reward = -latency;
        qValues[id] += alpha * (reward - qValues[id]);
    }
}
