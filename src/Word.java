import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє слово як набір літер.
 */
public class Word {

    private final List<Letter> letters = new ArrayList<>();

    public Word(String r) {
        for (char c : r.toCharArray()) {
            letters.add(new Letter(c));
        }
    }

    public int length() {
        return letters.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter l : letters) {
            sb.append(l.value());
        }
        return sb.toString();
    }
}
