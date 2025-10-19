package com.wangtongbei.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * @author wangtongbei
 * @create 2025-09-03 9:12
 * @desc
 */
@WebServlet(name = "BaseServlet", value = "/BaseServlet")
public class BaseServlet extends HttpServlet {
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");

        // ブラウザの意図を判定
        String methodName = request.getParameter("methodName");

        // ログイン制御：login と loginUI のみ許可、それ以外はログイン必須
        if (!"login".equals(methodName) && !"loginUI".equals(methodName)) {
            Object loginUser = request.getSession().getAttribute("loginUser");
            if (loginUser == null) {
                // 未ログインの場合、元のリクエストURIとクエリ文字列をセッションに保存
                String originalURL = request.getRequestURI() + (request.getQueryString() == null ? "" : "?" + request.getQueryString());
                request.getSession().setAttribute("redirectAfterLogin", originalURL);

                // ログインページへリダイレクト
                response.sendRedirect(request.getContextPath() + "/UserServlet?methodName=loginUI");
                return;
            }
        }

        // 動的リフレクションによるメソッド呼び出し
        Class<?> aClass = this.getClass();
        String jspPath = null;
        try {
            Method method = aClass.getDeclaredMethod(methodName, HttpServletRequest.class, HttpServletResponse.class);
            method.setAccessible(true);
            jspPath = (String) method.invoke(this, request, response);

            // リクエスト転送
            if (jspPath != null) {
                request.getRequestDispatcher(jspPath).forward(request, response);
            }
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
            throw new ServletException("メソッド実行失敗: " + methodName, e);
        }
    }
}
