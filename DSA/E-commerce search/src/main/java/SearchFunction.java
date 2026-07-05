import java.util.Arrays;
import java.util.Comparator;

public class SearchFunction {

    public static Product linearSearch(Product[] products, String productName) {

        for (Product product : products) {

            if (product.productName.equalsIgnoreCase(productName)) {
                return product;
            }

        }

        return null;
    }

    public static Product binarySearch(Product[] products, String productName) {

        int left = 0;
        int right = products.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            int comparison = products[mid].productName.compareToIgnoreCase(productName);

            if (comparison == 0) {
                return products[mid];
            }

            else if (comparison < 0) {
                left = mid + 1;
            }

            else {
                right = mid - 1;
            }
        }

        return null;
    }

    public static void main(String[] args) {

        Product[] products = {

                new Product(101, "Laptop", "Electronics"),
                new Product(102, "Shoes", "Fashion"),
                new Product(103, "Phone", "Electronics"),
                new Product(104, "Watch", "Accessories"),
                new Product(105, "Bag", "Fashion")

        };

        System.out.println("LINEAR SEARCH");

        Product result1 = linearSearch(products, "Watch");

        if (result1 != null)
            result1.display();
        else
            System.out.println("Product Not Found");

        Arrays.sort(products, Comparator.comparing(p -> p.productName.toLowerCase()));

        System.out.println("BINARY SEARCH");

        Product result2 = binarySearch(products, "Watch");

        if (result2 != null)
            result2.display();
        else
            System.out.println("Product Not Found");

    }
}