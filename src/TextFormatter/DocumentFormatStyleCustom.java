package TextFormatter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DocumentFormatStyleCustom implements DocumentFormatStyle{
    private String docType;

    public DocumentFormatStyleCustom(String dt){
        docType = dt;
    }

    // Method implements user story 5 for custom docs
    @Override
    public void saveFormat(Document d){
        if(docType != null){
            Path filePath = Path.of(d.getDocumentName() + "." + docType) ;
            try{
                Files.writeString(filePath, d.getDocumentContent());
            } catch (IOException e){
                e.printStackTrace();
            }
        }
    }


}
