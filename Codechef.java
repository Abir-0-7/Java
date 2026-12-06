public class Codechef {
    public static void main(String[] args) {
        // TODO 1: Declare a String array named 'name' and an
        // int array named 'roll', each with a size of 10.
        String [] name=new String[10];
        int []roll=new int[10];


        // TODO 2: Add a try block to initialize and display
        // the details of 10 students using a loop.
        // Use names Student0 to Student9 and roll numbers 1 to 10.
        try{
            for(int i=0;i<10;i++){
                name[i]="Student"+i;
                roll[i]=i+1;
                System.out.println(name[i]+ " "+roll[i]);
            }


        // TODO 3: Inside the try block, deliberately access
        // an invalid array index after displaying all students.
        System.out.println(name[69]);
        }


        // TODO 4: Catch ArrayIndexOutOfBoundsException and
        // print the following message:
        // Array Index Out Of Bounds Exception Handled
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index Out Of Bounds Exception Handled");

        }


    }
}


