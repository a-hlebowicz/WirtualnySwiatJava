import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random rand = args.length > 0 ? new Random(Long.parseLong(args[0])) : new Random();
        Swiat swiat = new Swiat(20,20, rand);
        Czlowiek czlowiek = new Czlowiek(swiat, rand.nextInt(20) + 1, rand.nextInt(20) + 1);
        swiat.dodajCzlowieka(czlowiek);
        swiat.ustawSwiat();
        Okno okno = new Okno(swiat, czlowiek, new SerializatorSwiata(), new MagazynIkon());
        swiat.dodajObserwatora(okno);
    }
}