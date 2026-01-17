import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

public class PersonEmptyRelationshipFieldsTest {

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

    private static int getIntField(Person p, String fieldName) {
        try {
            Field f = Person.class.getDeclaredField(fieldName);
            f.setAccessible(true);
            return (int) f.get(p);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void emptyRelationshipFieldsStoredAsMinusOne() throws Exception {
        Person[] persons = loadPersons("persons.csv");

        // id=1: father/mother empty -> -1, spouse=2
        Person p1 = persons[1];
        assertNotNull(p1);
        assertEquals(-1, getIntField(p1, "fatherId"));
        assertEquals(-1, getIntField(p1, "motherId"));
        assertEquals(2, getIntField(p1, "spouseId"));

        // id=3: spouse empty -> -1
        Person p3 = persons[3];
        assertNotNull(p3);
        assertEquals(1, getIntField(p3, "fatherId"));
        assertEquals(2, getIntField(p3, "motherId"));
        assertEquals(-1, getIntField(p3, "spouseId"));
    }
}
