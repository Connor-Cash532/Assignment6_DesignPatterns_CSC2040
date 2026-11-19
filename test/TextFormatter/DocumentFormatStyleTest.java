package TextFormatter;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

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
                s += myReader.nextLine() + "\n";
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

    @Test
    public void markdownDocumentTest(){
        File markdownPlainText = new File("testResources/mdPlainText");
        String s = "";

        try (Scanner myReader = new Scanner(markdownPlainText)) {
            while (myReader.hasNextLine()) {
                s += myReader.nextLine() + "\n";
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        System.out.println(markdownPlainText.exists());
        System.out.println(s);
        DocumentFormatStyle df = new DocumentFormatStyleMarkdown();
        Document d  = new Document(s, df, "markdownTestDoc");
        d.performDocumentSave();

    }

}