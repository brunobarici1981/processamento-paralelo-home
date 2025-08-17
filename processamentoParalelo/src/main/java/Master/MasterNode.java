package Master;


import org.apache.ignite.Ignite;
import org.apache.ignite.Ignition;
import org.apache.ignite.compute.ComputeJob;
import org.apache.ignite.compute.ComputeJobResult;
import org.apache.ignite.compute.ComputeTaskAdapter;

import Config.IgniteConfig;
import Tasks.PrimeTask;

import org.apache.ignite.cluster.ClusterNode;

import java.util.*;

public class MasterNode {
    public static void main(String[] args) {
        try (Ignite ignite = Ignition.start(IgniteConfig.getConfig())) {
            ignite.cluster().active(true);

            long max = 200_000L;
            int chunks = 8;
            long chunkSize = max / chunks;

            List<PrimeTask> tasks = new ArrayList<>();
            long start = 1;
            while (start <= max) {
                long end = Math.min(start + chunkSize - 1, max);
                tasks.add(new PrimeTask(start, end));
                start = end + 1;
            }

            long total = ignite.compute().execute(new ComputeTaskAdapter<Void, Long>() {
                @Override
                public Map<? extends ComputeJob, ClusterNode> map(List<ClusterNode> subgrid, Void arg) {
                    Map<ComputeJob, ClusterNode> jobs = new HashMap<>();
                    int i = 0;
                    for (PrimeTask task : tasks) {
                        jobs.put(task, subgrid.get(i % subgrid.size()));
                        i++;
                    }
                    return jobs;
                }

                @Override
                public Long reduce(List<ComputeJobResult> results) {
                    long sum = 0;
                    for (ComputeJobResult res : results) {
                        sum += (long) res.getData();
                    }
                    return sum;
                }
            }, null);

            System.out.println("Total de primos até " + max + " = " + total);
        }
    }
}
