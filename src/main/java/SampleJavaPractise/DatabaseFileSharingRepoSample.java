package SampleJavaPractise;

public class DatabaseFileSharingRepoSample implements NoteShareRepositorySample{

    @Override
    public void save(String note) {
        System.out.println("Sharing Note: " + note);
    }

}
