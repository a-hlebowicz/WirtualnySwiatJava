import java.util.function.Consumer;

public class PolecenieTarczy implements Polecenie {
    private final Czlowiek czlowiek;
    private final Consumer<String> dziennik;

    public PolecenieTarczy(Czlowiek czlowiek, Consumer<String> dziennik) {
        this.czlowiek = czlowiek;
        this.dziennik = dziennik;
    }

    @Override
    public void wykonaj() {
        czlowiek.aktywujUmietnosc();
        dziennik.accept("Człowiek aktywował umiejętność.");
    }
}
