package java_coding.oppsConceptQuestions;

class Animals{
    void makeSound(){
        System.out.println("Animals make sound");
    }
}
class Dogs extends Animals{
    void makeSound(){
        System.out.println("Dogs barks");
    }
}
class Cats extends Animals{
    void makeSound(){
        System.out.println("Cats meous");
    }
}

public class RunTimePolymorphism {
    public static void main(String []args){
        Animals myAnimals = new Dogs();
        myAnimals.makeSound();

        myAnimals = new Cats();
        myAnimals.makeSound();
    }
}
