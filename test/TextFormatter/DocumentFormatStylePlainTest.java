package TextFormatter;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class DocumentFormatStyleTest {
    @Test
    public void plainDocumentTest(){
        DocumentFormatStyle df = new DocumentFormatStylePlain();
        Document d  = new Document("This a plain text document", df, "PlainText");
        d.performDocumentSave();
    }

    @Test
    public void htmlDocumentTest(){
        File htmlPlainText = new File("testResources/htmlPlainText");
        String s = "";

        try (Scanner myReader = new Scanner(htmlPlainText)) {
            while (myReader.hasNextLine()) {
                s += myReader.nextLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        System.out.println(htmlPlainText.exists());
        DocumentFormatStyle df = new DocumentFormatStyleHTML();
        Document d  = new Document(s, df, "htmlTestDoc");
        d.performDocumentSave();

    }

}