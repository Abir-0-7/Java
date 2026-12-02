import java.util.*;
import java.lang.*;
import java.io.*;

class ValidIntegerStrings
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		if(!sc.hasNextInt()) return;
		int n=sc.nextInt();
		int x=0,cnt=0;
		for(int i=0;i<n;i++){
		    if(!sc.hasNext()) break;
            String s=sc.next();
            String p=s;
            if (s.startsWith("+") && s.length()>1 && s.charAt(1)!='+'){
                p=s.substring(1);
            }
            try {
                long val=Long.parseLong(p);
                cnt++;
                x+=val;
            } 
            catch (NumberFormatException e) {
                continue;
            }
        }

        System.out.println(cnt+" "+x);
		

	}
}
