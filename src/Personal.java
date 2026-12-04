public class Personal {
    protected String namn;
    protected int månadslön;

    public Personal(String namn, int månadslön) {
        this.namn = namn;
        this.månadslön = månadslön;

    }

    public String getNamn() {
        return namn;
    }

    public int getMånadslön() {
        return månadslön;
    }

    public void setMånadslön(int lön) {

        this.månadslön = lön;
    }

    public void arbeta() {
System.out.println(namn + "is working");
    }
}
