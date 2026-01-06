package co.istad.edu.kh.dao;

import co.istad.edu.kh.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDao {

    // Step 1 : Create
    // 1. Create new record
    // 2. Expected return value -> return type
    // 3. Parameter

    int save(Product product) throws SQLException;


    // 1. Read all records
    // 2. Expected return value -> return type record

    List<Product> findAll() throws SQLException;

    // Step 3 : Update

    // Step 4 : Delete
}
