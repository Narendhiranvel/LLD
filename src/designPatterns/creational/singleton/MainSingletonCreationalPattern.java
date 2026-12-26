package designPatterns.creational.singleton;

public class MainSingletonCreationalPattern {

    public static void main(String[] args) {
        BankConfigSingletonCreationalPattern config1 = BankConfigSingletonCreationalPattern.getInstance();
        BankConfigSingletonCreationalPattern config2 = BankConfigSingletonCreationalPattern.getInstance();

        System.out.println(config1.getBankName()); // My Bank
        System.out.println(config1);
        System.out.println(config2);
        System.out.println(config1 == config2);    // true
    }
}
