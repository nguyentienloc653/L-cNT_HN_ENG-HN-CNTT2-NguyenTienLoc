package services;

import exceptions.InvalidProductException;
import models.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private List<Product> list = new ArrayList<>();

    public void add(Product p) throws InvalidProductException {
        for (Product pr : list) {
            if (pr.getId() == p.getId()) {
                throw new InvalidProductException("ID bị trùng");
            }
        }

        list.add(p);
        System.out.println("Thêm thành công");
    }

}