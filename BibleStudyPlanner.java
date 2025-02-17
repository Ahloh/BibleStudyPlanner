import java.util.*;

public class BibleStudyPlanner {
    private static Scanner scanner = new Scanner(System.in);
    private static List<String> notes = new ArrayList<>();
    private static List<String> prayers = new ArrayList<>();
    private static String dailyReading = "Genesis 1:1 - In the beginning, God created the heavens and the earth.";

    private static String[] verses = {
            "John 3:16 - For God so loved the world...",
            "Philippians 4:13 - I can do all things through Christ...",
            "Jeremiah 29:11 - For I know the plans I have for you..."
    };

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nBible Study Planner");
            System.out.println("1. View Daily Reading");
            System.out.println("2. Get Verse of the Day");
            System.out.println("3. Add a Note");
            System.out.println("4. View Notes");
            System.out.println("5. Add a Prayer Request");
            System.out.println("6. View Prayer Requests");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.println("\nToday's Reading: " + dailyReading);
                    break;
                case 2:
                    System.out.println("\nVerse of the Day: " + getRandomVerse());
                    break;
                case 3:
                    addNote();
                    break;
                case 4:
                    viewNotes();
                    break;
                case 5:
                    addPrayer();
                    break;
                case 6:
                    viewPrayers();
                    break;
                case 7:
                    System.out.println("Goodbye! Keep studying the Word.");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static String getRandomVerse() {
        Random random = new Random();
        return verses[random.nextInt(verses.length)];
    }

    private static void addNote() {
        System.out.print("Enter your note: ");
        String note = scanner.nextLine();
        notes.add(note);
        System.out.println("Note added!");
    }

    private static void viewNotes() {
        System.out.println("\nYour Notes:");
        for (String note : notes) {
            System.out.println("- " + note);
        }
    }

    private static void addPrayer() {
        System.out.print("Enter your prayer request: ");
        String prayer = scanner.nextLine();
        prayers.add(prayer);
        System.out.println("Prayer request added!");
    }

    private static void viewPrayers() {
        System.out.println("\nYour Prayer Requests:");
        for (String prayer : prayers) {
            System.out.println("- " + prayer);
        }
    }
}
