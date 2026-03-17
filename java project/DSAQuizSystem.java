import java.util.*;

/**
 * CO2: Design and implement Abstract Data Types (ADTs)
 * The Question class acts as a customized ADT to store complex data.
 */
class Question {
    String prompt;
    String[] options;
    String answer;

    public Question(String prompt, String[] options, String answer) {
        this.prompt = prompt;
        this.options = options;
        this.answer = answer;
    }
}

public class DSAQuizSystem {

    /**
     * CO4: Design and implement Hash-based data structures
     * Using a HashMap (Hash Table) to store the 30-question bank.
     * Time Complexity for retrieval: O(1) average.
     */
    private static Map<Integer, Question> questionMap = new HashMap<>();

    public static void main(String[] args) {
        initializeFullBank();
        Scanner sc = new Scanner(System.in);

        /**
         * CO1: Analyze algorithmic efficiency and measurements
         * Shuffling the list of keys takes O(n) time.
         * Selecting 10 questions from the pool is O(k) where k=10.
         */
        List<Integer> keys = new ArrayList<>(questionMap.keySet());
        Collections.shuffle(keys);

        /**
         * CO2: Using Linked Lists for dynamic data management
         * We traverse the hash table and insert selected questions into a Linked List.
         */
        LinkedList<Question> activeQuizList = new LinkedList<>();
        for (int i = 0; i < 10; i++) {
            activeQuizList.add(questionMap.get(keys.get(i)));
        }

        System.out.println("=== DSA Quiz Assessment System ===");
        System.out.println("Select Difficulty: 1. Easy (7) 2. Medium (5) 3. Hard (3)");
        int diffChoice = sc.nextInt();
        int maxMisses = (diffChoice == 3) ? 3 : (diffChoice == 2) ? 5 : 7;

        int score = 0, misses = 0;

        /**
         * CO3: Apply Stacks to model real-world workflows
         * We use a Stack to store the session history (LIFO).
         */
        Stack<String> historyStack = new Stack<>();

        // CO2: Sequential traversal of the Linked List
        for (int i = 0; i < activeQuizList.size(); i++) {
            // Algorithm constraint check
            if (misses >= maxMisses) {
                System.out.println("\n[SYSTEM] Miss limit reached. Ending session.");
                break;
            }

            Question q = activeQuizList.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.prompt);
            for (int j = 0; j < 4; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            System.out.print("Enter choice (1-4): ");
            int pick = sc.nextInt();
            String userChoice = q.options[pick - 1];

            if (userChoice.equals(q.answer)) {
                score++;
                historyStack.push("Q" + (i+1) + ": Correct ✓");
            } else {
                misses++;
                historyStack.push("Q" + (i+1) + ": Wrong ✗ (Ans: " + q.answer + ")");
            }
        }

        // CO1: Logic for result calculation
        System.out.println("\n--- FINAL EVALUATION ---");
        System.out.println("Final Score: " + score + "/10");
        System.out.println("Total Misses: " + misses);
        
        // Final Algorithm: if(score >= 5) pass; else fail;
        if (score >= 5 && misses < maxMisses) {
            System.out.println("STATUS: PASSING ATTAINMENT REACHED");
        } else {
            System.out.println("STATUS: FAIL");
        }

        /**
         * CO3: Stack Operation - Popping to review in LIFO order
         * Demonstrates stack behavior by showing the most recent answer first.
         */
        System.out.println("\n--- SESSION REVIEW (STACK LIFO) ---");
        while (!historyStack.isEmpty()) {
            System.out.println(historyStack.pop());
        }

        sc.close();
    }

