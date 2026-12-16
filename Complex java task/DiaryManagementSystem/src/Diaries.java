
import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private List<Diary> diaries;

    public Diaries() {
        diaries = new ArrayList<>();
    }

    public void createDiary(String username, String password) {
        Diary diary = new Diary(username, password);
        diaries.add(diary);
    }

    public List<Diary> getDiaries() {
        return diaries;
    }

    public Diary findDiaryByUsername(String username) {
        for (Diary diary : diaries) {
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }

        return null;
    }

    public boolean deleteDiary(String username) {
        for (int i = 0; i < diaries.size(); i++) {
            if (diaries.get(i).getUsername().equals(username)) {
                diaries.remove(i);
                return true;
            }
        }

        return false;
    }
}
