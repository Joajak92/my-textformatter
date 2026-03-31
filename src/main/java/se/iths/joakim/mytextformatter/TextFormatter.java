package se.iths.joakim.mytextformatter;

public class TextFormatter {

    public String toUpperCase(String text) {
        if (text == null) {
            return null;
        }
        return text.toUpperCase();
    }

    public String toLowerCase(String text) {
        if (text == null) {
            return null;
        }
        return text.toLowerCase();
    }

    public String removeSpaces(String text) {
        if (text == null) {
            return null;
        }
        return text.trim().replaceAll("\\s+", " ");
    }
}
