package session16;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        ProductRepository pr = new ProductRepository();
        pr.add(new ElectronicProduct("1", "Nồi cơm điện", 2000000, 8));
        pr.add(new ElectronicProduct("2", "Máy giặt", 14000000, 24));
        pr.add(new FoodProduct("3", "Gà ủ muối", 150000, 15));
        pr.add(new FoodProduct("4", "Mì trộn", 40000, 5));

        List<Product> products = pr.findAll();
        if (products != null && !products.isEmpty()) {
            for (Product p : products) {
                p.displayInfo();
                System.out.println("Thanh tien: " + p.calculateFinalPrice());
                System.out.println();
            }
        }

        Product product = pr.findById("1");
        if (product != null) {
            System.out.println("Tìm thấy sản phẩm với id = 1:");
            product.displayInfo();
            System.out.println("Thanh tien: " + product.calculateFinalPrice());
        } else {
            System.out.println("Không tìm thấy sản phẩm với id = 1");
        }

        if (products != null && !products.isEmpty()) {
            Collections.sort(products, Comparator.comparing(Product::getPrice));
            System.out.println("Sắp xếp thành công!");

            for (Product p : products) {
                p.displayInfo();
                System.out.println("Thanh tien: " + p.calculateFinalPrice());
                System.out.println();
            }
        }

        HashMap<String, Integer> map = new HashMap<>();
        map.put("Electronic", 0);
        map.put("Food", 0);

        for (Product p : products) {
            if (p instanceof ElectronicProduct) {
                map.put("Electronic", map.get("Electronic") + 1);
            } else if (p instanceof FoodProduct) {
                map.put("Food", map.get("Food") + 1);
            }
        }

        System.out.println("Electronic products: " + map.get("Electronic"));
        System.out.println("Food products: " + map.get("Food"));

    }
}
