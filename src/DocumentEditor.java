import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * DocumentEditorClient
 */
public class DocumentEditor {
    // list of strings which contains the documents
    private List<String> documentElements;
    private String renderedDocuments;

    // constructor
    public DocumentEditor() {
        documentElements = new ArrayList<>();
        renderedDocuments = "";
    }

    // Now add test as plain string
    public void addText(String text) {
        documentElements.add(text);
    }

    // adds an image represneted by its file path
    public void addImage(String imagePath) {
        documentElements.add(imagePath);
    }

    // renders the doc by checking the type of each element at runtime
    public String renderDocument() {
        if (renderedDocuments.isEmpty()) {
            StringBuilder result = new StringBuilder();
            // render elements present in documentElements
            for (String element : documentElements) {
                if (element.length() > 4
                        && (element.endsWith(".jpg") || element.endsWith(".png"))) {
                    result.append(element).append("\n");
                } else {
                    result.append(element).append("\n");
                }
            }
            renderedDocuments = result.toString();
        }
        return renderedDocuments;
    }

    // persistence class to save the file
    public void saveToFile() {
        try {
            FileWriter writer = new FileWriter("document.txt");
            writer.write(renderDocument());
            writer.close();
            System.out.println("Document saved to document.txt");
        } catch (IOException e) {
            System.out.println("Error: Unable to open file for writing");
        }
    }

}