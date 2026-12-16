public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m = new Microbe("Bob", "E.coli", 50, 1.0);
        check("Correct name", m.getName().equals("Bob"));
        m.eat(20);
        check("Eating food", m.getEnergy() == 70);
        m.live();
        check("Metabolism", m.getEnergy() == 67);
        PetriDish dish = new PetriDish("Lab", 5);
        check("Adding microbe", dish.add(m) && dish.getCount() == 1);
        Microbe full = new Microbe("Full", "E.coli", 100, 1.0);

        full.eat(10);
        check("Maximum energy", full.getEnergy() == 100);

        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);

        zero.live();
        check("Zero energy", !zero.isAlive());

        Microbe parent = new Microbe("Parent", "E.coli", 80, 1.0);

        check("Division boundary", parent.canDivide());

        PetriDish small = new PetriDish("Small", 1);

        small.add(m);
        check("Full dish", !small.add(parent));
        Microbe invalid = new Microbe("", "", 500, -3.0);
        check("Invalid name", invalid.getName().equals("microbe"));
        check("Invalid energy", invalid.getEnergy() == 50);
        check("Invalid size", invalid.getSize() == 1.0);
        check("Invalid index", dish.get(-1) == null);
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}