    // CO4: Population of the Hash Table with 30 items
    private static void initializeFullBank() {
        questionMap.put(1, new Question("Which animal is king of the jungle?", new String[]{"Lion", "Tiger", "Elephant", "Giraffe"}, "Lion"));
        questionMap.put(2, new Question("Blue + Yellow = ?", new String[]{"Red", "Green", "Purple", "Orange"}, "Green"));
        questionMap.put(3, new Question("How many days in a week?", new String[]{"5", "6", "7", "8"}, "7"));
        questionMap.put(4, new Question("Which fruit is yellow and crescent?", new String[]{"Apple", "Orange", "Banana", "Grapes"}, "Banana"));
        questionMap.put(5, new Question("Tool used on a blackboard?", new String[]{"Pen", "Pencil", "Marker", "Chalk"}, "Chalk"));
        questionMap.put(6, new Question("Which planet do we live on?", new String[]{"Mars", "Jupiter", "Earth", "Venus"}, "Earth"));
        questionMap.put(7, new Question("Fingers on one hand?", new String[]{"3", "4", "5", "6"}, "5"));
        questionMap.put(8, new Question("What do bees make?", new String[]{"Milk", "Honey", "Juice", "Water"}, "Honey"));
        questionMap.put(9, new Question("Which animal says 'moo'?", new String[]{"Dog", "Cat", "Cow", "Duck"}, "Cow"));
        questionMap.put(10, new Question("Tool to brush teeth?", new String[]{"Comb", "Toothbrush", "Spoon", "Fork"}, "Toothbrush"));
        questionMap.put(11, new Question("What do fish use to breathe?", new String[]{"Lungs", "Gills", "Nose", "Mouth"}, "Gills"));
        questionMap.put(12, new Question("Which is a rainbow color?", new String[]{"Brown", "Black", "White", "Red"}, "Red"));
        questionMap.put(13, new Question("What do you wear on feet?", new String[]{"Hat", "Gloves", "Shoes", "Scarf"}, "Shoes"));
        questionMap.put(14, new Question("Long neck animal?", new String[]{"Elephant", "Giraffe", "Zebra", "Lion"}, "Giraffe"));
        questionMap.put(15, new Question("Tool to cut paper?", new String[]{"Knife", "Scissors", "Spoon", "Pen"}, "Scissors"));
        questionMap.put(16, new Question("Which of these is not a shape?", new String[]{"Circle", "Square", "Triangle", "Rainbow"}, "Rainbow"));
        questionMap.put(17, new Question("Plants need what to grow?", new String[]{"Chocolate", "Toys", "Water", "Books"}, "Water"));
        questionMap.put(18, new Question("Which of these is a vegetable?", new String[]{"Banana", "Orange", "Carrot", "Mango"}, "Carrot"));
        questionMap.put(19, new Question("Tool to tell time?", new String[]{"Clock", "Phone", "Radio", "TV"}, "Clock"));
        questionMap.put(20, new Question("Which animal can fly?", new String[]{"Fish", "Dog", "Cat", "Bird"}, "Bird"));
        questionMap.put(21, new Question("Tool to open a door?", new String[]{"Key", "Spoon", "Pencil", "Book"}, "Key"));
        questionMap.put(22, new Question("Not a weather condition?", new String[]{"Rainy", "Sunny", "Windy", "Happy"}, "Happy"));
        questionMap.put(23, new Question("Not a body part?", new String[]{"Arm", "Leg", "Tree", "Nose"}, "Tree"));
        questionMap.put(24, new Question("Tool to write in notebook?", new String[]{"Brush", "Pencil", "Fork", "Spoon"}, "Pencil"));
        questionMap.put(25, new Question("Animal says 'meow'?", new String[]{"Dog", "Cat", "Cow", "Duck"}, "Cat"));
        questionMap.put(26, new Question("Triangle sides?", new String[]{"2", "3", "4", "5"}, "3"));
        questionMap.put(27, new Question("Drink when thirsty?", new String[]{"Sand", "Stone", "Water", "Air"}, "Water"));
        questionMap.put(28, new Question("Wise bird?", new String[]{"Crow", "Owl", "Parrot", "Pigeon"}, "Owl"));
        questionMap.put(29, new Question("School bus color?", new String[]{"Red", "Blue", "Yellow", "Green"}, "Yellow"));
        questionMap.put(30, new Question("Dry in rain tool?", new String[]{"Hat", "Umbrella", "Towel", "Gloves"}, "Umbrella"));
    }
}