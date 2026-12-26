package withoutDesignPattern.creational.singleton;

public final class BankConfigWithoutSingletonCreationalPattern {

    private final String bankName = "My Bank";

    public BankConfigWithoutSingletonCreationalPattern() {}

    public String getBankName() {
        return bankName;
    }
}
