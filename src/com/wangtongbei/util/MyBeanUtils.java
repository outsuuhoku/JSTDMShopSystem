package com.wangtongbei.util;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.converters.DateConverter;

import java.util.Date;
import java.util.Map;

public class MyBeanUtils {

    /**
     * BeanUtilsを強化し、日付変換機能を持たせる
     *
     * @param bean JavaBeanエンティティクラスのオブジェクト
     * @param map  ページフォームデータのマップ
     */
    public static void populate(Object bean, Map<String, String[]> map) {
        // 日付変換オブジェクトを作成
        DateConverter dateConverter = new DateConverter();
        // 変換フォーマットを設定
        dateConverter.setPattern("yyyy-MM-dd");
        // 変換器を登録
        ConvertUtils.register(dateConverter, Date.class);
        // データを封装
        try {
            BeanUtils.populate(bean, map);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * ページフォームデータを指定クラス型のオブジェクトに封装し、そのオブジェクトを返す
     *
     * @param <T>
     * @param clazz
     * @param map
     * @return
     */
    public static <T> T populate(Class<T> clazz, Map<String, String[]> map) {
        // 日付変換オブジェクトを作成
        DateConverter dateConverter = new DateConverter();
        // 変換フォーマットを設定
        dateConverter.setPattern("yyyy-MM-dd");
        // 変換器を登録
        ConvertUtils.register(dateConverter, Date.class);
        try {
            // リフレクションを利用してエンティティオブジェクトを生成
            T t = clazz.newInstance();
            // データを封装
            BeanUtils.populate(t, map);
            return t;
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
