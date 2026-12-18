public class I11_CovariantReturnType {
    static class Report {
        Report generate() {
            System.out.println("Generating generic Report");
            return new Report();
        }
    }

    static class PdfReport extends Report {
        @Override
        PdfReport generate() {
            System.out.println("Generating PdfReport (covariant return type)");
            return new PdfReport();
        }

        void exportPdf() {
            System.out.println("Exported PDF without explicit cast");
        }
    }

    public static void main(String[] args) {
        PdfReport factory = new PdfReport();
        PdfReport doc = factory.generate();
        doc.exportPdf();
    }
}
