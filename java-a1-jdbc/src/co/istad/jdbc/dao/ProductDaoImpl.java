package co.istad.jdbc.dao;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.model.Product;

import javax.swing.text.html.Option;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDaoImpl implements ProductDao {

    // Dependency
    private final Connection conn;

    public ProductDaoImpl() {
        conn = DbConfig.getInstance();
    }

    @Override
    public Optional<Product> findByCode(String code) throws SQLException {

        // Define SQL
        final String SQL = """
                SELECT *
                FROM products
                WHERE code = ?
                """;

        // Create statement object
        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1, code);

        ResultSet rs = pstmt.executeQuery();
        Product product;
        if(rs.next()) {
            product = new Product();
            product.setId(rs.getInt("id"));
            product.setCode(rs.getString("code"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setQty(rs.getInt("qty"));
            product.setDeleted(rs.getBoolean("is_deleted"));
            return Optional.of(product);
        }

        return Optional.empty();
    }


    @Override
    public boolean existsByCode(String code) throws SQLException {
        // Define SQL
        final String SQL = """
                SELECT EXISTS(
                    SELECT code FROM products WHERE code = ?
                );
                """;
        // Create statement object
        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1, code);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next())
            return rs.getBoolean("exists");
        else
            return false;
    }


    @Override
    public int updateByCode(String code, Product product) throws SQLException {
        // Define SQL
        final String SQL = """
                UPDATE products
                SET name = ?, price = ?, qty = ?
                WHERE code = ?
                """;

        // Create statement object
        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1, product.getName());
        pstmt.setBigDecimal(2, product.getPrice());
        pstmt.setInt(3, product.getQty());
        pstmt.setString(4, code);

        // Set auto commit = false
        // Create local transaction
        conn.setAutoCommit(false);

        int affectedRow = pstmt.executeUpdate();
        System.out.println("Affected row: " + affectedRow);

        // Save local transaction
        if (product.getQty() > 1000)
            conn.commit();

        return affectedRow;
    }


    @Override
    public int save(Product product) throws SQLException {
        // SQL
        final String SQL = """
                INSERT INTO products(code, name, price, qty, is_deleted)
                VALUES (?, ?, ?, ?, ?);
                """;
        // Create statement object
        PreparedStatement pstmt = conn.prepareStatement(SQL);

        // Set value to PSTMT
        pstmt.setString(1, product.getCode());
        pstmt.setString(2, product.getName());
        pstmt.setBigDecimal(3, product.getPrice());
        pstmt.setInt(4, product.getQty());
        pstmt.setBoolean(5, product.getDeleted());

        return pstmt.executeUpdate();
    }

    @Override
    public List<Product> findAll() throws SQLException {

        // Step 4: Create statement object
        Statement stmt = conn.createStatement();

        // Step 5: Execute SQL or Query
        // DESC = Descending (10->1, Z->A) | ASC = Ascending (1->10, A->Z)
        final String SQL = """
                SELECT *
                FROM products
                ORDER BY name, price DESC
                """;
        ResultSet rs = stmt.executeQuery(SQL);

        // Step 6: Process ResultSet
        List<Product> productList = new ArrayList<>();
        while(rs.next()) {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setCode(rs.getString("code"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setQty(rs.getInt("qty"));
            product.setDeleted(rs.getBoolean("is_deleted"));
            productList.add(product);
        }

        return productList;
    }


    @Override
    public int deleteByCode(String code) throws SQLException {
        final String SQL = """
                DELETE
                FROM products
                WHERE code = ?
                """;
        PreparedStatement pstmt = conn.prepareStatement(SQL);
        pstmt.setString(1, code);
        return pstmt.executeUpdate();
    }
}
