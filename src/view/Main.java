package view;

import model.*;

public class Main {
    public static void main(String[] args) {
        SaleReceipt saleReceipt = new SaleReceipt();

        saleReceipt.addProduct(new Product("Arroz", 5.50, 2));
        saleReceipt.addProduct(new Product("Feijão", 7.00, 3));
        saleReceipt.addProduct(new Product("Macarrão", 4.50, 1));

        saleReceipt.showReceipt();
    }
}
