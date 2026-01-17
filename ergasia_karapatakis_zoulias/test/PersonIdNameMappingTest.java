import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class PersonIdNameMappingTest {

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

    private static Person[] loadPersons(String csvFile) throws Exception {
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
                p.setPeople(id, p);
            }
        }
        return personsArray;
    }

    private static String getName(Person p) {
        try {
            Field f = Person.class.getDeclaredField("name");
            f.setAccessible(true);
            return (String) f.get(p);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void specificIdsMapToExpectedNames() throws Exception {
        Person[] persons = loadPersons("persons.csv");

        assertNotNull(persons[1]);
        assertEquals("Αυγουστίνος Καποδίστριας", getName(persons[1]));

        assertNotNull(persons[4]);
        assertEquals("Ελένη Καποδίστρια", getName(persons[4]));

        assertNotNull(persons[25]);
        assertEquals("Θάλεια Λυμπεροπούλου", getName(persons[25]));
    }
}
