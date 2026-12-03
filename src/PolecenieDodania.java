import java.util.function.Consumer;

public class PolecenieDodania implements Polecenie {
    private final Swiat swiat;
    private final Gatunek gatunek;
    private final int wiersz;
    private final int kolumna;
    private final Consumer<String> dziennik;

    public PolecenieDodania(Swiat swiat, Gatunek gatunek, int wiersz, int kolumna, Consumer<String> dziennik) {
        this.swiat = swiat;
        this.gatunek = gatunek;
        this.wiersz = wiersz;
        this.kolumna = kolumna;
        this.dziennik = dziennik;
    }

    @Override
    public void wykonaj() {
        swiat.dodajOrganizm(gatunek.symbol(), wiersz + 1, kolumna + 1);
        dziennik.accept("Dodaj " + gatunek.nazwa() + " do pola o koordynatach: " + wiersz + "," + kolumna);
    }
}
