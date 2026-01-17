class Person {
    
    private int id;
    private String name;
    private String gender;
    private int fatherId;
    private int motherId;
    private int spouseId;

    public static Person[] people = new Person[26];

    //setters gia to array people
    public void setPeople(int index, Person person){

        people[index] = person;

    }

    //getter gia to array people
    public Person[] getPeople(){

        return people;

    }

    public Person(int id, String name, String gender, int fatherId, int motherId, int spouseId){

        this.id = id;
        this.name = name;
        this.gender = gender;
        this.fatherId = fatherId;
        this.motherId = motherId;
        this.spouseId = spouseId;

    }

    public Person unstuck(int id){

        if(id == - 1){

            return null;
        
        }

        return people[id];

    }

    @Override
    public String toString(){

        return "ID: " + id + ", Name: " + name + ", Gender: " + gender;

    }

    //region D.1
    public boolean isFather(Person idA, Person idB){

    if(idA == null || idB == null){

        System.out.println("Error: ID not found.");

        return false;

    }

    return idA.id == idB.fatherId;

}

    public boolean isMother(Person idA, Person idB){

    if(idA == null || idB == null){

        System.out.println("Error: ID not found.");
        
        return false;

    }

    return idA.id == idB.motherId;

}
    //endregion D.1

    //region D.2
    public boolean isChild(Person idA, Person idB){

    if(idA == null || idB == null){
        
        System.out.println("Error: ID not found.");

        return false;

    }

    return idB.id == idA.fatherId || idB.id == idA.motherId;

}

    public boolean isSibling(Person idA, Person idB){
        
    if (idA == null || idB == null){
        
        System.out.println("Error: ID not found.");

        return false;
         
    }
    
    if (idA.id == idB.id){
        
        return false;

    }

    return (idA.fatherId == idB.fatherId && idA.fatherId != -1) || (idA.motherId == idB.motherId && idA.motherId != -1);
}
    //endregion D.2

    //region D.3
    public boolean isGrandParent(Person idA, Person idB){

    if (idA == null || idB == null){
        
        System.out.println("Error: ID not found.");

        return false;
         
    }

    Person father = unstuck(idB.fatherId);
    Person mother = unstuck(idB.motherId);

    if(father == null || mother == null){

        System.out.println("Not a Grandparent/Grandchild.");

        return false;

    }

    return isFather(idA, people[father.id]) || isMother(idA, people[father.id]) || isFather(idA, people[mother.id]) || isMother(idA, people[mother.id]);
    
}    

    public boolean isGrandChild(Person idA, Person idB){

    if (idA == null || idB == null){
        
        System.out.println("Error: ID not found.");

        return false;
         
    }

    return isGrandParent(idB, idA);

}
    //endregion D.3

    //region D.4
    public boolean isFirstCousin(Person idA, Person idB){
        
    if (idA == null || idB == null){
        
        System.out.println("Error: ID not found.");

        return false;
         
    }

    Person fatherA = unstuck(idA.fatherId);
    Person motherA = unstuck(idA.motherId);
    Person fatherB = unstuck(idB.fatherId);
    Person motherB = unstuck(idB.motherId);

    return isSibling(fatherA, fatherB) || isSibling(fatherA, motherB) || isSibling(motherA, fatherB) || isSibling(motherA, motherB);
}
//endregion D.4

    //region E
    public boolean isHalfSibling(Person idA, Person idB){

    if (idA == null || idB == null){
        
        System.out.println("Error: ID not found.");

        return false;
         
    }
    
    if (idA.id == idB.id){
        
        System.out.println("Error: Same ID.");
        
        return false;

    }

    //einai true mono otan isxioun kai ta 2
    boolean sameFather = idA.fatherId != -1 && idA.fatherId == idB.fatherId;
    boolean sameMother = idA.motherId != -1 && idA.motherId == idB.motherId;

    // XOR (true ^ false = true, false ^ true = true, false ^ false = false, true ^ true = false)
    return sameFather ^ sameMother;

}

public boolean isSpouse(Person idA, Person idB) {

    if (idA == null || idB == null){
        
        System.out.println("Error: ID not found.");

        return false;
         
    }

    return idA.spouseId == idB.id && idB.spouseId == idA.id;

}
//endregion E

    //region D.5
    public String relation(Person idA, Person idB){

    if(isFather(idA, idB)){

        return idA.name + " is the Father of " + idB.name;

    }else if(isMother(idA, idB)){

        return idA.name + " is the Mother of " + idB.name;

    }else if(isChild(idA, idB)){

        return idA.name + " is the Child of " + idB.name;

    }else if(isSibling(idA, idB)){

        return idA.name + " is the Sibling of " + idB.name;

    }else if(isGrandParent(idA, idB)){

        return idA.name + " is the Grandparent of " + idB.name;

    }else if(isGrandChild(idA, idB)){

        return idA.name + " is the Grandchild of " + idB.name;

    }else if(isFirstCousin(idA, idB)){

        return idA.name + " is the First Cousin of " + idB.name;

    }else if(isHalfSibling(idA, idB)){

        return idA.name + " is the Half Sibling of " + idB.name;
        
    }else if(isSpouse(idA, idB)){
    
        return idA.name + " is the Spouse of " + idB.name;
    
    }else{

        return "No direct relation found.";

    }
}
//endregion D.5
}
