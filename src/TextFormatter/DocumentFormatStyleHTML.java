package TextFormatter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DocumentFormatStyleHTML implements DocumentFormatStyle{
    // Method implements user story 5 for html docs
    @Override
    public void saveFormat(Document d){
        Path filePath = Path.of(d.getDocumentName() + ".html") ;
        try{
            Files.writeString(filePath, d.getDocumentContent());
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
