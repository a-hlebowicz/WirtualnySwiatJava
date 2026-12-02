public class PolecenieNastepnejTury implements Polecenie {
    private final Swiat swiat;

    public PolecenieNastepnejTury(Swiat swiat) {
        this.swiat = swiat;
    }

    @Override
    public void wykonaj() {
        swiat.wykonajTure();
    }
}
