package TextFormatter;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class DocumentFormatStyleTest {
    //Execution test for user story 1
    @Test
    public void plainDocumentTest(){
        DocumentFormatStyle df = new DocumentFormatStylePlain();
        Document d  = new Document("This a plain text document", df, "PlainText");
        d.performDocumentSave();
    }

    //Execution test for user story 2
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

    //Execution test for 3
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

    // Execution test for user story 4
    @Test
    public void changeDocFormat(){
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

        File htmlPlainText = new File("testResources/htmlPlainText");
        String p = "";

        try (Scanner myReader = new Scanner(htmlPlainText)) {
            while (myReader.hasNextLine()) {
                p += myReader.nextLine() + "\n";
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        DocumentFormatStyle df = new DocumentFormatStylePlain();
        Document d  = new Document(p, df, "changeDocV1"); //Need to change file names to constants
        d.performDocumentSave();

        d.setDocumentName("changeDocV2");
        d.setDocumentContent(p);
        d.setDocumentFormat(new DocumentFormatStyleHTML());
        d.performDocumentSave();

        d.setDocumentName("changeDocV3");
        d.setDocumentContent(s);
        d.setDocumentFormat(new DocumentFormatStyleMarkdown());
        d.performDocumentSave();
    }

    // Execution test for user story 6
    @Test
    public void customTypeXML(){
        File xmlPlainText = new File("testResources/xmlPlainText");
        String s = "";

        try (Scanner myReader = new Scanner(xmlPlainText)) {
            while (myReader.hasNextLine()) {
                s += myReader.nextLine() + "\n";
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        System.out.println(xmlPlainText.exists());
        System.out.println(s);
        DocumentFormatStyle df = new DocumentFormatStyleCustom("xml");
        Document d  = new Document(s, df, "xmlTestDoc");
        d.performDocumentSave();
    }

    // Execution test for user story 6
    @Test
    public void customTypeJson(){
        File jsonPlainText = new File("testResources/jsonPlainText");
        String s = "";

        try (Scanner myReader = new Scanner(jsonPlainText)) {
            while (myReader.hasNextLine()) {
                s += myReader.nextLine() + "\n";
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        System.out.println(jsonPlainText.exists());
        System.out.println(s);
        DocumentFormatStyle df = new DocumentFormatStyleCustom("json");
        Document d  = new Document(s, df, "jsonTestDoc");
        d.performDocumentSave();
    }
}