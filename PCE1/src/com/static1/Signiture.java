package com.static1;

public class Signiture {

    final synchronized public static void main(String... args) {
        System.out.println("HII Chaitali");
        int a[] = {1, 2, 3, 4};

        main(a);
        main();
        main(new String[] {"a"});  // valid
    }


    public static void main(int[] a) {
        System.out.println("Main accepting integer type array");
    }

    public static void main() {
        System.out.println("Main accepting my argument ");
    }

    public static void main(char a) {
        System.out.println("Main accepting character input ");
    }
}
