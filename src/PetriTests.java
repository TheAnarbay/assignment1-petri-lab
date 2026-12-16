public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }
    public static void main(String[] args) {
        Microbe m = new Microbe("Bob", "E.coli", 60, 1.0);
        check("normal eat", m.eat(20) && m.getEnergy() == 80);

        Microbe child = m.divide();
        check("normal divide", child != null && m.getEnergy() == 40 && child.getEnergy() == 40);

        PetriDish dish = new PetriDish("Dish", 5);
        check("normal add and tick", dish.add(m) && dish.tick() == 0);

        // Границы
        Microbe zero = new Microbe("Zero", "E.coli", 0, 0.5);
        check("boundary energy 0 and size 0.5", zero.getEnergy() == 0 && zero.getSize() == 0.5);

        Microbe full = new Microbe("Full", "E.coli", 90, 1.0);
        check("boundary eat cap 100", full.eat(50) && full.getEnergy() == 100);

        Microbe max = new Microbe("Max", "E.coli", 50, 10.0);
        check("boundary size 10.0", max.getSize() == 10.0);

        // Invalid
        Microbe bad = new Microbe("", null, -5, 99.0);
        check("invalid constructor defaults", bad.getName().equals("microbe") && bad.getEnergy() == 50);

        check("invalid eat", !m.eat(-10));
        check("invalid setSize", !m.setSize(Double.NaN) && !m.setSize(0.1));

        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish defaults", badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
