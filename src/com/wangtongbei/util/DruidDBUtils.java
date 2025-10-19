package com.wangtongbei.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DruidDBUtils {

    private DruidDBUtils() {
    }

    private static DataSource ds = null;

    static {
        // 設定ファイルのメモリ内オブジェクトを作成
        Properties p = new Properties();
        try {
        // 設定ファイルをメモリに読み込む
            p.load(DruidDBUtils.class.getClassLoader().getResourceAsStream("druid.properties"));
        // データソースを取得
            ds = DruidDataSourceFactory.createDataSource(p);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * データソースを取得する
     *
     * @return Druidによって取得されたデータソース
     */
    public static DataSource getDataSource() {
        return ds;
    }

    /**
     * データベース接続を取得する
     *
     * @return
     */
    public static Connection getConnection() {
        try {
            return ds.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
