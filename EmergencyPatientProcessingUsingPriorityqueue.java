import java.util.*;
import java.lang.*;
import java.io.*;

class Patient
{
    String name;
    int priority;
    int arrivalOrder;

    Patient(String name, int priority, int arrivalOrder)
    {
        this.name = name;
        this.priority = priority;
        this.arrivalOrder = arrivalOrder;
    }
}

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		 Scanner sc = new Scanner(System.in);
		 int n = sc.nextInt();
		 PriorityQueue<Patient>pq=new PriorityQueue<>((x,y)->{
                        if(x.priority != y.priority){return Integer.compare(x.priority,y.priority);
                        }
                        return Integer.compare(x.arrivalOrder,y.arrivalOrder);});
         for(int i=0;i<n;i++){
             String s=sc.next();
             int x=sc.nextInt();
             pq.offer(new Patient(s,x,i));
         }
         while(!pq.isEmpty()){
             Patient x=pq.poll();
             System.out.println(x.name+" "+x.priority);
         }

	}
}
