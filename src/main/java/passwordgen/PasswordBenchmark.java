package passwordgen;

public class PasswordBenchmark {
    PasswordGenerator generator = new PasswordGenerator();
    private final int[] lengths = {10_000, 50_000, 100_000, 500_000, 1_000_000};

    // Measures the time needed to generate a password
    public long measure(PasswordConfig config){
        long startTime = System.nanoTime();
        String password = generator.generate(config);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }

    // Creates series of passwords with different configurations
    public void estimate() {
        System.out.println("=== Password Generation Benchmarks ===");
        System.out.println("----------------------------------------------------------------------------------------------");
        for (int len : lengths) {
            // Create a minimal configuration
            PasswordConfig config_min = new PasswordConfig(len, 0,0,false,false);
            long durationNano_min = measure(config_min);
            double durationMs_min = durationNano_min / 1000000.0;
            double durationSec_min = durationMs_min / 1000.0;

            // Create a maximal configuration
            PasswordConfig config_max = new PasswordConfig(len, 2,2,true,true);
            long durationNano_max = measure(config_max);
            double durationMs_max = durationNano_max / 1000000.0;
            double durationSec_max = durationMs_max / 1000.0;

            // Print an estimated runtime for a password with a specific length
            System.out.printf("Length: %,9d | Time: %8.2f - %8.2f ms (%.4f-%.4f sec) | Pool Size: %d-%d chars%n",
                    len, durationMs_min,durationMs_max, durationSec_min,durationSec_max, 26,136);
        }
        System.out.println("----------------------------------------------------------------------------------------------");
    }
}