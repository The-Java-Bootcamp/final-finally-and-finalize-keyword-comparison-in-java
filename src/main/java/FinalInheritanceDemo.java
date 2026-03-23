public class FinalInheritanceDemo {
    static class Payment {
        public final void process(double amount) {
            validate(amount);
            charge(amount);
        }

        void validate(double amount) {
            System.out.println("Validating: $" + amount);
        }

        void charge(double amount) {
            System.out.println("Charging: $" + amount);
        }
    }

    static final class SecurityToken {
        public void verify() {
            System.out.println("Token verified");
        }
    }

    // Uncommenting this causes a compilation error:
    // static class ExtendedToken extends SecurityToken { }

    public static void main(String[] args) {
        Payment payment = new Payment();
        payment.process(50.00);

        SecurityToken token = new SecurityToken();
        token.verify();
    }
}