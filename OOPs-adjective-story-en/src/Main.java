import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    private static final String PLACEHOLDER = "__";

    public static void main(String[] args) {
      
        Scanner scanner = new Scanner(System.in);
        Path storyPath = Paths.get("story.txt");
        Path adjectivesPath = Paths.get("adjectives.txt");

        try {
            // read story file line by line 
            StringBuilder sb = new StringBuilder();
            BufferedReader br = new BufferedReader(new FileReader(storyPath.toFile()));
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            br.close();
            String storyTemplate = sb.toString();

            // read adjectives
            List<String> suggestions = new ArrayList<String>();
            BufferedReader br2 = new BufferedReader(new FileReader(adjectivesPath.toFile()));
            while ((line = br2.readLine()) != null) {
                line = line.trim();
                if (!line.equals("")) {
                    suggestions.add(line);
                }
            }
            br2.close();

            // main menu loop
            while (true) {
                System.out.println("Menu:");
                System.out.println("1. Create adjective story automatically");
                System.out.println("2. Create adjective story with your own adjectives");
                System.out.println("3. Exit");
                System.out.print("Choose (1-3): ");
                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    createAutomatic(storyTemplate, suggestions);
                } else if (choice.equals("2")) {
                    createWithUserInput(storyTemplate, suggestions, scanner);
                } else if (choice.equals("3")) {
                    System.out.println("Bye bye");
                    break;
                } else {
                    System.out.println("Invalid choice, please enter 1, 2 or 3.");
                }
            }

        } catch (IOException e) {
            System.err.println("Error reading files: " + e.getMessage());
        }
    }

    private static void createAutomatic(String template, List<String> suggestions) throws IOException {
        
        int needed = countPlaceholders(template);
        if (needed == 0) {
            System.out.println("No placeholders (\"__\") found in story template.");
            return;
        }
        if (suggestions.size() < needed) {
            System.out.println("Not enough adjectives in suggestions file. Need " + needed + " but have " + suggestions.size());
            return;
        }

        // make a copy and shuffle, then take first 
        List<String> pick = new ArrayList<String>();
        for (String s : suggestions) pick.add(s);
        Collections.shuffle(pick);
        List<String> chosen = new ArrayList<String>();
        // using remove(0) in loop
        for (int i = 0; i < needed; i++) {
            chosen.add(pick.remove(0));
        }

        String result = applyAdjectives(template, chosen);
        Path out = Paths.get("story_" + Instant.now().toEpochMilli() + ".txt");
        // write writer
        try {
            java.nio.file.Files.writeString(out, result);
        } catch (IOException ex) {
            System.err.println("Failed to write output: " + ex.getMessage());
            return;
        }
        System.out.println("Saved story to: " + out.toString());
    }

    private static void createWithUserInput(String template, List<String> suggestions, Scanner scanner) throws IOException {
        int needed = countPlaceholders(template);
        if (needed == 0) {
            System.out.println("No placeholders (\"__\") found in story template.");
            return;
        }
        System.out.println("You need to enter " + needed + " adjectives (one per prompt).\n");
        List<String> user = new ArrayList<String>();
        for (int i = 0; i < needed; i++) {
            System.out.print("Enter adjective " + (i + 1) + " (or leave blank to use random from suggestions): ");
            String line = scanner.nextLine().trim();
            if (line.equals("")) {
                user.add(null);
            } else {
                user.add(line);
            }
        }

        // fill blanks 
        List<String> picks = new ArrayList<String>();
        for (String s : suggestions) picks.add(s);
        Collections.shuffle(picks);
        int p = 0;
        for (int i = 0; i < user.size(); i++) {
            if (user.get(i) == null) {
                if (p >= picks.size()) {
                    System.out.println("Not enough suggestion words to fill blanks. Aborting.");
                    return;
                }
                user.set(i, picks.get(p));
                p = p + 1; // increment
            }
        }

        // randomize order 
        Collections.shuffle(user);

        String result = applyAdjectives(template, user);
        Path out = Paths.get("story_" + Instant.now().toEpochMilli() + ".txt");
        try {
            java.nio.file.Files.writeString(out, result);
        } catch (IOException ex) {
            System.err.println("Failed to write output: " + ex.getMessage());
            return;
        }
        System.out.println("Saved story to: " + out.toString());
    }

    private static int countPlaceholders(String template) {
        int count = 0;
        int idx = 0;
        while ((idx = template.indexOf(PLACEHOLDER, idx)) != -1) {
            count++;
            idx += PLACEHOLDER.length();
        }
        return count;
    }

    private static String applyAdjectives(String template, List<String> adjectives) {
        String result = template;
        for (String adj : adjectives) {
            result = result.replaceFirst(Pattern.quote(PLACEHOLDER), adj);
        }
        return result;
    }
}
