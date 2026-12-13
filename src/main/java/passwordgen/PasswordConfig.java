package passwordgen;

public class PasswordConfig {
    private final int length;
    private final boolean useRu;
    private final boolean useEng;
    private final boolean useUpper;
    private final boolean useLower;
    private final boolean useSpecial;
    private final String allowedDigits;

    // configures settings of the password generator
    public PasswordConfig(int length, int Language, int UpperLower, boolean useSpecial, boolean useDigits) {
        this.length = length;
        switch(Language){
            case 0:
                this.useRu = false;
                this.useEng = true;
                break;
            case 1:
                this.useRu = true;
                this.useEng = false;
                break;
            case 2:
                this.useRu = true;
                this.useEng = true;
                break;
            default: throw new IllegalArgumentException("Incorrect language option. select: 0 for Eng only; 1 for Ru only; 2 for both");
        }
        switch(UpperLower){
            case 0:
                this.useLower = true;
                this.useUpper = false;
                break;
            case 1:
                this.useLower = false;
                this.useUpper = true;
                break;
            case 2:
                this.useLower = true;
                this.useUpper = true;
                break;
            default: throw new IllegalArgumentException("Incorrect case option. select: 0 for Lowercase only; 1 for Uppercase only; 2 for both");
        }
        this.useSpecial = useSpecial;
        if (useDigits) this.allowedDigits = "1234567890";
        else this.allowedDigits = "";
    }

    // alternative configuration with specific digits
    public PasswordConfig(int length, int Language, int UpperLower, boolean useSpecial, String allowedDigits) {
        this.length = length;
        switch(Language){
            case 0:
                this.useRu = false;
                this.useEng = true;
                break;
            case 1:
                this.useRu = true;
                this.useEng = false;
                break;
            case 2:
                this.useRu = true;
                this.useEng = true;
                break;
            default: throw new IllegalArgumentException("Incorrect language option. select: 0 for Eng only; 1 for Ru only; 2 for both");
        }
        switch(UpperLower){
            case 0:
                this.useLower = true;
                this.useUpper = false;
                break;
            case 1:
                this.useLower = false;
                this.useUpper = true;
                break;
            case 2:
                this.useLower = true;
                this.useUpper = true;
                break;
            default: throw new IllegalArgumentException("Incorrect case option. select: 0 for Lowercase only; 1 for Uppercase only; 2 for both");
        }
        this.useSpecial = useSpecial;
        this.allowedDigits = allowedDigits;
    }

    // commands, meant for getting specific options from the configuration
    public int getLength() {return length;}
    public boolean isUseRu() {return useRu;}
    public boolean isUseEng() {return useEng;}
    public boolean isUseUpper() {return useUpper;}
    public boolean isUseLower() {return useLower;}
    public boolean isUseSpecial() {return useSpecial;}
    public String DIGITS() {return allowedDigits;}
}