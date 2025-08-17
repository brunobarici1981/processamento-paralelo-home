package Tasks;


import org.apache.ignite.compute.ComputeJobAdapter;
import org.apache.ignite.resources.IgniteInstanceResource;
import org.apache.ignite.Ignite;

public class PrimeTask extends ComputeJobAdapter {
    private final long start, end;

    // Ignite será injetado automaticamente pelo framework
    @IgniteInstanceResource
    private Ignite ignite;

    public PrimeTask(long start, long end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public Object execute() {
        long count = 0;
        for (long n = start; n <= end; n++) {
            if (isPrime(n)) count++;
        }

        System.out.println("Job [" + start + "-" + end + "] processado no nó: "
                           + ignite.cluster().localNode().consistentId());

        return count;
    }

    private boolean isPrime(long n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        long limit = (long) Math.sqrt(n);
        for (long d = 3; d <= limit; d += 2) {
            if (n % d == 0) return false;
        }
        return true;
    }
}

