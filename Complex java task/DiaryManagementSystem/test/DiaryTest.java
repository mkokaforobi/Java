
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    private Diary diary;

    @BeforeEach
    void setUp() {
        diary = new Diary("Mk", "1234");
    }

    @Test
    void testThatDiaryCanBeCreated() {
        assertNotNull(diary);
    }

    @Test
    void testThatNewDiaryIsEmpty() {
        assertEquals(0, diary.getEntries().size());
    }

    @Test
    void testThatICanAddEntryToDiary() {
        diary.createEntry("My First Day", "Today I started learning Java");

        assertEquals(1, diary.getEntries().size());
    }

    @Test
    void testThatDiaryCanBeLocked() {
        diary.lockDiary();

        assertTrue(diary.isLocked());
    }

    @Test
    void testThatDiaryCanBeUnlockedWithCorrectPassword() {
        diary.lockDiary();
        diary.unlockDiary("1234");

        assertFalse(diary.isLocked());
    }

    @Test
    void testThatDiaryLocksAfterThreeWrongAttempts() {
        diary.lockDiary();

        diary.unlockDiary("1111");
        diary.unlockDiary("2222");
        diary.unlockDiary("3333");

        assertTrue(diary.isLocked());
        assertEquals(3, diary.getFailedAttempts());
    }

    @Test
    void testThatSuccessfulUnlockResetsFailedAttempts() {
        diary.lockDiary();

        diary.unlockDiary("1111");
        diary.unlockDiary("1234");

        assertEquals(0, diary.getFailedAttempts());
        assertFalse(diary.isLocked());
    }

    @Test
    void testThatDiaryPasswordCanBeChanged() {
        diary.changePassword("1234", "5678");

        diary.lockDiary();
        diary.unlockDiary("5678");

        assertFalse(diary.isLocked());
    }

    @Test
    void testThatWrongOldPasswordCannotChangePassword() {
        boolean result = diary.changePassword("9999", "5678");

        assertFalse(result);

        diary.lockDiary();
        diary.unlockDiary("5678");

        assertTrue(diary.isLocked());
    }

    @Test
    void testThatDiaryCanFindEntryById() {
        diary.createEntry("My First Day", "Today I started learning Java");

        Entry foundEntry = diary.findEntryById(1);

        assertNotNull(foundEntry);
        assertEquals("My First Day", foundEntry.getTitle());
    }

    @Test
    void testThatDiaryCanFindEntryByKeyword() {
        diary.createEntry("My First Day", "Today I started learning Java");

        assertEquals(1, diary.findEntriesByKeyword("Java").size());
    }

    @Test
    void testThatDiaryCanFindEntryByDate() {
        diary.createEntry("My First Day", "Today I started learning Java");

        assertEquals(1, diary.findEntriesByDate(LocalDate.now()).size());
    }

    @Test
    void testThatDiaryEntryCanBeUpdated() {
        diary.createEntry("My First Day", "Today I started learning Java");

        boolean result = diary.updateEntry(
                1,
                "My First Day at Semicolon",
                "Today I started learning software engineering"
        );

        assertTrue(result);

        assertEquals(
                "My First Day at Semicolon",
                diary.getEntries().get(0).getTitle()
        );

        assertEquals(
                "Today I started learning software engineering",
                diary.getEntries().get(0).getBody()
        );
    }

    @Test
    void testThatDiaryEntryCanBeDeleted() {
        diary.createEntry("My First Day", "Today I started learning Java");

        boolean result = diary.deleteEntry(1);

        assertTrue(result);
        assertEquals(0, diary.getEntries().size());
    }

    @Test
    void testThatDeletedEntryCanBeRecovered() {
        diary.createEntry("My First Day", "Today I started learning Java");

        diary.deleteEntry(1);

        boolean result = diary.recoverEntry(1);

        assertTrue(result);
        assertEquals(1, diary.getEntries().size());
        assertEquals("My First Day", diary.getEntries().get(0).getTitle());
    }

    // NEGATIVE TESTS

    @Test
    void testThatDiaryCannotBeCreatedWithEmptyUsername() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Diary("", "1234");
        });
    }

    @Test
    void testThatEntryCannotBeCreatedWithEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            diary.createEntry("", "Today I started learning Java");
        });
    }

    @Test
    void testThatDiaryCannotFindEntryWithEmptyKeyword() {
        assertThrows(IllegalArgumentException.class, () -> {
            diary.findEntriesByKeyword("");
        });
    }

    @Test
    void testThatDiaryCannotFindEntryWithInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> {
            diary.findEntryById(0);
        });
    }

    @Test
    void testThatLockedDiaryCannotAcceptNewEntry() {
        diary.lockDiary();

        assertThrows(IllegalStateException.class, () -> {
            diary.createEntry("My First Day", "Today I started learning Java");
        });
    }

    @Test
    void testThatDiaryCannotChangePasswordWithEmptyNewPassword() {
        assertThrows(IllegalArgumentException.class, () -> {
            diary.changePassword("1234", "");
        });
    }
}
