package SampleJavaPractise;

public class FileShareRepositorySample implements NoteShareRepositorySample{

    @Override
    public void save(String note) {
        System.out.println("Sharing Note: " + note);
    }

}
