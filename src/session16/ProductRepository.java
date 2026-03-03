package session16;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository implements IRepository<Product> {
    ArrayList<Product> products = new ArrayList<>();
    HashMap<String, Product> productMap = new HashMap<>();

    @Override
    public List<Product> findAll() {
        return products;
    }

    @Override
    public Product findById(String id) {
        if (id == null) {
            return null;
        }
        return productMap.get(id);
    }

    @Override
    public boolean removeById(String id) {
        if (id == null) {
            return false;
        }
        Product product = productMap.get(id);
        if (product == null) {
            return false;
        }
        productMap.remove(id);
        products.remove(product);
        return true;
    }

    @Override
    public boolean add(Product item) {
        if (item == null || item.getId() == null) {
            System.out.println("Sản phẩm không hợp lệ !");
            return false;
        }
        if (products.contains(item) || productMap.containsKey(item.getId())) {
            System.out.println("Sản phẩm đã tồn tại !");
            return false;
        }
        products.add(item);
        productMap.put(item.getId(), item);
        System.out.printf("Thêm sản phẩm %s thành công.\n", item.getName());
        return true;
    }


}
