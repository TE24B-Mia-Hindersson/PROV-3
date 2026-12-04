public class BrandSoldat extends Personal {
    private int fysikBetyg;
    private int antalUttryckningar;

    public BrandSoldat(String namn, int Månadslön, int betyg) {
        super(namn, Månadslön);
        this.fysikBetyg = betyg;
        antalUttryckningar = 0;
        betyg = 0;
    }

    public void registreraUtryckning() {
        antalUttryckningar++;
    }

    @Override
    public void arbeta() {
System.out.println(namn + " har " + fysikBetyg + " i fysik och har gjort: " + antalUttryckningar + " uttryckningar ");
    }

}
