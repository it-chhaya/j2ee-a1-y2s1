package co.istad.jdbc.dao;

import co.istad.jdbc.model.Product;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ProductDao {


    // 1. Operation: Check a product by code
    // 2. Expected return value: boolean
    // 3. Parameters: code
    boolean existsByCode(String code) throws SQLException;


    // 1. Operation: Select a product by code
    // 2. Expected return value: Single Object of Product
    // 3. Parameters: code
    Optional<Product> findByCode(String code) throws SQLException;


    // 1. Operation: Update an existing record by code in database
    // 2. Expected return value -> affected row number
    // 3. Parameters: code, product
    int updateByCode(String code, Product product) throws SQLException;


    // 1. Operation: Insert a new record into database
    // 2. Expected return value -> affected row number
    // 3. Parameters
    int save(Product product) throws SQLException;


    // 1. Operation: Read all records from database
    // 2. Expected return value -> multiple records
    // 3. Parameters
    List<Product> findAll() throws SQLException;


    // 1. Operation: Delete a record by code
    // 2. Expected return value -> affected row number
    // 3. Parameters: code
    int deleteByCode(String code) throws SQLException;
}
