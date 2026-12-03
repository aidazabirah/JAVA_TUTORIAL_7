/*
 * NURUL AIDA ZABIRAH BINTI MOHD AZRI
 * A223690
 * 2DipIT
*/

import java.util.*;

public class PalindromePhrase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of test cases (T): ");
        if (!sc.hasNextLine()) return;
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int tc = 0; tc < t; tc++) {
            System.out.print("Input string " + (tc + 1) + ": ");
            String line = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int j = 0; j < line.length(); j++) {
                char ch = line.charAt(j);
                if (Character.isLetterOrDigit(ch)) {
                    char lower = Character.toLowerCase(ch);
                    stack.push(lower);
                    queue.add(lower);
                }
            }

            boolean isPalindrome = true;
            while (!stack.isEmpty() && !queue.isEmpty()) {
                if (!stack.pop().equals(queue.remove())) {
                    isPalindrome = false;
                    break;
                }
            }

            System.out.println("Test case " + (tc + 1) + ": " + (isPalindrome ? "Yes" : "No"));
        }
        sc.close();
    }
}
