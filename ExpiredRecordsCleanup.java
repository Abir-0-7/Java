import java.io.*;
import java.util.*;

public class Main {

    static class Record {

        String id;
        long expiryDay;
        long value;

        Record(String id, long expiryDay, long value) {
            this.id = id;
            this.expiryDay = expiryDay;
            this.value = value;
        }
    }

    public static void main(String[] args) throws Exception {

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st =
                new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        long currentDay = Long.parseLong(st.nextToken());
        long bonus = Long.parseLong(st.nextToken());

        List<Record> records = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            st = new StringTokenizer(br.readLine());

            String id = st.nextToken();
            long expiryDay = Long.parseLong(st.nextToken());
            long value = Long.parseLong(st.nextToken());

            records.add(new Record(id, expiryDay, value));
        }

        // TODO:
        // Create an Iterator for the records list.
        Iterator<Record> iterator = records.iterator();


        while (iterator.hasNext()) {

            Record record = iterator.next();

            // TODO:
            // Safely remove the record if it has expired.
            if (record.expiryDay<currentDay) {
                iterator.remove();
            }
        }

        // TODO:
        // Create a ListIterator for the remaining records.
        ListIterator<Record> listIterator = records.listIterator();

        while (listIterator.hasNext()) {

            Record record = listIterator.next();

            // TODO:
            // Create a new Record whose value is increased by bonus.
            Record updated = new Record(
                    record.id,
                    record.expiryDay,
                    record.value+bonus
            );

            // TODO:
            // Replace the current element using ListIterator.set().
            listIterator.set(updated);
        }


        System.out.println(records.size());

        for (Record record : records) {
            System.out.println(
                    record.id + " " +
                    record.expiryDay + " " +
                    record.value
            );
        }
    }
}