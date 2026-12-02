import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.List;
import java.util.Map;

public class Okno extends JFrame implements ObserwatorSwiata {
    private final JPanel panelPlanszy;
    private final JTextArea poleKomunikatow;

    private final Swiat swiat;
    private final Czlowiek czlowiek;
    private final SerializatorSwiata serializator;
    private final String[][] imagePaths;
    private final Map<Character, Polecenie> klawisze;

    Okno(Swiat swiat, Czlowiek czlowiek, SerializatorSwiata serializator) {
        this.swiat = swiat;
        this.czlowiek = czlowiek;
        this.serializator = serializator;
        this.klawisze = Map.of(
                'w', new PolecenieRuchu(swiat, czlowiek, 'w'),
                's', new PolecenieRuchu(swiat, czlowiek, 's'),
                'a', new PolecenieRuchu(swiat, czlowiek, 'a'),
                'd', new PolecenieRuchu(swiat, czlowiek, 'd'),
                'r', new PolecenieTarczy(czlowiek, this::dopiszKomunikat));
        this.setTitle("Wirtualny Świat");
        this.setSize(553, 762);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(new Color(255, 255, 255));
        this.setLayout(new BorderLayout());

        JMenuBar pasekMenu = new JMenuBar();
        JMenu menuPlik = new JMenu("Plik");
        pasekMenu.add(menuPlik);
        menuPlik.add(pozycjaMenu("Wczytaj", this::wczytaj));
        menuPlik.add(pozycjaMenu("Zapisz", this::zapisz));
        pasekMenu.add(pozycjaMenu("Następna tura", new PolecenieNastepnejTury(swiat)));
        this.setJMenuBar(pasekMenu);

        panelPlanszy = new JPanel();
        panelPlanszy.setLayout(new GridLayout(20, 20));
        this.add(panelPlanszy, BorderLayout.CENTER);

        poleKomunikatow = new JTextArea(10, 30);
        poleKomunikatow.setEditable(false);
        this.add(new JScrollPane(poleKomunikatow), BorderLayout.SOUTH);

        imagePaths = new String[21][21];

        odswiezPlansze();

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                Polecenie polecenie = klawisze.get(e.getKeyChar());
                if (polecenie != null) wykonaj(polecenie);
            }
        });
        this.setFocusable(true);
        this.requestFocusInWindow();

        this.setVisible(true);
    }

    private JMenuItem pozycjaMenu(String nazwa, Polecenie polecenie) {
        JMenuItem pozycja = new JMenuItem(nazwa);
        pozycja.addActionListener(e -> wykonaj(polecenie));
        return pozycja;
    }

    private void wykonaj(Polecenie polecenie) {
        polecenie.wykonaj();
        odswiezPlansze();
    }

    private void odswiezPlansze() {
        ustawSciezki();
        panelPlanszy.removeAll();
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                ImageIcon imageIcon = new ImageIcon(imagePaths[i][j]);
                JLabel label = new JLabel(imageIcon);
                label.setName(i + "," + j);
                label.setComponentPopupMenu(menuDodawania(i, j));
                panelPlanszy.add(label);
            }
        }
        panelPlanszy.revalidate();
        panelPlanszy.repaint();
    }

    private JPopupMenu menuDodawania(int wiersz, int kolumna) {
        JPopupMenu menu = new JPopupMenu();
        for (Gatunek gatunek : Gatunek.values()) {
            if (!gatunek.dodawalny()) continue;
            menu.add(pozycjaMenu("Dodaj " + gatunek.nazwa(),
                    new PolecenieDodania(swiat, gatunek, wiersz, kolumna, this::dopiszKomunikat)));
        }
        return menu;
    }

    private void ustawSciezki() {
        Organizm[][] mapaOrganizmow = swiat.getMapaOrganizmow();
        for (int i = 0; i < 20; i++) {
            for (int j = 0; j < 20; j++) {
                if (mapaOrganizmow[i + 1][j + 1] == null) {
                    imagePaths[i][j] = "src/ikony/puste.png";
                } else {
                    imagePaths[i][j] = mapaOrganizmow[i + 1][j + 1].ikona;
                }
            }
        }
    }

    private void zapisz() {
        JFileChooser wybor = new JFileChooser(".");
        if (wybor.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try (Writer plik = new FileWriter(wybor.getSelectedFile())) {
            serializator.zapisz(swiat, czlowiek, plik);
            dopiszKomunikat("Zapisano stan gry.");
        } catch (IOException ex) {
            dopiszKomunikat("Nie udało się zapisać pliku: " + ex.getMessage());
        }
    }

    private void wczytaj() {
        JFileChooser wybor = new JFileChooser(".");
        if (wybor.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        try (Reader plik = new FileReader(wybor.getSelectedFile())) {
            serializator.wczytaj(swiat, czlowiek, plik);
            dopiszKomunikat("Wczytano stan gry.");
        } catch (IOException ex) {
            dopiszKomunikat("Nie udało się wczytać pliku: " + ex.getMessage());
        }
    }

    @Override
    public void poTurze(int tura, List<String> komunikaty) {
        dopiszKomunikat("\n" + "tura " + tura);
        for (String komunikat : komunikaty) {
            dopiszKomunikat(komunikat);
        }
    }

    private void dopiszKomunikat(String komunikat) {
        poleKomunikatow.append(komunikat + "\n");
    }
}
