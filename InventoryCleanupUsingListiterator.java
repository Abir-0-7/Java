import java.util.*;

class Codechef
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        ArrayList<String> products =
                new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            products.add(sc.nextLine());
        }

        ListIterator<String> iterator =
                products.listIterator();

        // Complete the processing logic
        while(iterator.hasNext()){
            String s=iterator.next();
            char c=Character.toUpperCase(s.charAt(0));
            if(c=='A' || c=='E' || c=='I' || c=='O' || c=='U') iterator.remove();
            else if(s.length()>5) iterator.set(s.toUpperCase());
        }

        System.out.println(
                "Updated List: " + products
        );

        sc.close();
    }
}