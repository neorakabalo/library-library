import java.util.Scanner;
public class TesterBook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter details for the FIRST book:");
        System.out.print("Title: ");
        String title1 = scanner.nextLine();
        System.out.println("author:");
        String author1 = scanner.nextLine();
        System.out.println(" price: ");
        double price1 = scanner.nextDouble();
        System.out.println("pages: ");
        int pages1 = scanner.nextInt();
        scanner.nextLine();

        Book book1 = new Book(title1, author1, price1, pages1);

        System.out.println("Enter details for the SECOND book: ");
        System.out.println(" Title: ");
        String title2 = scanner.nextLine();
        System.out.println("author: ");
        String author2 = scanner.nextLine();
        System.out.println(" price: ");
        double price2 = scanner.nextDouble();
        System.out.println("pages: ");
        int pages2 = scanner.nextInt();
        scanner.nextLine();
        Book book2 = new Book(title2, author2, price2, pages2);

        System.out.println("First Book Details  ");
        book1.printDetails();

        System.out.println("second Book Details ");
        book2.printDetails();

        System.out.println("Enter a new price for the first book: ");
        double newPrice = scanner.nextDouble();
        book1.setPrice(newPrice);


        System.out.println(" First Book Details After Price Update: ");
        book1.printDetails();

    }
}
