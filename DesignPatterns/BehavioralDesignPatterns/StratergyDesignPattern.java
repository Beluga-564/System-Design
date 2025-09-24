package DesignPatterns.BehavioralDesignPatterns;

interface PaymentStratergy {
    void processPayment();
}

class PayPalPayment implements PaymentStratergy {
    @Override
    public void processPayment() {
        System.out.println("Processing PayPal payment");
    }
}

class CryptoPayment implements PaymentStratergy {
    @Override
    public void processPayment() {
        System.out.println("Processing crypto payment");
    }
}

class CreditCardPayment implements PaymentStratergy {
    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment");
    }
}

class StripePayment implements PaymentStratergy {
    @Override
    public void processPayment() {
        System.out.println("Processing Stripe payment");
    }
}

class PaymentProcessor {
    private PaymentStratergy paymentStratergy;
    public PaymentProcessor(PaymentStratergy paymentStratergy) {
        this.paymentStratergy = paymentStratergy;
    }

    public void processPayment() {
        paymentStratergy.processPayment();
    }

    public void setPaymentStratergy(PaymentStratergy paymentStratergy) {
        this.paymentStratergy = paymentStratergy;
    }
}

public class StratergyDesignPattern {
    public static void main(String[] args) {
        PaymentStratergy creditCard = new CreditCardPayment();
        PaymentStratergy payPal = new PayPalPayment();

        PaymentProcessor processor = new PaymentProcessor(creditCard);
        processor.processPayment();

        processor.setPaymentStratergy(payPal);
        processor.processPayment();
    }
}
