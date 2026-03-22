public class CommandHandler {

    public static void handleCommand(String input) {
        try {
            if (input.startsWith("search")) {
                String query = input.replaceFirst("search", "").trim();
                Utility.openWebsite("https://www.google.com/search?q=" + query);

            } else if (input.startsWith("play") || input.startsWith("youtube")) {
                String query = input.replaceFirst("play", "")
                        .replaceFirst("youtube", "")
                        .trim();
                Utility.playYouTube(query);

            } else if (input.startsWith("open")) {
                String app = input.replaceFirst("open", "").trim();
                Utility.openApplication(app);

            } else if (input.equals("time")) {
                Utility.showTime();

            } else if (input.equals("date")) {
                Utility.showDate();

            } else if (input.equals("help")) {
                showHelp();

            } else {
                System.out.println("❓ Unknown command. Type 'help'");
            }

        } catch (Exception e) {
            System.out.println("⚠️ Error: " + e.getMessage());
        }
    }

    private static void showHelp() {
        System.out.println("\nAvailable Commands:");
        System.out.println("search <query>");
        System.out.println("play <song/video>");
        System.out.println("open <application>");
        System.out.println("time");
        System.out.println("date");
        System.out.println("exit");
    }
}
