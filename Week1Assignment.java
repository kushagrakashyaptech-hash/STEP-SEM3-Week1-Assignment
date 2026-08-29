import java.util.Arrays;

public class Week1Assignment {

    // 1. Exam Hall Seat Duplication Checker
    public static void checkDuplicateSeats(int[] seatNumbers) {

        boolean duplicateFound = false;

        for (int i = 0; i < seatNumbers.length; i++) {

            for (int j = i + 1; j < seatNumbers.length; j++) {

                if (seatNumbers[i] == seatNumbers[j]) {

                    System.out.println(
                        "Duplicate Seat Number Found: " + seatNumbers[i]
                    );

                    duplicateFound = true;
                    break;
                }
            }

            if (duplicateFound) {
                break;
            }
        }

        if (!duplicateFound) {
            System.out.println("No Duplicate Seats Found");
        }
    }


    // 2. Typing Speed Test Accuracy Checker
    public static void checkTypingAccuracy(
            String original, String typed) {

        int matched = 0;
        int firstMismatch = -1;

        for (int i = 0; i < original.length(); i++) {

            if (original.charAt(i) == typed.charAt(i)) {

                matched++;

            } else if (firstMismatch == -1) {

                firstMismatch = i;
            }
        }

        double accuracy =
                (matched * 100.0) / original.length();

        if (firstMismatch == -1) {

            System.out.printf(
                "Matched: %d/%d | Accuracy: %.2f%% | No Mismatches%n",
                matched,
                original.length(),
                accuracy
            );

        } else {

            System.out.printf(
                "Matched: %d/%d | Accuracy: %.2f%% | "
                + "First Mismatch at position %d ('%c' vs '%c')%n",
                matched,
                original.length(),
                accuracy,
                firstMismatch + 1,
                original.charAt(firstMismatch),
                typed.charAt(firstMismatch)
            );
        }
    }


    // 3. Traffic Signal Streak Analyzer
    public static void findLongestStreak(String signalLog) {

        if (signalLog.length() == 0) {
            System.out.println("No Signal Data");
            return;
        }

        char longestColor = signalLog.charAt(0);

        int longestStreak = 1;
        int currentStreak = 1;

        for (int i = 1; i < signalLog.length(); i++) {

            if (signalLog.charAt(i) ==
                    signalLog.charAt(i - 1)) {

                currentStreak++;

            } else {

                currentStreak = 1;
            }

            if (currentStreak > longestStreak) {

                longestStreak = currentStreak;
                longestColor = signalLog.charAt(i);
            }
        }

        System.out.println(
            "Longest Streak: '" + longestColor
            + "' repeated " + longestStreak + " times"
        );
    }


    // 4. Warehouse Inventory Balancer
    public static void analyzeInventory(
            int[] sectionA, int[] sectionB) {

        int totalA = 0;
        int totalB = 0;

        // Calculate totals
        for (int i = 0; i < sectionA.length; i++) {
            totalA += sectionA[i];
            totalB += sectionB[i];
        }

        String status;

        if (totalA == totalB) {
            status = "Balanced";
        } else {
            status = "Not Balanced";
        }

        // Find highest quantity
        int highestQuantity = sectionA[0];
        String highestSection = "Section A";
        int highestIndex = 0;

        // Check Section A
        for (int i = 1; i < sectionA.length; i++) {

            if (sectionA[i] > highestQuantity) {

                highestQuantity = sectionA[i];
                highestSection = "Section A";
                highestIndex = i;
            }
        }

        // Check Section B
        for (int i = 0; i < sectionB.length; i++) {

            if (sectionB[i] > highestQuantity) {

                highestQuantity = sectionB[i];
                highestSection = "Section B";
                highestIndex = i;
            }
        }

        System.out.println(
            "Section A Total: " + totalA
            + " | Section B Total: " + totalB
            + " | Status: " + status
        );

        System.out.println(
            "Highest Quantity: " + highestQuantity
            + " (" + highestSection
            + ", Item " + (highestIndex + 1) + ")"
        );
    }


    // 5. Movie Review Word Length Profiler
    public static void classifyWordLengths(String review) {

        String[] words = review.split("\\s+");

        int shortWords = 0;
        int mediumWords = 0;
        int longWords = 0;

        for (String word : words) {

            int length = word.length();

            if (length >= 1 && length <= 4) {

                shortWords++;

            } else if (length >= 5 && length <= 8) {

                mediumWords++;

            } else if (length >= 9) {

                longWords++;
            }
        }

        System.out.println(
            "Short: " + shortWords
            + " | Medium: " + mediumWords
            + " | Long: " + longWords
        );
    }


    // Main method
    public static void main(String[] args) {

        // Problem 1
        System.out.println(
            "1. Exam Hall Seat Duplication Checker"
        );

        int[] seats1 = {101, 102, 103, 102, 105};

        System.out.println(
            "Input: " + Arrays.toString(seats1)
        );

        checkDuplicateSeats(seats1);


        int[] seats2 = {101, 102, 103, 104, 105};

        System.out.println(
            "Input: " + Arrays.toString(seats2)
        );

        checkDuplicateSeats(seats2);


        // Problem 2
        System.out.println(
            "\n2. Typing Speed Test Accuracy Checker"
        );

        String original1 = "hello world";
        String typed1 = "hello worlt";

        System.out.println(
            "Original: " + original1
        );

        System.out.println(
            "Typed: " + typed1
        );

        checkTypingAccuracy(original1, typed1);


        String original2 = "coding";
        String typed2 = "coding";

        System.out.println(
            "Original: " + original2
        );

        System.out.println(
            "Typed: " + typed2
        );

        checkTypingAccuracy(original2, typed2);


        // Problem 3
        System.out.println(
            "\n3. Traffic Signal Streak Analyzer"
        );

        String signal1 = "RRGGGYRR";

        System.out.println(
            "Input: " + signal1
        );

        findLongestStreak(signal1);


        String signal2 = "RRRRYYGG";

        System.out.println(
            "Input: " + signal2
        );

        findLongestStreak(signal2);


        // Problem 4
        System.out.println(
            "\n4. Warehouse Inventory Balancer"
        );

        int[] sectionA = {20, 15, 30};
        int[] sectionB = {25, 10, 30};

        System.out.println(
            "Section A: " + Arrays.toString(sectionA)
        );

        System.out.println(
            "Section B: " + Arrays.toString(sectionB)
        );

        analyzeInventory(sectionA, sectionB);


        // Problem 5
        System.out.println(
            "\n5. Movie Review Word Length Profiler"
        );

        String review =
            "This movie was absolutely fantastic and thrilling";

        System.out.println(
            "Input: " + review
        );

        classifyWordLengths(review);
    }
}
