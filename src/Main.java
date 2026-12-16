public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Lab Dish #1", 12);

        Microbe m1 = new Microbe("Naruto", "E.coli", 70, 3.0);
        Microbe m2 = new Microbe("Sasuke", "E.uchiha", 65, 2.0);
        Microbe m3 = new Microbe("Sakura", "E.coli", 50, 1.5);
        Microbe m4 = new Microbe("Madara", "E.uchiha", 90, 4.0);
        Microbe m5 = new Microbe("Hinata", "E.coli", 50, 1.6);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        dish.add(invalid);

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(20);
            }
            int born = dish.tick();
            int removed = dish.removeDead();
            System.out.println("Tick " + dish.getTickNumber() + " -> born: " + born + ", removed dead: " + removed);
            dish.printReport();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
    }
}