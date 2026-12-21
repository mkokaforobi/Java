
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiariesTest {

    private Diaries diaries;

    @BeforeEach
    void setUp() {
        diaries = new Diaries();
    }

    @Test
    void testThatDiariesCanBeCreated() {
        assertNotNull(diaries);
    }

    @Test
    void testThatADiaryCanBeAdded() {
        diaries.createDiary("Ada", "1234");

        assertEquals(1, diaries.getDiaries().size());
    }

    @Test
    void testThatDiaryCanBeFoundByUsername() {
        diaries.createDiary("Ada", "1234");
        diaries.createDiary("Mk", "5678");

        Diary foundDiary = diaries.findDiaryByUsername("Mk");

        assertNotNull(foundDiary);
        assertEquals("Mk", foundDiary.getUsername());
    }

    @Test
    void testThatDiaryCanBeDeleted() {
        diaries.createDiary("Ada", "1234");
        diaries.createDiary("Mk", "5678");

        boolean result = diaries.deleteDiary("Ada");

        assertTrue(result);
        assertEquals(1, diaries.getDiaries().size());
        assertNull(diaries.findDiaryByUsername("Ada"));
    }

    // NEGATIVE TESTS

    @Test
    void testThatDiaryCannotBeCreatedWithDuplicateUsername() {
        diaries.createDiary("Ada", "1234");

        assertThrows(IllegalArgumentException.class, () -> {
            diaries.createDiary("Ada", "5678");
        });
    }

    @Test
    void testThatDiaryCannotBeCreatedWithEmptyPassword() {
        assertThrows(IllegalArgumentException.class, () -> {
            diaries.createDiary("Ada", "");
        });
    }

    @Test
    void testThatDiaryCannotBeFoundWithEmptyUsername() {
        assertThrows(IllegalArgumentException.class, () -> {
            diaries.findDiaryByUsername("");
        });
    }

    @Test
    void testThatDiaryCannotBeDeletedWithEmptyUsername() {
        assertThrows(IllegalArgumentException.class, () -> {
            diaries.deleteDiary("");
        });
    }
}
