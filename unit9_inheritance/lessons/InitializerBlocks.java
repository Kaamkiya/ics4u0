public class InitializerBlocks {
    public static void main(String[] args) {
        C x = new C();
        C y = new C();
    }
}

class A {
    static {
        System.out.println("A");
    }

    public A() {
        System.out.println("constructing A");
    }
}

class B extends A {
    static {
        System.out.println("B");
    }

    public B() {
        System.out.println("constructing B");
    }
}

class C extends B {
    static {
        System.out.println("C");
    }

    public C() {
        System.out.println("constructing C");
    }
}
