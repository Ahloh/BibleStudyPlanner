import java.util.*;

public class BibleStudyPlanner {
    private static Scanner scanner = new Scanner(System.in);
    private static List<String> notes = new ArrayList<>();
    private static List<String> prayers = new ArrayList<>();
    
    private static String[] dailyReading = {
        "Genesis 1:1 - In the beginning, God created the heavens and the earth.",
        "Romans 6:23 - For the wages of sin is death, but the gift of God is eternal life in Christ Jesus our Lord.",
        "Psalms 23:1-3 - The LORD is my shepherd; I shall not want. He makes me lie down in green pastures; He leads me beside still waters. He restores my soul; He leads me in the paths of righteousness for His name's sake."
};

    private static String[] verses = {
            "John 3:16 - For God so loved the world...",
            "Philippians 4:13 - I can do all things through Christ...",
            "Jeremiah 29:11 - For I know the plans I have for you..."
    };

    public static void main(String[] args) {
        XmlStorage.loadData(notes, prayers);
        while (true) {
            System.out.println("\nBible Study Planner");
            System.out.println("1. View Daily Reading");
            System.out.println("2. Get Verse of the Day");
            System.out.println("3. Add a Note");
            System.out.println("4. View Notes");
            System.out.println("5. Add a Prayer Request");
            System.out.println("6. View Prayer Requests");
            System.out.println("7. Remove a Note");
            System.out.println("8. Remove a Prayer Request");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                 System.out.println("Please enter a valid number.");
                 scanner.nextLine();
                    return;
                }

                 int choice = scanner.nextInt();
                 scanner.nextLine(); // Consume newlinint choe

            switch (choice) {
                case 1:
                    System.out.println("\nToday's Reading: " + getRandomReading());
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
                    removeNote();
                    break;
                 case 8:
                    removePrayer();
                     break;
                 case 9:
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
    
    private static String getRandomReading() {
        Random random = new Random();
        return dailyReading[random.nextInt(dailyReading.length)];
    }

    private static void addNote() {
        System.out.print("Enter your note: ");
        String note = scanner.nextLine();
        notes.add(note);
        XmlStorage.saveData(notes, prayers);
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
        XmlStorage.saveData(notes, prayers);
        System.out.println("Prayer request added!");
    }

    private static void viewPrayers() {
        System.out.println("\nYour Prayer Requests:");
        for (String prayer : prayers) {
            System.out.println("- " + prayer);
        }
    }
    
    private static void removeNote() {

    if (notes.isEmpty()) {
        System.out.println("There are no notes to remove.");
        return;
    }

    System.out.println("\nYour Notes:");

    for (int i = 0; i < notes.size(); i++) {
        System.out.println((i + 1) + ". " + notes.get(i));
    }

    System.out.print("Enter the number of the note to remove: ");

    int choice = scanner.nextInt();
    scanner.nextLine();

    if (choice >= 1 && choice <= notes.size()) {

        notes.remove(choice - 1);

        XmlStorage.saveData(notes, prayers);

        System.out.println("Note successfully removed!");

    } else {
        System.out.println("Invalid note selection.");
    }
}
    
    private static void removePrayer() {

    if (prayers.isEmpty()) {
        System.out.println("There are no prayer requests to remove.");
        return;
    }

    System.out.println("\nYour Prayer Requests:");

    for (int i = 0; i < prayers.size(); i++) {
        System.out.println((i + 1) + ". " + prayers.get(i));
    }

    System.out.print("Enter the number of the prayer request to remove: ");

    int choice = scanner.nextInt();
    scanner.nextLine();

    if (choice >= 1 && choice <= prayers.size()) {

        prayers.remove(choice - 1);

        XmlStorage.saveData(notes, prayers);

        System.out.println("Prayer request successfully removed!");

    } else {
        System.out.println("Invalid prayer request selection.");
    }
}
    
}