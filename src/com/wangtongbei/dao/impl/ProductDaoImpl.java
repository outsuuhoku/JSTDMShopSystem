package com.wangtongbei.dao.impl;

import com.wangtongbei.bean.Product;
import com.wangtongbei.dao.ProductDao;
import com.wangtongbei.util.DruidDBUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

/**
 * @author wangtongbei
 * @create 2025-09-03 9:01
 * @desc
 */
public class ProductDaoImpl implements ProductDao {
    @Override
    public List<Product> queryAllProducts() throws SQLException {
        QueryRunner queryRunner = new QueryRunner(DruidDBUtils.getDataSource());
        String sql = "select * from product";
        return queryRunner.query(sql , new BeanListHandler<>(Product.class));
    }

    @Override
    public int deleteProductByPid(String pid) throws SQLException {
        QueryRunner queryRunner = new QueryRunner(DruidDBUtils.getDataSource());
        String sql = "delete from product where pid = ?";
        return queryRunner.update(sql , pid);
    }

    @Override
    public int insertProduct(Product product) throws SQLException {
        QueryRunner queryRunner = new QueryRunner(DruidDBUtils.getDataSource());
        String sql = "insert into product values (?,?,?,?, null ,?)";
        Object[] objects = {
                product.getPid(),
                product.getPname(),
                product.getMarket_price(),
                product.getShop_price(),
                product.getPdate()
        };
        return queryRunner.update(sql, objects);
    }

    @Override
    public int updateProductByPid(Product product) throws SQLException {
        QueryRunner queryRunner = new QueryRunner(DruidDBUtils.getDataSource());
        String sql = "update product set pname =? , market_price = ? , shop_price = ? , pdate =? where pid = ?";
        Object[] objects = {
                product.getPname(),
                product.getMarket_price(),
                product.getShop_price(),
                product.getPdate(),
                product.getPid()
        };
        return queryRunner.update(sql , objects);
    }

    @Override
    public Product queryProductByPid(String pid) throws SQLException {
        QueryRunner queryRunner = new QueryRunner(DruidDBUtils.getDataSource());
        String sql = "select * from product where pid = ?";
        return queryRunner.query(sql , new BeanHandler<>(Product.class), pid);
    }
}
