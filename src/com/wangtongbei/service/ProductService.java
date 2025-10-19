package com.wangtongbei.service;

import com.wangtongbei.bean.Product;

import java.sql.SQLException;
import java.util.List;

/**
 * @author wangtongbei
 * @create 2025-09-03 8:59
 * @desc
 */
public interface ProductService {
    List<Product> queryAllProducts() throws SQLException;

    int insertProduct(Product product) throws SQLException;

    int deleteProductByPid(String pid) throws SQLException;

    Product queryProductByPid(String pid) throws SQLException;

    int updateProductByPid(Product product) throws SQLException;
}
