public class Main {
    public static void main(String[] args) {

        Zoo zoo = new Zoo();


        Dolphin d1 = new Dolphin("Flipper", 5, "Ocean", 25.5);
        Penguin p1 = new Penguin("Pingo", 3, "Antarctica", 15);
        Penguin p2 = new Penguin("Snow", 4, "Antarctica", 25);

        zoo.addAquaticAnimal(d1);
        zoo.addAquaticAnimal(p1);
        zoo.addAquaticAnimal(p2);


        zoo.makeAllSwim();


        System.out.println("Profondeur maximale des pingouins : " + zoo.getMaxPenguinDepth() + " m");


        zoo.displayNumberByType();


        Penguin p3 = new Penguin("Pingo", 3, "Antarctica", 10);
        System.out.println("p1 == p3 ? " + p1.equals(p3));
    }
}
