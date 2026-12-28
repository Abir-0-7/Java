import java.util.*;

class Codechef
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();

        Deque<Integer> deque =
            new ArrayDeque<>();

        while (q-- > 0)
        {
            String operation = sc.next();

            switch (operation)
            {
                case "ADD_FRONT":
                {
                    int x = sc.nextInt();

                    // TODO:
                    // Insert x at the front.
                    deque.addFirst(x);

                    break;
                }

                case "ADD_REAR":
                {
                    int x = sc.nextInt();

                    // TODO:
                    // Insert x at the rear.
                    deque.addLast(x);
                    break;
                }

                case "REMOVE_FRONT":
                {
                    // TODO:
                    // Remove and print the front element.
                    // Print EMPTY if deque is empty.
                    if(deque.isEmpty()) System.out.println("EMPTY");
                    else System.out.println(deque.pollFirst());

                    break;
                }

                case "REMOVE_REAR":
                {
                    // TODO:
                    // Remove and print the rear element.
                    // Print EMPTY if deque is empty.
                    if(deque.isEmpty()) System.out.println("EMPTY");
                    else System.out.println(deque.pollLast());

                    break;
                }
            }
        }

        sc.close();
    }
}