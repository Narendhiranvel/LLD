package withoutDesignPattern.creational.singleton;

public class MainWithoutSingletonCreationalPattern {

    public static void main(String[] args) {
        BankConfigWithoutSingletonCreationalPattern config1 = new BankConfigWithoutSingletonCreationalPattern();
        BankConfigWithoutSingletonCreationalPattern config2 = new BankConfigWithoutSingletonCreationalPattern();

        System.out.println(config1.getBankName()); // My Bank
        System.out.println(config1);
        System.out.println(config2);
        System.out.println(config1 == config2);    // false
    }
}
