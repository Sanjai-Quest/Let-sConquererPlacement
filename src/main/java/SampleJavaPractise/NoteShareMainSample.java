package SampleJavaPractise;

public class NoteShareMainSample {

    public static void main(String[] args) {
        NoteShareRepositorySample repo = new NoteShareRepositorySample();
        NoteShareServiceSample service = new NoteShareServiceSample(repo);
        service.createNote("Learn Java");
    }
}
