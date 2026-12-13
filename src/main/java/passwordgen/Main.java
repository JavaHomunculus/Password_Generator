package passwordgen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        // Displays estimated time for password generation
        PasswordBenchmark runtime = new PasswordBenchmark();
        runtime.estimate();

        // Generating a password
        PasswordGenerator generator = new PasswordGenerator();
        BufferedReader in =new BufferedReader(new InputStreamReader(System.in));
        try {
            System.out.print("Enter password length: ");
            int Length = Integer.parseInt(in.readLine());
            System.out.print("Enter language setting: 0-Eng only; 1-Ru only; 2-Both: ");
            int Language = Integer.parseInt(in.readLine());
            System.out.print("Enter case setting: 0-Lower case only; 1-Upper case only; 2-Both: ");
            int CharCase = Integer.parseInt(in.readLine());
            System.out.print("Enter whether there are special symbols in the password(true|false): ");
            boolean Special = Boolean.parseBoolean(in.readLine());
            System.out.print("Enter whether there are digits in the password(true|false)|specific digits: ");
            String Digit = in.readLine();
            if (Digit.equalsIgnoreCase("true") || Digit.equalsIgnoreCase("false")) {
                boolean Digits = Boolean.parseBoolean(Digit);
                PasswordConfig config = new PasswordConfig(Length, Language, CharCase, Special, Digits);
                System.out.printf("Generated password: %s", generator.generate(config));
            } else {
                PasswordConfig config = new PasswordConfig(Length, Language, CharCase, Special, Digit);
                System.out.printf("Generated password: %s", generator.generate(config));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}