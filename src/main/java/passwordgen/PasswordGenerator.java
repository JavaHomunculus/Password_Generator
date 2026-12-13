package passwordgen;

import java.security.SecureRandom;
import java.util.Random;

public class PasswordGenerator {
    private static final String LOWERCASE_EN = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE_EN = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE_RU = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String UPPERCASE_RU = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ";
    private static final String SPECIAL_CHARS = "!?@#$%&*";
    private final Random random = new SecureRandom();

    //Generates a password based on the provided configuration.
    public String generate(PasswordConfig config) {
        StringBuilder charPool = new StringBuilder();

        // Builds a character pool based on the configuration
        if (config.isUseEng()) {
            if (config.isUseLower()) charPool.append(LOWERCASE_EN);
            if (config.isUseUpper()) charPool.append(UPPERCASE_EN);
        }
        if (config.isUseRu()) {
            if (config.isUseLower()) charPool.append(LOWERCASE_RU);
            if (config.isUseUpper()) charPool.append(UPPERCASE_RU);
        }
        if (!config.DIGITS().isEmpty()) {charPool.append(config.DIGITS());}
        if (config.isUseSpecial()) {charPool.append(SPECIAL_CHARS);}

        // Generates a password
        StringBuilder password = new StringBuilder(config.getLength());
        int poolSize = charPool.length();

        for (int i = 0; i < config.getLength(); i++) {
            int randomChar = random.nextInt(poolSize);
            password.append(charPool.charAt(randomChar));
        }

        return password.toString();
    }
}