public class App {
    public static void main(String[] args) {
        System.out.println("--- Räddningssystemet startar ---");

        // 1. Polymorfism: Array av typen Personal
        Personal[] station = new Personal[2];

        station[0] = new LarmOperator("Alice", 28000, "Svenska, Eng, Arabiska");
        station[1] = new BrandSoldat("Bob", 32000, 9);

        // 2. Casting för att komma åt unika metoder
        BrandSoldat bob = (BrandSoldat)station[1];
        bob.registreraUtryckning();
        bob.registreraUtryckning();

        // 2. Casting för att komma åt unika metoder
        LarmOperator Alice = (LarmOperator)station[0];
        Alice.registreraLarm();
      

        System.out.println("\n--- Aktuellt arbetspass ---");

        for (Personal p : station) {
            p.arbeta(); // Polymorft anrop
            System.out.println(p.getNamn() + " (Lön: " + p.getMånadslön() + " kr)");
            System.out.println("----------------------------------------");
        }
    }
}