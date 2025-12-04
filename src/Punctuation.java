/**
 * Клас для розділового знака.
 */
public record Punctuation(char symbol) {

    @Override
    public String toString() {
        return String.valueOf(symbol);
    }
}
