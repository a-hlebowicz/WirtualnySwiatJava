public class PolecenieRuchu implements Polecenie {
    private final Swiat swiat;
    private final Czlowiek czlowiek;
    private final char kierunek;

    public PolecenieRuchu(Swiat swiat, Czlowiek czlowiek, char kierunek) {
        this.swiat = swiat;
        this.czlowiek = czlowiek;
        this.kierunek = kierunek;
    }

    @Override
    public void wykonaj() {
        czlowiek.setWejscie(kierunek);
        swiat.wykonajTure();
    }
}
