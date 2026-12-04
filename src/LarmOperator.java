public class LarmOperator extends Personal {
    private String språkKunskap;
    private int mottagnaAlarm;

    public LarmOperator(String namn, int Månadslön, String språk) {
        super(namn, Månadslön);
        this.språkKunskap = språk;
        mottagnaAlarm = 0;
        språk = "..";
    }
    public void registreraLarm(){
        mottagnaAlarm ++;
    }
@Override 
    public void arbeta(){
        System.out.println(namn + " talar " + språkKunskap + " och har tagit emot: " + mottagnaAlarm + " alarm ");
    }
}
