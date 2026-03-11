package dandyterminal;

public class Toon {
    private String nume;
    private ToonInfo info;

    public Toon(String nume, ToonInfo info) {
        this.nume = nume;
        this.info = info;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public ToonInfo getInfo() {
        return info;
    }

    public void setInfo(ToonInfo info) {
        this.info = info;
    }
}
