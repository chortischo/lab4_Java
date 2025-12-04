import java.util.ArrayList;
import java.util.List;

/**
 * Клас, що представляє речення як набір слів і розділових знаків.
 */
public class Sentence {

    private final List<Object> p = new ArrayList<>();

    public Sentence(String r) {
        r = r.replaceAll("\\s+", " ").trim();

        String[] tok = r.split("(?=[,!?])|\\s+");

        for (String t : tok) {
            if (t.isEmpty())
                continue;

            if (t.matches("[,!?.]")) {
                p.add(new Punctuation(t.charAt(0)));
            } else {
                p.add(new Word(t));
            }
        }
    }

    public boolean isQuest() {
        return p.stream().anyMatch(p -> p instanceof Punctuation && ((Punctuation) p).symbol() == '?');
    }

    public List<Word> getWords() {
        List<Word> w = new ArrayList<>();
        for (Object p : p) {
            if (p instanceof Word) {
                w.add((Word) p);
            }
        }
        return w;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Object p : p)
            sb.append(p.toString()).append(" ");
        return sb.toString().trim();
    }
}
