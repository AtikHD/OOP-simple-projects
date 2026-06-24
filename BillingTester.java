package Problem3;

public class BillingTester {
    public static void main(String[] args) {
        Billing cus1 = new Billing();
        Billing cus2 = new Billing();
        System.out.println("1===========");
        cus1.createCustomer("Marry Jane", 400);
        cus2.createCustomer("Peter Parker", 200);
        System.out.println("2===========");
        cus1.cartInfo();
        System.out.println("3===========");
        cus1.addToCart("Microwave", 150);
        cus1.addToCart("PS5", 200);
        cus1.addToCart("Controller", 50);
        cus1.addToCart("Type-C Charger", 30);
        System.out.println("4===========");
        cus1.cartInfo();
        System.out.println("5===========");
        cus1.checkOut();
        System.out.println("6===========");
        cus2.cartInfo();
        System.out.println("7===========");
        cus2.addToCart("Chocolates", 20);
        cus2.addToCart("Milk", 55);
        cus2.addToCart("Bread", 30);
        cus2.addToCart("Apple", 15);
        cus2.addToCart("Sprite", 15);
        System.out.println("8===========");
        cus2.cartInfo();
        System.out.println("9===========");
        cus2.checkOut();
        System.out.println("10===========");
        cus1.cartInfo();
        System.out.println("11===========");
        cus2.cartInfo();
    }
}