//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Lab 1", 12);
        dish.add(new Microbe("Amangeldy", "E.coli", 90, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 85, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 70, 0.5));
        dish.add(new Microbe("Max", "Bacillus", 60, 2.0));
        dish.add(new Microbe("Giant", "Bacillus", 40, 10.0));

        Microbe invalid = new Microbe("", "E.coli", 500, -3.0);

        System.out.println("Invalid microbe test:");
        System.out.println(invalid);
        System.out.println("Initial report:");
        dish.printReport();
        for (int i = 1; i <= 8; i++) {
            System.out.println("Tick " + i);
            if (i <= 2) {
                dish.feedAll(10);
            }
            int added = dish.tick();
            System.out.println("New microbes: " + added);
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Removed microbes: " + removed);
        }
        System.out.println("Final report:");
        System.out.println(dish);

        System.out.println("Strongest microbe:");
        System.out.println(dish.strongest());

        System.out.println("Average energy: " + dish.averageEnergy());
    }
}