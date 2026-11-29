interface DocumentExporter {
    String export(String documentName, String content);
}

interface DocumentPreviewer {
    String preview(String content);
}

interface DocumentEncryptor {
    String encrypt(String content, String password);
}

// Exports documents as PDF and supports previewing and encryption.
// TODO 1: Update this class declaration so PdfExporter implements an interface
//         for every capability it supports (see the comment above).
class PdfExporter implements DocumentExporter,DocumentPreviewer,DocumentEncryptor {

    @Override
    public String export(String documentName, String content) {
        // TODO 2: Validate the document name and content.
        // TODO 3: Return "PDF export completed: " followed by the document name.
        validateDocument(documentName,content);
        return "PDF export completed: " + documentName;


    }

    @Override
    public String preview(String content) {
        // TODO 4: Validate the content.
        // TODO 5: Return "PDF Preview: " followed by the content.
        validateContent(content);
        return "PDF Preview: " + content;
    }

    @Override
    public String encrypt(String content, String password) {
        // TODO 6: Validate the content first, then the password.
        // TODO 7: Return "PDF document encrypted successfully".
        validateContent(content);
        if(password==null || password.isBlank()){
            throw new IllegalArgumentException("Password is required");
        }

        return "PDF document encrypted successfully";
    }

    private void validateDocument(String documentName, String content) {
        if (documentName == null || documentName.isBlank()) {
            throw new IllegalArgumentException("Document name is required");
        }
        validateContent(content);
    }

    private void validateContent(String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Document content is required");
        }
    }
}

// Exports documents as CSV and supports previewing.
// TODO 8: Update this class declaration so CsvExporter implements an interface
//         for every capability it supports (see the comment above).
class CsvExporter implements DocumentExporter,DocumentPreviewer {

    @Override
    public String export(String documentName, String content) {
        // TODO 9: Validate the document name and content.
        // TODO 10: Return "CSV export completed: " followed by the document name.
        validateDocument(documentName,content);



        
        return "CSV export completed: " + documentName;
    }

    @Override
    public String preview(String content) {
        // TODO 11: Validate the content.
        // TODO 12: Return "CSV Preview: " followed by the content.
        validateContent(content);
        return "CSV Preview: " + content;
    }

    private void validateDocument(String documentName, String content) {
        if (documentName == null || documentName.isBlank()) {
            throw new IllegalArgumentException("Document name is required");
        }
        validateContent(content);
    }

    private void validateContent(String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Document content is required");
        }
    }
}

// Exports documents as JSON without preview or encryption capabilities.
class JsonExporter implements DocumentExporter {

    @Override
    public String export(String documentName, String content) {
        // TODO 13: Validate the document name, then the content.
        // TODO 14: Return "JSON export completed: " followed by the document name.
        if (documentName == null || documentName.isBlank()) {
            throw new IllegalArgumentException("Document name is required");
        }

        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Document content is required");
        }

        return "JSON export completed: " + documentName;
    }
}

// Depends on the DocumentExporter abstraction, not a specific exporter.
class ReportService {
    private final DocumentExporter exporter;

    public ReportService(DocumentExporter exporter) {
        if (exporter == null) {
            throw new IllegalArgumentException("Document exporter cannot be null");
        }

        this.exporter = exporter;
    }

    public String exportReport(String documentName, String content) {
        // TODO 15: Reject a null or blank document name before delegating.
        // TODO 16: Delegate to the injected exporter and return its result.
        if (documentName == null || documentName.isBlank()) {
            throw new IllegalArgumentException("Document name is required");
        }

        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Document content is required");
        }

        return "JSON export completed: " + documentName;
    }
}

public class DocumentExportSystem{
    public static void main(String[] args) {
        String documentName = "StudentReport";
        String content = "Student: Alice, Score: 95";

        ReportService pdfReportService = new ReportService(new PdfExporter());

        ReportService csvReportService = new ReportService(new CsvExporter());

        ReportService jsonReportService = new ReportService(new JsonExporter());

        System.out.println(pdfReportService.exportReport(documentName, content));

        System.out.println(csvReportService.exportReport(documentName, content));

        System.out.println(jsonReportService.exportReport(documentName, content));

        DocumentPreviewer previewer = new PdfExporter();
        System.out.println(previewer.preview(content));

        DocumentEncryptor encryptor = new PdfExporter();
        System.out.println(encryptor.encrypt(content, "secure123"));
    }
}


