import java.util.*;
import java.io.*;

class Stack
{
    private char[] arr;
    private int top;
    private int capacity;

    int pushOperations;
    int popOperations;

    Stack(int capacity)
    {
        this.capacity = capacity;
        arr = new char[capacity];
        top = -1;

        pushOperations = 0;
        popOperations = 0;
    }

    void push(char ch)
    {
        // TODO:
        // 1. Check whether the stack is full.
        // 2. If full, double its capacity.
        // 3. Push the character.
        // 4. Update pushOperations.
        if(top==capacity-1){
            capacity*=2;
            arr=Arrays.copyOf(arr,capacity);
        }
         arr[++top]=ch;
        pushOperations++;
    }

    char pop()
    {
        // TODO:
        // 1. Remove and return the top character.
        // 2. Update popOperations.
        if(isEmpty()) return'\0';
        popOperations++;
        return arr[top--];
        

        // return '\0';
    }

    boolean isEmpty()
    {
        return top == -1;
    }

    int getCapacity()
    {
        return capacity;
    }
}

class Codechef
{
    public static void main(String[] args) throws Exception
    {
        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        int k = Integer.parseInt(br.readLine());

        String str = br.readLine();

        Stack stack = new Stack(k);

        // TODO:
        // Push all characters of str into the stack.
        for(int i=0;i<str.length();i++) stack.push(str.charAt(i));

        StringBuilder reversed = new StringBuilder();

        // TODO:
        // Pop characters from the stack and
        // construct the reversed string.
        while(!stack.isEmpty()) reversed.append(stack.pop());

        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reversed);
        System.out.println("Push Operations: " + stack.pushOperations);
        System.out.println("Pop Operations: " + stack.popOperations);
        System.out.println("Final Capacity: " + stack.getCapacity());
    }
}