/**
 * Клас, що представляє одну літеру.
 */
public record Letter(char value) {

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
