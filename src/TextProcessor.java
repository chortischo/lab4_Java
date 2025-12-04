import java.util.HashSet;
import java.util.Set;

/**
 * Логіка пошуку слів заданої довжини у всіх питальних реченнях тексту.
 */
public class TextProcessor {

    public static Set<String> findInQuest(Text text, int targetLength) {
        Set<String> result = new HashSet<>();

        for (Sentence s : text.getSentences()) {
            if (!s.isQuest())
                continue;

            for (Word w : s.getWords()) {
                if (w.length() == targetLength) {
                    result.add(w.toString().toLowerCase());
                }
            }
        }

        return result;
    }
}
