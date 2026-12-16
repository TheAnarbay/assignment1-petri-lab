public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {this.label = "dish";} else {
            this.label = label; }
        if (capacity >= 1 && capacity <= 100) {this.slots = new Microbe[capacity];} else {
            this.slots = new Microbe[10];
        }

        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() {
        return label; }
    public int getCount() {
        return count; }
    public int getTickNumber() {
        return tickNumber; }
    public int getCapacity() {
        return slots.length; }
    // Методы
    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {return false;} else {
            slots[count] = m;
            count++;
            return true;
        }
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        } else { return null;}
    }

    public void feedAll(int portion) {
        for(int i = 0; i < count; i++) {
<<<<<<< HEAD
            slots[].eat(portion); }
=======
            slots[i].eat(portion); }
>>>>>>> 9867e8b (feat: add Microbe, PetriDish, and Main)
    }

    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }
        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) {
                added++;
            }
        }
        return added;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null || slots[i].getEnergy() > best.getEnergy()) {
                    best = slots[i];
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int sum = 0;
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
                aliveCount++;
            }
        }
        if (aliveCount == 0){
            return 0.0;
        }
        return (double) sum / aliveCount;
    }

    public int removeDead() {
        int writeIdx = 0;
<<<<<<< HEAD
        for (int i = o; i < count; i++) {
=======
        for (int i = 0; i < count; i++) {
>>>>>>> 9867e8b (feat: add Microbe, PetriDish, and Main)
            if (slots[i].isAlive()) {
                slots[writeIdx] = slots[i];
                writeIdx++;
            }
        }
        int removed = count - writeIdx;
        for (int i = writeIdx; i < count; i++) {
            slots[i] = null;
        }
        count = writeIdx;
        return removed;
    }

    public void printReport() {
        System.out.println(label + " tick " + tickNumber + " | "
                + countAlive() + " alive / " + count + " in dish (capacity " + getCapacity() + ")");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }

    
    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, getCapacity(), countAlive(), averageEnergy());
    }
}