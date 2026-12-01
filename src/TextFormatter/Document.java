package TextFormatter;

public class Document {
    private String documentContent;
    private String documentName;
    private DocumentFormatStyle documentFormat;

    public Document(String dc, DocumentFormatStyle df, String dn){
        documentContent = dc;
        documentFormat = df;
        documentName = dn;
    }

    public DocumentFormatStyle getDocumentFormat() {
        return documentFormat;
    }

    public String getDocumentContent() {
        return documentContent;
    }

    public void displayDocument(Document d){
        System.out.println(documentContent);
    }

    public String getDocumentName() {
        return documentName;
    }

    public void performDocumentSave(){
        documentFormat.saveFormat(this);
    }

    public void setDocumentFormat(DocumentFormatStyle documentFormat) {
        this.documentFormat = documentFormat;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public void setDocumentContent(String documentContent) {
        this.documentContent = documentContent;
    }
}
