This submission assignment is mandatory, and you will upload your answer on this page. Your supervisor will comment on the answer and assess it as approved / not approved.
The answer must be your own independent work, and it will be checked with plagiarism control. Note that you must complete the answer fully before you upload it. If you have academic questions about the assignment, contact the supervisor via Inbox.
Task
A classic at children's birthday parties is the adjective story (https://no.wikipedia.org/wiki/Adjektivfortelling) (https://en.wikipedia.org/wiki/Mad_Libs). An adjective story is a story that has placeholders where you insert random adjectives. If you choose some juicy adjectives, the story usually becomes quite funny. Think about it: when you are done with this assignment, you will have a useful tool for many occasions.
Here is a suggested program (but you are welcome to make your own adjustments):
When the program starts, you read a) the story and b) the list of adjective suggestions from file. You must create these files (a and b) yourself. Examples of such files can be found below. The user is presented with the following menu:
    1. Create adjective story automatically
    2. Create adjective story with your own adjectives
    3. Exit
For menu choice 1, the already existing adjective suggestions must be used to create the story. But which adjectives are used, and the order of them, must be random. The finished story is written to file.
For menu choice 2, the user must be given the opportunity to enter their own adjectives. You must know in advance how many different adjectives you need (and the user must know how many adjectives remain after each adjective). When all adjectives are in place, the story must be written to file. The adjectives must also here appear in a random order.
Some tips:
    • The adjectives must be placed in a random order (that is part of the point). There are several ways to solve this. One of them is to use the Random class. Another is to use a static method in Collections (https://www.geeksforgeeks.org/java/collections-shuffle-method-in-java-with-examples/).
    • The adjectives must be placed in specific places in the story. You should therefore have placeholders for where the adjectives will go into the story.
    • It can be an advantage to use unique filenames when the story is saved to file. Then you do not overwrite the previous story you created.
You will probably also need some methods you can find in the String class (finding placeholders, replacing parts of text, etc.).
Possible extensions (if you want):
    • Offer several stories for different occasions. These may also have specific requirements for input, such as the name of the birthday child, names of people at the party, etc.
    • Offer several different sets of adjective suggestions for the selected story.
    • Let the user choose some adjectives. If the user does not want to create more themselves, use the adjective suggestions (read from file) for the rest.
    • Extra difficult! Create different types of placeholders that match different types of inflection of adjectives (https://snl.no/adjektiv). In that way, you can insert a correct grammatical form of the adjectives in the story. That also means that you must have the correct inflected forms available for insertion. That’s a real brain teaser, I would say.
Files: story.txt and adjectives.txt
Formal requirements
Submit your entire IntelliJ project in one zip file. Before you zip: Add a document in the project that describes the process of how you solved the assignment. How did you start? Did any challenges appear along the way? Are there certain parts of your solution you would especially like feedback on? Are there any special prerequisites required in order to run the program?
The assignment is designed to be answered without AI. If you choose to use AI, describe in detail how, and specify the AI tool and version you have used (for example ai.kristiania.no with GPT-4o). You may use APA 7 referencing, see the guidelines on the library’s pages. Create a separate PDF attachment with all prompts/instructions you have used and all answers you have received, and include that attachment in the zip file. Also note:
    • Describe how the tool was used for each individual task, including prompts/instructions.
    • Clearly mark in the source code exactly which lines of code were generated with AI.
    • It is not recommended to use an AI assistant that is built into the coding tool. The same requirements apply here: you must reference and document every single line of code that was generated with AI.
Use of AI tools without source attribution will be followed up as cheating. Use of AI tools with incomplete source attribution will be assessed as “Not approved.” Use of AI tools to generate complete solutions to (sub)tasks will be assessed as if you have not answered the (sub)task.
It is not a requirement that your solution must work 100 percent correctly to be approved. If you experience significant challenges and cannot manage to finish: submit what you managed to do, and describe your challenges.
