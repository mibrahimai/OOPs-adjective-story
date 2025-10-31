# OOPs-adjective-story

Simple Java project for the adjective story assignment.

Files included:
- `src/Main.java` - simple console program offering the required menu and saving generated stories to timestamped files.
- `story.txt` - story template with `__` placeholders where adjectives are inserted.
- `adjectives.txt` - list of adjective suggestions (one per line).

How to compile and run (from this folder):

```bash
# compile
javac -d out src/Main.java

# run (from project folder)
java -cp out Main
```

Usage notes:
- Choose menu option 1 to auto-generate a story using `adjectives.txt` (random selection and order).
- Choose menu option 2 to enter your own adjectives; you may leave some blank to have the program use suggestions to fill the blanks.
- Output files are created with names like `story_<timestamp>.txt` in this folder.

This project is intentionally minimal so it can be run without an IDE. To open in IntelliJ, import as a simple Java project and set the project JDK (Java 17+ recommended).
