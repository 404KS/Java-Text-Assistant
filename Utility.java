import java.awt.Desktop;
import java.net.URI;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utility {

    public static void openWebsite(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
            System.out.println("🌐 Opening: " + url);
        } catch (Exception e) {
            System.out.println("⚠️ Could not open browser.");
        }
    }

    public static void playYouTube(String query) {
        try {
            String encoded = URLEncoder.encode(query + " site:youtube.com", "UTF-8");
            String url = "https://www.google.com/search?q=" + encoded + "&btnI=1";
            openWebsite(url);
        } catch (Exception e) {
            System.out.println("⚠️ Could not play video.");
        }
    }

    public static void openApplication(String appName) {
        try {
            new ProcessBuilder("cmd", "/c", "start " + appName).start();
            System.out.println("📂 Opening: " + appName);
        } catch (Exception e) {
            System.out.println("⚠️ Could not open application.");
        }
    }

    public static void showTime() {
        LocalDateTime now = LocalDateTime.now();
        String time = now.format(DateTimeFormatter.ofPattern("hh:mm:ss a"));
        System.out.println("⏰ Time: " + time);
    }

    public static void showDate() {
        LocalDateTime now = LocalDateTime.now();
        String date = now.format(DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy"));
        System.out.println("📅 Date: " + date);
    }
}