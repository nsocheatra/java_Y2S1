package co.istad.edu.kh.service;

import co.istad.edu.kh.dao.ProductDao;
import co.istad.edu.kh.model.Product;

import java.util.List;

public interface ProductService {
    List<Product> findAll();
    void save(Product product);
}
