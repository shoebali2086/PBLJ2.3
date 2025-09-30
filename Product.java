import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

class Product {
        private String name;
        private double price;
        private String category;

        public Product(String name, double price, String category) {
                this.name = name;
                this.price = price;
                this.category = category;
        }

        public String getName() {
                return name;
        }

        public double getPrice() {
                return price;
        }

        public String getCategory() {
                return category;
        }

        @Override
        public String toString() {
                return String.format("Product{name='%s', price=%.2f, category='%s'}",
                                name, price, category);
        }

        public static void main(String[] args) {
                List<Product> products = Arrays.asList(
                                new Product("Laptop", 80000, "Electronics"),
                                new Product("Phone", 50000, "Electronics"),
                                new Product("TV", 60000, "Electronics"),
                                new Product("Shirt", 2000, "Clothing"),
                                new Product("Jeans", 3000, "Clothing"),
                                new Product("Shoes", 4000, "Clothing"),
                                new Product("Milk", 50, "Grocery"),
                                new Product("Rice", 80, "Grocery"),
                                new Product("Oil", 150, "Grocery"));

                // Group by category
                System.out.println("🔹 Products grouped by category:");
                Map<String, List<Product>> grouped = products.stream()
                                .collect(Collectors.groupingBy(Product::getCategory));
                grouped.forEach((cat, list) -> {
                        System.out.println(cat + ": " + list);
                });

                // Most expensive product in each category
                System.out.println("\n🔹 Most expensive product in each category:");
                Map<String, Optional<Product>> maxPrice = products.stream()
                                .collect(Collectors.groupingBy(
                                                Product::getCategory,
                                                Collectors.maxBy(Comparator.comparingDouble(Product::getPrice))));
                maxPrice.forEach((cat, prod) -> {
                        System.out.println(cat + ": " + prod.orElse(null));
                });

                // Average price of all products
                double avgPrice = products.stream()
                                .collect(Collectors.averagingDouble(Product::getPrice));
                System.out.println("\n🔹 Average price of all products: " + avgPrice);
        }
}
