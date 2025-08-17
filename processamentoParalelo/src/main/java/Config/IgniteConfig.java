package Config;

import org.apache.ignite.Ignition;
import org.apache.ignite.configuration.IgniteConfiguration;
import org.apache.ignite.spi.discovery.tcp.TcpDiscoverySpi;
import org.apache.ignite.spi.discovery.tcp.ipfinder.multicast.TcpDiscoveryMulticastIpFinder;


import java.util.Arrays;

public class IgniteConfig {
    public static IgniteConfiguration getConfig() {
        IgniteConfiguration cfg = new IgniteConfiguration();

        TcpDiscoverySpi spi = new TcpDiscoverySpi();
        TcpDiscoveryMulticastIpFinder ipFinder = new TcpDiscoveryMulticastIpFinder();

        // Ajuste os IPs dos PCs na sua LAN
        ipFinder.setAddresses(Arrays.asList(
            "192.168.0.10:47500..47509",
            "192.168.0.11:47500..47509",
            "192.168.0.12:47500..47509"
        ));

        spi.setIpFinder(ipFinder);
        cfg.setDiscoverySpi(spi);

        return cfg;
    }

    public static void main(String[] args) {
        Ignition.start(getConfig());
        System.out.println("Worker rodando. Aguardando tarefas...");
    }
}
