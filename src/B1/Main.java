package B1;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(4,5);
        System.out.printf("Dien tich hinh chu nhat la: %.2f\n", rectangle.getArea());
        System.out.printf("Chu vi hinh chu nhat la: %.2f", rectangle.getPerimeter());
    }
}
