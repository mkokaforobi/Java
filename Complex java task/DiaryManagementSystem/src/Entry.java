
import java.time.LocalDate;

public class Entry {

    private int id;
    private String title;
    private String body;
    private LocalDate dateCreated;

    public Entry(int id, String title, String body) {

        if (id <= 0) {
            throw new IllegalArgumentException("Entry ID must be positive.");
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Entry title cannot be empty.");
        }

        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Entry body cannot be empty.");
        }

        this.id = id;
        this.title = title;
        this.body = body;
        this.dateCreated = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public LocalDate getDateCreated() {
        return dateCreated;
    }

    public void setTitle(String title) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Entry title cannot be empty.");
        }

        this.title = title;
    }

    public void setBody(String body) {

        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Entry body cannot be empty.");
        }

        this.body = body;
    }
}
