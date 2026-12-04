import java.text.NumberFormat;
import java.util.Locale;

public final class Moeda {
    private static final NumberFormat FORMATO =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private Moeda() {
    }

    public static String formatar(double valor) {
        return FORMATO.format(valor);
    }
}
