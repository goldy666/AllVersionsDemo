package lab2;

public class AllVersionsDemo {
    public static void main(String[] args) {
        System.out.println("\n================ VERSION 1: Serializable classes ================");
        lab2.v1.MainV1.main(args);

        System.out.println("\n================ VERSION 2: Some classes are NOT Serializable ================");
        lab2.v2.MainV2.main(args);

        System.out.println("\n================ VERSION 3: Externalizable classes ================");
        lab2.v3.MainV3.main(args);
    }
}
