
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MainApplication {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Diaries diaries = new Diaries();

        boolean running = true;

        while (running) {

            System.out.println("""
                    
                    PERSONAL DIARY MANAGEMENT SYSTEM
                    1. Create Diary
                    2. Find Diary
                    3. Delete Diary
                    4. Exit
                    """);

            System.out.print("Enter your choice: ");
            int choice = readInt(input);

            switch (choice) {

                case 1:
                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    try {
                        diaries.createDiary(username, password);

                        Diary newDiary = diaries.findDiaryByUsername(username);
                        newDiary.lockDiary();

                        System.out.println("Diary created successfully.");

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String searchUsername = input.nextLine();

                    try {
                        Diary diary = diaries.findDiaryByUsername(searchUsername);

                        if (diary == null) {
                            System.out.println("Diary not found.");
                            break;
                        }

                        if (diary.isLocked()) {

                            System.out.print("Enter password: ");
                            String enteredPassword = input.nextLine();

                            diary.unlockDiary(enteredPassword);
                        }

                        if (!diary.isLocked()) {
                            System.out.println("Diary unlocked successfully.");
                            showDiaryMenu(input, diary);
                        } else {
                            System.out.println("Incorrect password or diary locked.");
                            System.out.println(
                                    "Failed attempts: " + diary.getFailedAttempts()
                            );
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter username of diary to delete: ");
                    String deleteUsername = input.nextLine();

                    try {
                        if (diaries.deleteDiary(deleteUsername)) {
                            System.out.println("Diary deleted successfully.");
                        } else {
                            System.out.println("Diary not found.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Thank you for using the diary system.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }

    public static void showDiaryMenu(Scanner input, Diary diary) {

        boolean diaryOpen = true;

        while (diaryOpen) {

            System.out.println("""
                    
                    DIARY MENU
                    1. Add Entry
                    2. Find Entry By ID
                    3. Find Entry By Keyword
                    4. Find Entry By Date
                    5. Update Entry
                    6. Delete Entry
                    7. Recover Deleted Entry
                    8. Change Password
                    9. Lock Diary and Return
                    """);

            System.out.print("Enter your choice: ");
            int choice = readInt(input);

            switch (choice) {

                case 1:
                    System.out.print("Enter entry title: ");
                    String title = input.nextLine();

                    System.out.print("Enter entry body: ");
                    String body = input.nextLine();

                    try {
                        diary.createEntry(title, body);
                        System.out.println("Entry added successfully.");

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Enter entry ID: ");
                    int entryId = readInt(input);

                    try {
                        Entry foundEntry = diary.findEntryById(entryId);

                        if (foundEntry != null) {
                            displayEntry(foundEntry);
                        } else {
                            System.out.println("Entry not found.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("Enter keyword: ");
                    String keyword = input.nextLine();

                    try {
                        List<Entry> keywordResults =
                                diary.findEntriesByKeyword(keyword);

                        if (keywordResults.isEmpty()) {
                            System.out.println("No matching entries found.");
                        } else {
                            for (Entry entry : keywordResults) {
                                displayEntry(entry);
                            }
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Enter date (yyyy-MM-dd): ");
                    String dateInput = input.nextLine();

                    try {
                        LocalDate date = LocalDate.parse(dateInput);

                        List<Entry> dateResults =
                                diary.findEntriesByDate(date);

                        if (dateResults.isEmpty()) {
                            System.out.println("No entries found for this date.");
                        } else {
                            for (Entry entry : dateResults) {
                                displayEntry(entry);
                            }
                        }

                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format. Use yyyy-MM-dd.");
                    }
                    break;

                case 5:
                    System.out.print("Enter entry ID to update: ");
                    int updateId = readInt(input);

                    System.out.print("Enter new title: ");
                    String newTitle = input.nextLine();

                    System.out.print("Enter new body: ");
                    String newBody = input.nextLine();

                    try {
                        if (diary.updateEntry(updateId, newTitle, newBody)) {
                            System.out.println("Entry updated successfully.");
                        } else {
                            System.out.println("Entry not found.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 6:
                    System.out.print("Enter entry ID to delete: ");
                    int deleteId = readInt(input);

                    try {
                        if (diary.deleteEntry(deleteId)) {
                            System.out.println("Entry deleted successfully.");
                        } else {
                            System.out.println("Entry not found.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 7:
                    System.out.print("Enter entry ID to recover: ");
                    int recoverId = readInt(input);

                    try {
                        if (diary.recoverEntry(recoverId)) {
                            System.out.println("Entry recovered successfully.");
                        } else {
                            System.out.println("Deleted entry not found.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 8:
                    System.out.print("Enter old password: ");
                    String oldPassword = input.nextLine();

                    System.out.print("Enter new password: ");
                    String newPassword = input.nextLine();

                    try {
                        if (diary.changePassword(oldPassword, newPassword)) {
                            System.out.println("Password changed successfully.");
                        } else {
                            System.out.println("Incorrect old password.");
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 9:
                    diary.lockDiary();
                    diaryOpen = false;
                    System.out.println("Diary locked successfully.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void displayEntry(Entry entry) {

        System.out.println("""
                
                ENTRY DETAILS
                Entry ID: """ + entry.getId() + "\n" +
                "Title: " + entry.getTitle() + "\n" +
                "Body: " + entry.getBody() + "\n" +
                "Date Created: " + entry.getDateCreated());
    }

    public static int readInt(Scanner input) {

        while (true) {

            try {
                return Integer.parseInt(input.nextLine());

            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
