package shared;

import java.util.ArrayList;
import java.util.List;

import model.Product;
import repository.ProductRepository;

public class OrderData {
    
    private static List<Product> products = new ArrayList<>();

    // Ambil daftar produk saat ini
    public static List<Product> getProducts() {
        return products;
    }

    // Refresh daftar produk dari database
    public static void refreshProducts() {
        products.clear();
        products.addAll(ProductRepository.getAllProducts());
    }

    // Tambahkan produk ke order
    public static void addProduct(Product product) {
        for (Product existingProduct : products) {
            if (existingProduct.getName().equals(product.getName())) {
                existingProduct.increaseQty(); // Jika produk sudah ada, tambah qty
                return;
            }
        }
        products.add(product); // Jika produk belum ada, tambahkan ke daftar
    }

    // Hitung total harga
    public static double getTotalPrice() {
        return products.stream().mapToDouble(Product::getTotalPrice).sum();
    }

    // Bersihkan order (reset daftar produk)
    public static void clearProducts() {
        products.clear();
    }
}