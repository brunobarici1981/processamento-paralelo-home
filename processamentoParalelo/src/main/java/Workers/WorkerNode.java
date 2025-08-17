package Workers;



import org.apache.ignite.Ignition;

import Config.IgniteConfig;

public class WorkerNode {
    public static void main(String[] args) {
        Ignition.start(IgniteConfig.getConfig());
        System.out.println("Worker iniciado. Aguardando jobs...");
    }
}
