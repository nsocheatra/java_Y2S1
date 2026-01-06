package co.istad.edu.kh;

import co.istad.edu.kh.config.DatabaseConfig;
import co.istad.edu.kh.model.Product;
import co.istad.edu.kh.service.ProductService;
import co.istad.edu.kh.service.ProductServiceImpl;
import co.istad.edu.kh.util.InputUtil;
import co.istad.edu.kh.view.View;

import java.math.BigDecimal;
import java.util.List;

public class JdbcApp {
    public static void main(String[] args) {
        DatabaseConfig.init();
        ProductService productService = new ProductServiceImpl();
        do {


            View.printMenu();


            int menu = InputUtil.getInteger("Enter menu option");
            switch (menu) {

                case 0 -> System.exit(0);
                case 1 -> {
                    try {
                        List<Product> productList = productService.findAll();
                        View.printProductList(productList);
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 2 -> {

                }
                case 3 -> {
                    String code = InputUtil.getText("Enter product code: ");
                    String name = InputUtil.getText("Enter product name: ");
                    BigDecimal price = InputUtil.getMoney("Enter product price: ");
                    Integer qty = InputUtil.getInteger("Enter product qty: ");
                    Product product = new Product(code, name, price, qty, true);
                    try {
                        productService.save(product);
                        View.printHeader("Product save successfully...!");
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }

                }
                case 4 -> {

                }
                case 5 -> {}
                default -> System.out.println("Invalid Menu....!");
            }
        }while (true);

    }
}
