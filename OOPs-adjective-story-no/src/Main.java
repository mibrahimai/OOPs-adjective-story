import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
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
            Path adjectivesPath = Paths.get("adjektiv.txt");

        
        if (!Files.exists(storyPath)) {
            System.err.println("Mangler story.txt i denne mappen. Vennligst legg til story.txt.");
            return;
        }

       
            // prefer local adjektiv.txt; if missing try local adjectives.txt; otherwise fail
            if (!Files.exists(adjectivesPath)) {
                Path alt = Paths.get("adjectives.txt");
                if (Files.exists(alt)) {
                    adjectivesPath = alt;
                } else {
                    System.err.println("Mangler adjektiv.txt (eller adjectives.txt) i denne mappen. Vennligst legg til en av dem.");
                    return;
                }
            }

        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader br = new BufferedReader(new FileReader(storyPath.toFile()));
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            br.close();
            String storyTemplate = sb.toString();

            List<String> suggestions = new ArrayList<String>();
            BufferedReader br2 = new BufferedReader(new FileReader(adjectivesPath.toFile()));
            while ((line = br2.readLine()) != null) {
                line = line.trim();
                if (!line.equals("")) {
                    suggestions.add(line);
                }
            }
            br2.close();

            while (true) {
                System.out.println("Meny:");
                    System.out.println("1. Lag adjektivhistorie automatisk");
                    System.out.println("2. Lag adjektivhistorie med egne adjektiver");
                    System.out.println("3. Avslutt");
                    System.out.print("Velg (1-3): ");
                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    createAutomatic(storyTemplate, suggestions);
                } else if (choice.equals("2")) {
                    createWithUserInput(storyTemplate, suggestions, scanner);
                } else if (choice.equals("3")) {
                    System.out.println("Ha det!");
                    break;
                } else {
                    System.out.println("Ugyldig valg, vennligst tast 1, 2 eller 3.");
                }
            }

        } catch (IOException e) {
            System.err.println("Feil ved lesing av filer: " + e.getMessage());
        }
    }

    private static void createAutomatic(String template, List<String> suggestions) throws IOException {
        int needed = countPlaceholders(template);
        if (needed == 0) {
            System.out.println("Ingen plassholdere (\"__\") funnet i historieteksten.");
            return;
        }
        if (suggestions.size() < needed) {
            System.out.println("Ikke nok adjektiver i forslagfilen. Trenger " + needed + " men har " + suggestions.size());
            return;
        }

        List<String> pick = new ArrayList<String>();
        for (String s : suggestions) pick.add(s);
        Collections.shuffle(pick);
        List<String> chosen = new ArrayList<String>();
        for (int i = 0; i < needed; i++) {
            chosen.add(pick.remove(0));
        }

        String result = applyAdjectives(template, chosen);
        Path out = Paths.get("story_" + Instant.now().toEpochMilli() + ".txt");
        try {
            java.nio.file.Files.writeString(out, result);
        } catch (IOException ex) {
            System.err.println("Kunne ikke skrive fil: " + ex.getMessage());
            return;
        }
        System.out.println("Lagret historie til: " + out.toString());
    }

    private static void createWithUserInput(String template, List<String> suggestions, Scanner scanner) throws IOException {
        int needed = countPlaceholders(template);
        if (needed == 0) {
            System.out.println("Ingen plassholdere (\"__\") funnet i historieteksten.");
            return;
        }
        System.out.println("Du må skrive inn " + needed + " adjektiver (ett per prompt).\n");
        List<String> user = new ArrayList<String>();
        for (int i = 0; i < needed; i++) {
            System.out.print("Skriv adjektiv " + (i + 1) + " (eller trykk Enter for tilfeldig fra forslag): ");
            String line = scanner.nextLine().trim();
            if (line.equals("")) {
                user.add(null);
            } else {
                user.add(line);
            }
        }

        List<String> picks = new ArrayList<String>();
        for (String s : suggestions) picks.add(s);
        Collections.shuffle(picks);
        int p = 0;
        for (int i = 0; i < user.size(); i++) {
            if (user.get(i) == null) {
                if (p >= picks.size()) {
                    System.out.println("Ikke nok forslag for å fylle tomme felt. Avbryter.");
                    return;
                }
                user.set(i, picks.get(p));
                p = p + 1;
            }
        }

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
