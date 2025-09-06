public class MainAnima {
    public static void main(String[] args) {
        Animal anima = new Animal("Mikky", 5);
        Dog dg = new Dog("Rex", 3, "GoldenRetriever");
        anima.makeSound();
        System.out.println(anima.getName() + " is " + anima.getAge() + "years old.");
        dg.makeSound();
        System.out.println(dg.getName() + "is" + dg.getAge() + "years old.");

    }
}
