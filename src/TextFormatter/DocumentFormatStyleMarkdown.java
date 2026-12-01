package TextFormatter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DocumentFormatStyleMarkdown implements DocumentFormatStyle{
    // Method implements user story 5 for mark down docs
    public void saveFormat(Document d){
        Path filePath = Path.of(d.getDocumentName() + ".md") ;
        try{
            Files.writeString(filePath, d.getDocumentContent());
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
