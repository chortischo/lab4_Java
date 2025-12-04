import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє текст як набір речень.
 */
public class Text {

    private final List<Sentence> sentences = new ArrayList<>();

    public Text(String r) {
        r = r.replaceAll("\\s+", " "); // заміна табів/пробілів на один пробіл

        String[] sents = r.split("(?<=[.!?])");

        for (String s : sents) {
            s = s.trim();
            if (!s.isEmpty()) {
                sentences.add(new Sentence(s));
            }
        }
    }

    public List<Sentence> getSentences() {
        return sentences;
    }
}
