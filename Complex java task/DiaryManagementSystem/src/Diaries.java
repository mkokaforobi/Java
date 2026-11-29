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

        for (int diary = 0; diary < diaries.size(); diary++) {

            if (diaries.get(diary).getUsername().equals(username)) {

                diaries.remove(diary);

                return true;
            }
        }

        return false;
    }


}