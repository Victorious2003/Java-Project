import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Main {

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

    // check relations
    public static void checkRelation(String name1, String name2, Map<String, Integer> nameToIdMap, Map<Integer, Person> idToPersonMap) {
        if (nameToIdMap.containsKey(name1) && nameToIdMap.containsKey(name2)) {
            int id1 = nameToIdMap.get(name1);
            int id2 = nameToIdMap.get(name2);

            Person p1 = idToPersonMap.get(id1);
            Person p2 = idToPersonMap.get(id2);

            System.out.println("Checking: " + name1 + " AND " + name2);
            // kalei thn methodo relation kai emfanizei to apotelesma
            System.out.println("Result:   " + p1.relation(p1, p2)); 
            System.out.println("--------------------------------------------------");
        } else {
            System.out.println("Error: Could not find '" + name1 + "' or '" + name2 + "' (Check spelling/encoding)");
        }
    }

    public static void main(String[] args) {

        Map<Integer, Person> idToPersonMap = new HashMap<>();
        Map<String, Integer> nameToIdMap = new HashMap<>();

        String csvFile = "persons.csv"; 
        Person[] personsArray = new Person[26];

        // diavasma arxeiou CSV
        try(BufferedReader br = new BufferedReader(new FileReader(csvFile))){

            br.readLine();
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] values = line.split(",", -1);

                int id = Integer.parseInt(values[0].trim());
                String name = values[1].trim();
                String gender = values[2].trim();

                int fatherId = parseIdOrEmpty(values, 3);
                int motherId = parseIdOrEmpty(values, 4);
                int spouseId = parseIdOrEmpty(values, 5);

                Person p = new Person(id, name, gender, fatherId, motherId, spouseId);

                personsArray[id] = p;
                idToPersonMap.put(id, p);
                nameToIdMap.put(name, id);
                
                p.setPeople(id, p);
            }

        } catch (IOException e) {
            System.err.println("ERROR: Could not read file: " + e.getMessage());
            return;
        }

        System.out.println("\n=== FAMILY RELATIONS REPORT ===\n");

        // 1. Parent/Child Test
        checkRelation("Αυγουστίνος Καποδίστριας", "Ιωάννης Καποδίστριας", nameToIdMap, idToPersonMap);

        // 2. Siblings Test
        checkRelation("Ιωάννης Καποδίστριας", "Ελένη Καποδίστρια", nameToIdMap, idToPersonMap);

        // 3. Halfsiblings Test
        checkRelation("Ανδρέας Λυμπερόπουλος", "Μαρία Καποδίστρια", nameToIdMap, idToPersonMap);

        // 4. Spouse Test
        checkRelation("Ελένη Καποδίστρια", "Νικόλαος Λυμπερόπουλος", nameToIdMap, idToPersonMap);

        // 5. Grandparent/Grandchild Test
        checkRelation("Αυγουστίνος Καποδίστριας", "Αλέξανδρος Καποδίστριας", nameToIdMap, idToPersonMap);

        // 6. Not Related Test
        checkRelation("Ιωάννης Καποδίστριας", "Ανδρέας Λυμπερόπουλος", nameToIdMap, idToPersonMap);
    }
}