package com.wangtongbei.service.impl;

import com.wangtongbei.bean.Product;
import com.wangtongbei.dao.ProductDao;
import com.wangtongbei.dao.impl.ProductDaoImpl;
import com.wangtongbei.service.ProductService;

import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

/**
 * @author wangtongbei
 * @create 2025-09-03 9:04
 * @desc
 */
public class ProductServiceImpl implements ProductService {
    ProductDao productDao = new ProductDaoImpl();

    @Override
    public List<Product> queryAllProducts() throws SQLException {
        return productDao.queryAllProducts();
    }

    @Override
    public int deleteProductByPid(String pid) throws SQLException {
        return productDao.deleteProductByPid(pid);
    }

    @Override
    public int insertProduct(Product product) throws SQLException {
        product.setPid(UUID.randomUUID().toString().replace("-", "").toUpperCase());
        return productDao.insertProduct(product);
    }

    @Override
    public Product queryProductByPid(String pid) throws SQLException {
        return productDao.queryProductByPid(pid);
    }

    @Override
    public int updateProductByPid(Product product) throws SQLException {
        return productDao.updateProductByPid(product);
    }
}
