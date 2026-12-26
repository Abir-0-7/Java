import java.util.*;

class Codechef
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        ArrayList<String> words = new ArrayList<>();

        for (int i = 0; i < n; i++)
        {
            words.add(sc.next());
        }

        int removedCount = 0;

        // Complete the list filtering logic here
        Iterator<String>iterator=words.iterator();
        while(iterator.hasNext()){
            String s=iterator.next();
            char c=Character.toUpperCase(s.charAt(0));
            char x=Character.toUpperCase(s.charAt(s.length()-1));
            boolean fl=false;
            if(s.length()<k || c==x)fl=true;
            if(!fl){
                for(int i=0;i<s.length();i++){
                    if(Character.isDigit(s.charAt(i))){
                        fl=true;
                        break;
                    }
                }
            }
            if(fl){
                iterator.remove();
                removedCount++;
                
            }
        }

        System.out.println("Final List: " + words);
        System.out.println("Removed Words: " + removedCount);

        sc.close();
    }
}