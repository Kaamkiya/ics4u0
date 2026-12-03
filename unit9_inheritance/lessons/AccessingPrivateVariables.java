public class AccessingPrivateVariables {
    public static void main(String[] args) {
        Child ch = new Child("This is a secret");
        ch.reveal();
    }
}

class Parent {
    private String secret;

    public Parent(String s) {
        secret = s;
    }

    protected String getSecret() {
        return secret;
    }
}

class Child extends Parent {
    public Child(String s) {
        super(s);
    }

    public void reveal() {
        System.out.println(getSecret());
    }
}
