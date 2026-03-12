package presentation;

import exceptions.InvalidProductException;
import models.Product;
import services.ProductService;
import utils.Input;

public class ProductMenu {

    ProductService service = new ProductService();
    public void menu() {
        int choice;
        do {
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển th danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát");
            choice = Input.inputInt("Chọn: ");
            switch (choice) {
                case 1:
                    addProduct();
                    break;

            }

        } while (choice != 5);

    }


    private void addProduct() {

        try {

            int id = Input.inputInt("ID: ");
            String name = Input.inputString("Name: ");
            double price = Input.inputDouble("Price: ");
            int quantity = Input.inputInt("Quantity: ");
            String category = Input.inputString("Category: ");

            Product p = new Product(id, name, price, quantity, category);

            service.add(p);

        } catch (InvalidProductException e) {
            System.out.println(e.getMessage());
        }

    }

}