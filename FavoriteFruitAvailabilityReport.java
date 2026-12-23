import java.util.*;

class Codechef
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList < String > basket =
            new ArrayList < > ();

        for (int i = 0; i < n; i++)
        {
            String fruit = sc.next();

            basket.add(
                fruit.toLowerCase()
            );
        }

        int m = sc.nextInt();

        int availableCount = 0;

        // Write your code here
        for(int i=0;i<m;i++){
            String s=sc.next();
            boolean fl=basket.contains(s.toLowerCase());
            System.out.println(s+": "+fl);
            if(fl) availableCount++;
            
        }
        System.out.println("Available Favorites: " +availableCount);
        
        

        sc.close();
    }
}