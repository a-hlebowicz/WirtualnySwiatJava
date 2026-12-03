import javax.swing.ImageIcon;
import java.util.HashMap;
import java.util.Map;

public class MagazynIkon {
    private final Map<String, ImageIcon> ikony = new HashMap<>();

    public ImageIcon ikona(String sciezka) {
        return ikony.computeIfAbsent(sciezka, ImageIcon::new);
    }
}
