public class A08_TemplateMethodReport {
    static abstract class ReportGenerator {
        public final void generate() {
            String raw = fetchData();
            String formatted = format(raw);
            export(formatted);
        }

        protected String fetchData() {
            return "Placement_Results_2026";
        }

        protected abstract String format(String data);

        protected abstract void export(String content);
    }

    static class CsvReport extends ReportGenerator {
        @Override
        protected String format(String data) {
            return data.replace("_", ",");
        }

        @Override
        protected void export(String content) {
            System.out.println("Exported CSV: " + content);
        }
    }

    static class JsonReport extends ReportGenerator {
        @Override
        protected String format(String data) {
            return "{\"report\":\"" + data + "\"}";
        }

        @Override
        protected void export(String content) {
            System.out.println("Exported JSON: " + content);
        }
    }

    public static void main(String[] args) {
        new CsvReport().generate();
        new JsonReport().generate();
    }
}
