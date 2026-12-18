public class I13_ProtectedAccessAcrossHierarchy {
    static class DataPipeline {
        public final void run(String raw) {
            String cleaned = clean(raw);
            String transformed = transform(cleaned);
            System.out.println("Output: " + transformed);
        }

        protected String clean(String input) {
            return input.trim();
        }

        protected String transform(String input) {
            return input;
        }
    }

    static class UppercasePipeline extends DataPipeline {
        @Override
        protected String transform(String input) {
            return input.toUpperCase();
        }
    }

    public static void main(String[] args) {
        DataPipeline pipeline = new UppercasePipeline();
        pipeline.run("   placement training   ");
    }
}
