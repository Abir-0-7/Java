import java.io.*;
import java.util.*;

class Codechef
{
    static long[] processPile(long[] stones)
    {
        Deque<Long> pile = new ArrayDeque<>();

        // TODO 1:
        // Insert all stones into the queue.
        // The first element represents the top of the pile.
        for(int i=0;i<stones.length;i++){
            pile.addLast(stones[i]);
        }

        boolean amanTurn = true;
        boolean fl=true;

        while (pile.size() > 1)
        {
            // TODO 2:
            // If it is Aman's turn:
            // - Move the top stone to the bottom once.
            // - Throw away the new top stone.
            //
            // If it is Akshat's turn:
            // - Move the top stone to the bottom twice.
            // - Throw away the new top stone.
            //
            // Change the turn after each player finishes.
            if(amanTurn){
                pile.addLast(pile.pollFirst());
                pile.pollFirst();
            }
            else{
                pile.addLast(pile.pollFirst());
                pile.addLast(pile.pollFirst());
                pile.pollFirst();
            }
            fl=amanTurn;
            amanTurn=!amanTurn;
        }

        // TODO 3:
        // Determine the player who performed the last turn.
        // Return:
        // {1, remainingStone} for Aman
        // {0, remainingStone} for Akshat
        long x=fl?1:0;
        long remainingStone=pile.pollFirst();
        return new long[]{
            x,remainingStone
        };

        
    }

    public static void main(String[] args) throws Exception
    {
        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0)
        {
            int n = Integer.parseInt(br.readLine().trim());

            long[] stones = new long[n];

            StringTokenizer st =
                new StringTokenizer(br.readLine());

            for (int i = 0; i < n; i++)
            {
                stones[i] =
                    Long.parseLong(st.nextToken());
            }

            long[] result =
                processPile(stones);

            System.out.println(
                result[0] + " " + result[1]
            );
        }
    }
}