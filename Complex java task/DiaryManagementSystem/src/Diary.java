
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Diary {

    private String username;
    private String password;
    private List<Entry> entries;
    private int nextEntryId = 1;
    private boolean locked = false;
    private int failedAttempts = 0;


    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.entries = new ArrayList<>();
    }

    public List<Entry> getEntries() {

        return entries;
    }

    public void createEntry(String title, String body) {

        Entry entry = new Entry(nextEntryId, title, body);

        entries.add(entry);

        nextEntryId++;
    }

    public void lockDiary() {

        locked = true;
    }


    public boolean isLocked() {

        return locked;
    }


    public void unlockDiary(String enteredPassword) {

        if (password.equals(enteredPassword)) {
            locked = false;
        }
    }


    public void unlockDiaryAfterFailedAttempts(String enteredPassword) {

        if (locked && failedAttempts < 3) {

            if (password.equals(enteredPassword)) {
                locked = false;
                failedAttempts = 0;
            } else {
                failedAttempts++;
            }

            if (failedAttempts == 3) {
                locked = true;
            }
        }
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }


    public void changePassword(String oldPassword, String newPassword) {

        if (password.equals(oldPassword)) {
            password = newPassword;
        }
    }

    public List<Entry> findEntriesByKeyword(String keyword) {
        List<Entry> matchingEntries = new ArrayList<>();

        for (Entry entry : entries) {
            if (entry.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || entry.getBody().toLowerCase().contains(keyword.toLowerCase())) {
                matchingEntries.add(entry);
            }
        }

        return matchingEntries;
    }


    public List<Entry> findEntriesByDate(LocalDate date) {
        List<Entry> matchingEntries = new ArrayList<>();

        for (Entry entry : entries) {
            if (entry.getDateCreated().equals(date)) {
                matchingEntries.add(entry);
            }
        }

        return matchingEntries;
    }


    public boolean updateEntry(int id, String newTitle, String newBody) {

        for (Entry entry : entries) {

            if (entry.getId() == id) {

                entry.setTitle(newTitle);
                entry.setBody(newBody);

                return true;
            }
        }

        return false;
    }

    public String getUsername() {
        return username;
    }


}
