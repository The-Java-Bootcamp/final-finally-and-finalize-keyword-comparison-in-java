public class FinalizeDemo {
    static class OldResource {
        private final int id;

        OldResource(int id) {
            this.id = id;
            System.out.println("OldResource " + id + " created");
        }

        @Override
        @Deprecated
        protected void finalize() {
            // May never be called. Timing is completely unpredictable.
            System.out.println("finalize() called for resource " + id);
        }
    }

    static class ModernResource implements AutoCloseable {
        private final int id;

        ModernResource(int id) {
            this.id = id;
            System.out.println("ModernResource " + id + " created");
        }

        public void use() {
            System.out.println("Using resource " + id);
        }

        @Override
        public void close() {
            // Called deterministically when the try-with-resources block exits
            System.out.println("ModernResource " + id + " closed");
        }
    }

    static void demonstrateOldWay() {
        for (int i = 0; i < 3; i++) {
            OldResource resource = new OldResource(i);
        }
        System.gc(); // Requesting GC — finalize may or may not run
    }

    static void demonstrateModernWay() {
        try (ModernResource resource = new ModernResource(1)) {
            resource.use();
        }
        // close() guaranteed to have run by this point
    }

    public static void main(String[] args) {
        System.out.println("--- Old approach (finalize) ---");
        demonstrateOldWay();

        System.out.println("\n--- Modern approach (AutoCloseable) ---");
        demonstrateModernWay();
    }
}