package designPatterns.creational.singleton;

public final class BankConfigSingletonCreationalPattern {

    private final String bankName = "My Bank";

    private static final BankConfigSingletonCreationalPattern INSTANCE = new BankConfigSingletonCreationalPattern();

    private BankConfigSingletonCreationalPattern() {}

    public static BankConfigSingletonCreationalPattern getInstance() {
        return INSTANCE;
    }

    public String getBankName() {
        return bankName;
    }
}
