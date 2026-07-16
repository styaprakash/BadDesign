public class DocumentEditorClient {
    public static void main(String[] args) throws Exception {
        DocumentEditor editor = new DocumentEditor();

        editor.addText("Hello world!");
        editor.addImage("pic.jpg");
        editor.addText("This is a good Document Editor.");

        System.out.println(editor.renderDocument());

        editor.saveToFile();
    }
}
