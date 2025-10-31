import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {
    private static final String PLACEHOLDER = "__";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Path storyPath = Paths.get("story.txt");
        Path adjectivesPath = Paths.get("adjectives.txt");

        try {
            String storyTemplate = Files.readString(storyPath);
            List<String> suggestions = Files.readAllLines(adjectivesPath).stream()
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());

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
                    System.out.println("Goodbye!");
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

        List<String> pick = new ArrayList<>(suggestions);
        Collections.shuffle(pick);
        List<String> chosen = pick.subList(0, needed);

        String result = applyAdjectives(template, chosen);
        Path out = Paths.get("story_" + Instant.now().toEpochMilli() + ".txt");
        Files.writeString(out, result);
        System.out.println("Saved story to: " + out.toString());
    }

    private static void createWithUserInput(String template, List<String> suggestions, Scanner scanner) throws IOException {
        int needed = countPlaceholders(template);
        if (needed == 0) {
            System.out.println("No placeholders (\"__\") found in story template.");
            return;
        }
        System.out.println("You need to enter " + needed + " adjectives (one per prompt).\n");
        List<String> user = new ArrayList<>();
        for (int i = 0; i < needed; i++) {
            System.out.print("Enter adjective " + (i + 1) + " (or leave blank to use random from suggestions): ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                // if user leaves blank, we'll fill later from suggestions
                user.add(null);
            } else {
                user.add(line);
            }
        }

        // Replace any nulls with random picks from suggestions (without duplicates)
        List<String> picks = new ArrayList<>(suggestions);
        Collections.shuffle(picks);
        int pickIndex = 0;
        for (int i = 0; i < user.size(); i++) {
            if (user.get(i) == null) {
                if (pickIndex >= picks.size()) {
                    System.out.println("Ran out of suggestion words to fill blank entries. Aborting.");
                    return;
                }
                user.set(i, picks.get(pickIndex++));
            }
        }

        // Randomize the order of the provided adjectives (requirement: adjectives must be placed in random order)
        Collections.shuffle(user);

        String result = applyAdjectives(template, user);
        Path out = Paths.get("story_" + Instant.now().toEpochMilli() + ".txt");
        Files.writeString(out, result);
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
