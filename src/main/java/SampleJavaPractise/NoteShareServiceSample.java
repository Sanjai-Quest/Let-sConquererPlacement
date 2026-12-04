package SampleJavaPractise;

public class NoteShareServiceSample {

    private final NoteShareRepositorySample repo;

    NoteShareServiceSample(NoteShareRepositorySample repo) {
        this.repo = repo;
    }

    public void createNote(String note) {
        repo.save(note);
    }

}
