import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class PlaylistGenerator {

    public static void main(String[] args) {
        
        HashMap<String, ArrayList<String>> playlists = new HashMap<>();

        
        playlists.put("happy", new ArrayList<>());
        playlists.get("happy").add("Good Vibrations - The Beach Boys");
        playlists.get("happy").add("Walking on Sunshine - Katrina & The Waves");
        playlists.get("happy").add("I Gotta Feeling - Black Eyed Peas");

       
        playlists.put("sad", new ArrayList<>());
        playlists.get("sad").add("Yesterday - The Beatles");
        playlists.get("sad").add("Back to December - Taylor Swift");
        playlists.get("sad").add("Tears in Heaven - Eric Clapton");

       
        playlists.put("energetic", new ArrayList<>());
        playlists.get("energetic").add("Stronger - Kanye West");
        playlists.get("energetic").add("Eye of the Tiger - Survivor");
        playlists.get("energetic").add("Don’t Stop Me Now - Queen");

        
        Scanner scanner = new Scanner(System.in);

       
        while (true) {
            System.out.println("\n=== Mood-Based Playlist Generator ===");
            System.out.println("1. Happy");
            System.out.println("2. Sad");
            System.out.println("3. Energetic");
            System.out.println("4. Exit");
            System.out.print("Select your mood: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue; 
            }

            if (choice == 4) {
                System.out.println("Exiting playlist generator. Enjoy your day!");
                scanner.close();
                break; // Exit loop
            }

            String mood;
            switch (choice) {
                case 1:
                    mood = "happy";
                    break;
                case 2:
                    mood = "sad";
                    break;
                case 3:
                    mood = "energetic";
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
                    continue;
            }

            System.out.println("\n🎵 Your " + mood.toUpperCase() + " playlist 🎵");
            ArrayList<String> songs = playlists.get(mood);

            if (songs.isEmpty()) {
                System.out.println("No songs available for this mood.");
            } else {
                for (int i = 0; i < songs.size(); i++) {
                    System.out.println((i + 1) + ". " + songs.get(i));
                }
            }
        }
    }
}
