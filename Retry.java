
import java.util.function.Supplier;

class Retry {
    public static void main(String[] args) {
        Supplier<Boolean> testSupplier = new Supplier<Boolean>() {
            private int attempts = 0;
            @Override
            public Boolean get() {
                attempts++;
                System.out.println("Attempt: " + attempts);
                // Succeed on the 3rd attempt
                if (attempts < 8) {
                    throw new RuntimeException("error");
                }
                return true;
            }
        };
        Retrier retrier = new Retrier(testSupplier, 5, 1000);
        retrier.Retry();
    }

    public static class Retrier {
        private int count;
        private final int maxCount;
        private int backOffMillis;
        private final Supplier<Boolean> sup;
        public Retrier(Supplier<Boolean> func, int maxRetry, int backOffMillis) {
            count = 0;
            this.backOffMillis = backOffMillis;
            maxCount = maxRetry;
            sup = func;
        }

        public void Retry() {
            System.out.println("it is retrying");
            while(count < maxCount) {
                try {
                    if (sup.get()) {
                        System.out.println("it is success");
                        return;
                    }
                } catch (Exception e) {
                    count++;
                    System.err.println("error at attempt: " + count + " - " + e.getMessage());
                    if (count >= maxCount) {
                        throw new RuntimeException("Max retries exceeded, operation failed after " + maxCount + " attempts");
                    }
                    try {
                        Thread.sleep(backOffMillis);
                        backOffMillis *= 2; // Exponential backoff
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        System.err.println("Thread was interrupted during sleep.");
                        return;
                    }
                    // Continue to next iteration instead of breaking
                }
            }
        }
    }
}