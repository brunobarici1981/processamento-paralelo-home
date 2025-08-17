package processamentoParaleloPcsemRede.processamentoParalelo;


import org.apache.ignite.Ignite;
import org.apache.ignite.Ignition;
import org.apache.ignite.cluster.ClusterGroup;

public class Main {
    public static void main(String[] args) {
        // Inicia um nó Ignite (vai procurar outros na rede)
        try (Ignite ignite = Ignition.start()) {

            // Pega todos os nós remotos (exceto este)
            ClusterGroup remoteNodes = ignite.cluster().forRemotes();

            if (remoteNodes.nodes().isEmpty()) {
                System.out.println("Nenhum nó remoto encontrado, executando localmente...");
            }

            // Envia uma tarefa para todos os nós
            ignite.compute(remoteNodes).broadcast(() -> {
                System.out.println("Tarefa executada em: " + ignite.cluster().localNode().id());
            });

        }
    }
}
