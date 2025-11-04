package model;

import java.util.ArrayList;
import java.util.List;

public class SaleReceipt {
    private List<Product> products;

    public SaleReceipt() {
        products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotalSale() {
        double total = 0;
        for (Product product : products) {
            total += product.getTotalPrice();
        }
        return total;
    }

    public void showReceipt() {
        System.out.println("========== Nota de Venda ==========");
        for (Product product : products) {
            System.out.printf("Produto: %s\nQuantidade: %d\nPreço Unitário: R$ %.2f\nPreço Total: R$ %.2f\n\n",
                    product.getName(), product.getQuantity(), product.getUnitPrice(), product.getTotalPrice());
        }
        System.out.printf("Valor Total da Venda: R$ %.2f\n", calculateTotalSale());
    }
}
