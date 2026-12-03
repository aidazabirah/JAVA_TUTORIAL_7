/*
    Nurul Aida Zabirah Binti Mohd Azri
    A223690
    2DipIT
*/
import java.util.*;

public class StackAndQueue 
{
    public static void main(String[] args) 
  {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input number of test cases (T): ");
        if (!sc.hasNextLine()) return;
        int t = Integer.parseInt(sc.nextLine().trim());

        for (int tc = 0; tc < t; tc++) 
        {
            System.out.print("Input string " + (tc + 1) + ": ");
            String line = sc.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < line.length(); i++) 
            {
                char ch = line.charAt(i);
                if (Character.isLetter(ch)) 
                {
                    stack.push(ch);
                } else if (ch == '*') {
                    if (!stack.isEmpty()) 
                    {
                        queue.add(stack.pop());
                    }
                }
            }

            System.out.println("Test case " + (tc + 1) + ": " + stack + " " + queue);
        }
        sc.close();
    }
}
