package com.example.myWebApp.Service;

import com.example.myWebApp.Model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ProductService {
    List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "Iphone", 100000),
            new Product(102, "Camera", 22002),
            new Product(103, "Perfume", 27789)));

    public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(int prodId) {
        return products.stream()
                .filter(p -> p.getProductId() == prodId)
                .findFirst().get();
                /*for(Product p : products)
                 {
                if(p.getProductId()==prodId){
                    return p;
                }
                }
        return null;*/
    }

    public void addProduct(Product prod) {
        //System.out.println(prod);
        products.add(prod);
    }

    public void updateProduct(Product prod) {
        int index = 0;
        for (int i = 0; i < products.size(); i++) {
            if (prod.getProductId() == products.get(i).getProductId()) {
                index = i;
                products.set(index, prod);
            }
        }
    }

    public void deleteProduct(int prodId) {
        /*for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId() == prodId) {
                products.remove(i);
                return;
            }
        }
    }*/
        boolean removed = products.removeIf(p -> p.getProductId() == prodId);

        if (!removed) {
            throw new IllegalArgumentException("Product not found with id: " + prodId);
        }
    }
}


