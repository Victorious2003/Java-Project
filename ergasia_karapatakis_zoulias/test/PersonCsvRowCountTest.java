import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class PersonCsvRowCountTest {

    private static int parseIdOrEmpty(String[] data, int index) {
        if (index < data.length && !data[index].trim().isEmpty()) {
            try {
                return Integer.parseInt(data[index].trim());
            } catch (NumberFormatException e) {
                return -1;
            }
        }
        return -1;
    }

    private static int countNonEmptyCsvRowsExcludingHeader(String csvFile) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            String header = br.readLine();
            assertNotNull(header, "CSV header missing");

            int count = 0;
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) count++;
            }
            return count;
        }
    }

    private static Person[] loadPersons(String csvFile) throws IOException {
        Person[] personsArray = new Person[26];

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            br.readLine(); // header
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] values = line.split(",", -1);

                int id = Integer.parseInt(values[0].trim());
                String name = values[1].trim();
                String gender = values[2].trim();

                int fatherId = parseIdOrEmpty(values, 3);
                int motherId = parseIdOrEmpty(values, 4);
                int spouseId = parseIdOrEmpty(values, 5);

                Person p = new Person(id, name, gender, fatherId, motherId, spouseId);
                personsArray[id] = p;

                // ίδια συμπεριφορά με Main
                p.setPeople(id, p);
            }
        }

        return personsArray;
    }

    @Test
    void loadedRecordCountMatchesCsvRowsExcludingHeader() throws Exception {
        String csvFile = "persons.csv";

        int expected = countNonEmptyCsvRowsExcludingHeader(csvFile);
        Person[] persons = loadPersons(csvFile);

        int actual = 0;
        for (Person p : persons) {
            if (p != null) actual++;
        }

        assertEquals(expected, actual,
                "Loaded records must equal CSV rows excluding the header");
    }
}
