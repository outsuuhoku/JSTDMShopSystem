package com.wangtongbei.servlet;

import com.wangtongbei.bean.Product;
import com.wangtongbei.service.ProductService;
import com.wangtongbei.service.impl.ProductServiceImpl;
import com.wangtongbei.util.MyBeanUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * @author wangtongbei
 * @create 2025-09-03 9:13
 * @desc
 */
@WebServlet(name = "ProductServlet", value = "/ProductServlet")
public class ProductServlet extends BaseServlet{
    private ProductService productService = new ProductServiceImpl();


    private String updateProductByPid(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException, ServletException, IOException, SQLException {
        Map<String, String[]> parameterMap = request.getParameterMap();
        Product product = MyBeanUtils.populate(Product.class, parameterMap);
        productService.updateProductByPid(product);
        return "/ProductServlet?methodName=queryAllProducts";
    }

    private String updateProductUI(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        String pid = request.getParameter("pid");
        Product product = productService.queryProductByPid(pid);
        request.setAttribute("product", product);

        return "/updateProductByPid.jsp";
    }

    private String deleteProductByPid(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException, SQLException {
        String pid = request.getParameter("pid");
        int rows = productService.deleteProductByPid(pid);
        return "/ProductServlet?methodName=queryAllProducts";
    }

    private String insertProduct(HttpServletRequest request, HttpServletResponse response) throws InvocationTargetException, IllegalAccessException, ServletException, IOException, SQLException {
        Map<String, String[]> parameterMap = request.getParameterMap();

        Product product = new Product();
        System.out.println(product);
        // BeanUtils.populate(product, parameterMap);
        MyBeanUtils.populate(product, parameterMap);
        System.out.println(product);

        int rows = productService.insertProduct(product);
        return "/ProductServlet?methodName=queryAllProducts";
    }

    private String insertProductUI(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        return "/insertProduct.jsp";
    }


    private String queryAllProducts(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        List<Product> products = productService.queryAllProducts();
        request.setAttribute("products", products);
        return "/products.jsp";
    }
}
