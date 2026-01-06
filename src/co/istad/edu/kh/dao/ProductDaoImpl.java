package co.istad.edu.kh.dao;

import co.istad.edu.kh.config.DatabaseConfig;
import co.istad.edu.kh.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDaoImpl implements ProductDao{

    private final Connection conn;

    public ProductDaoImpl(){
        conn = DatabaseConfig.getConn();
    }

    @Override
    public List<Product> findAll() throws SQLException {
        Statement stmt = conn.createStatement();
        String sql = """
                SELECT * 
                FROM products
                """;
        ResultSet rs = stmt.executeQuery(sql);
        List<Product> products = new ArrayList<>();
        while (rs.next()){
            Product product = new Product();
            product.setId(rs.getInt("ID"));
            product.setCode(rs.getString("CODE"));
            product.setName(rs.getString("NAME"));
            product.setPrice(rs.getBigDecimal("PRICE"));
            product.setQty(rs.getInt("QTY"));
            product.setStatus(rs.getBoolean("STATUS"));
            products.add(product);
            }

        return products;
    }

    @Override
    public int save(Product product) throws SQLException {
        String sql = """
                insert into products (code,name,price,qty,status)
                values(?,?,?,?,?)
                """;
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, product.getCode());
        pstmt.setString(2, product.getName());
        pstmt.setBigDecimal(3,product.getPrice());
        pstmt.setInt(4,product.getQty());
        pstmt.setBoolean(5, product.getStatus());

        return pstmt.executeUpdate();
    }
}
