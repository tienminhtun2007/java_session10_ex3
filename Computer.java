package session10.btvn;

public class Computer {
    public double calculatePrice(double basePrice) {
        System.out.println("Chỉ tính theo giá gốc: ");
        return basePrice;
    }
    public double calculatePrice(double basePrice, double tax) {
        System.out.println("Tính theo giá gốc + thuế (VAT): ");
        return basePrice * tax;
    }
    public double calculatePrice(double basePrice, double tax, double discount) {
        System.out.println("Tính theo giá gốc + thuế + giảm giá (discount): ");
        return basePrice * tax + discount;
    }
    public static void main(String[] args) {
        Computer computer = new Computer();
        System.out.println(computer.calculatePrice(5.5));
        System.out.println(computer.calculatePrice(5.5, 4.3));
        System.out.println(computer.calculatePrice(5.5, 4.3, 1.6));
    }
}
