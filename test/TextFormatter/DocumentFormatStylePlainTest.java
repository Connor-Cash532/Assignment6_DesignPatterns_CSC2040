package TextFormatter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DocumentFormatStylePlainTest {
    @Test
    public void plainDocumentTest(){
        DocumentFormatStyle df = new DocumentFormatStylePlain();
        Document d  = new Document("This a plain text document", df, "PlainText");
        d.performDocumentSave();
    }

}