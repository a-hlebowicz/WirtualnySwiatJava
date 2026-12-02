public class PolecenieNastepnejTury implements Polecenie {
    private final Swiat swiat;
    private final Czlowiek czlowiek;

    public PolecenieNastepnejTury(Swiat swiat, Czlowiek czlowiek) {
        this.swiat = swiat;
        this.czlowiek = czlowiek;
    }

    @Override
    public void wykonaj() {
        czlowiek.zatrzymaj();
        swiat.wykonajTure();
    }
}
