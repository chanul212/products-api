package uk.ac.westminster.products_api;

public interface Discountable {

    // A contract: no bodies, no fields, no constructor.
    // Any class that implements this promises to provide both methods.
    void applyDiscount(double rate);

    double getDiscountedPrice();
}
