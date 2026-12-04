package SampleJavaPractise;

public class NoteShareMainSample {

    public static void main(String[] args) {
        NoteShareRepositorySample repo = new FileShareRepositorySample();
        NoteShareRepositorySample repo1 = new DatabaseFileSharingRepoSample();
        NoteShareServiceSample service = new NoteShareServiceSample(repo);
        NoteShareServiceSample service2 = new NoteShareServiceSample(repo1);
        service.createNote("Learn Java");
        service2.createNote("Learn Spring Boot");
    }
}
