package com.wangtongbei.servlet;

import com.wangtongbei.bean.User;
import com.wangtongbei.service.UserService;
import com.wangtongbei.service.impl.UserServiceImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @author wangtongbei
 * @create 2025-09-03 9:14
 * @desc
 */
@WebServlet(name = "UserServlet", value = "/UserServlet")
public class UserServlet extends BaseServlet {
    private UserService userService = new UserServiceImpl();

    private String loginUI(HttpServletRequest request, HttpServletResponse response) {
        return "/login.jsp";
    }

    private String login(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userService.login(username, password);

        if (user != null) {
            request.getSession().setAttribute("loginUser", user);
            // 1. セッションからログイン前に保存したリダイレクト先を取得
            String redirectURL = (String) request.getSession().getAttribute("redirectAfterLogin");

            // 2. リダイレクト先があれば、セッションから削除し、その場所へリダイレクト
            if (redirectURL != null) {
                request.getSession().removeAttribute("redirectAfterLogin");
                response.sendRedirect(redirectURL);
                return null; // 已经重定向，不再继续转发JSP
            }

            // 3. デフォルトは全商品の一覧ページへ遷移
            return "/ProductServlet?methodName=queryAllProducts";
        } else {
            request.setAttribute("msg", "ユーザー名またはパスワードが間違っています");
            return "/login.jsp";
        }
    }
}
