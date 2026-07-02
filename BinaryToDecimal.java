public class BinaryToDecimal {
    public static void main(String[] args) {

        int binary = 1011; // Example binary
        int decimal = Integer.parseInt(String.valueOf(binary), 2);
        System.out.println("Decimal of " + binary + " is " + decimal);
        
    }
}