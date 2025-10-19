public class Zoo {

    private Aquatic[] aquaticAnimals = new Aquatic[10];
    private int count = 0;


    public void addAquaticAnimal(Aquatic a) {
        if (count < aquaticAnimals.length) {
            aquaticAnimals[count++] = a;
        } else {
            System.out.println("Zoo is full!");
        }
    }


    public void makeAllSwim() {
        for (int i = 0; i < count; i++) {
            aquaticAnimals[i].swim();
        }
    }


    public double getMaxPenguinDepth() {
        double maxDepth = 0;
        for (int i = 0; i < count; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                double depth = ((Penguin) aquaticAnimals[i]).getDivingDepth();
                if (depth > maxDepth) {
                    maxDepth = depth;
                }
            }
        }
        return maxDepth;
    }


    public void displayNumberByType() {
        int dolphinCount = 0, penguinCount = 0;
        for (int i = 0; i < count; i++) {
            if (aquaticAnimals[i] instanceof Dolphin)
                dolphinCount++;
            else if (aquaticAnimals[i] instanceof Penguin)
                penguinCount++;
        }
        System.out.println("Nombre de dauphins : " + dolphinCount);
        System.out.println("Nombre de pingouins : " + penguinCount);
    }
}
