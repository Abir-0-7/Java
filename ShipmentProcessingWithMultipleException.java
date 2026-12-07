import java.util.Scanner;

public class ShipmentProcessingWithMultipleException {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int totalWeight = 0;

        for (int i = 0; i < n; i++) {

            String shipmentId = scanner.next();
            String weightInput = scanner.next();

            // TODO: Use a try block to:
            // 1. Convert weightInput to an integer.
            // 2. Throw IllegalArgumentException if weight <= 0.
            // 3. Add valid weight to totalWeight.
            // 4. Print the accepted shipment.
            try{
                int x=Integer.parseInt(weightInput);
                if(x<=0) throw new IllegalArgumentException();
                totalWeight+=x;
                System.out.println(shipmentId + " Accepted: " +x+ " kg");
            }



            // TODO: Catch NumberFormatException and print:
            // <shipmentId> Rejected: Invalid weight format
            catch(NumberFormatException e){
                System.out.println(shipmentId + " Rejected: Invalid weight format");
            }


            // TODO: Catch IllegalArgumentException and print:
            // <shipmentId> Rejected: Weight must be positive
            catch(IllegalArgumentException e){
                System.out.println(shipmentId + " Rejected: Weight must be positive");
            }


        }

        System.out.println("Total accepted weight: " + totalWeight + " kg");
        scanner.close();
    }
}


