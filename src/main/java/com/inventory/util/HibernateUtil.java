package com.inventory.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.inventory.entity.Product;

public class HibernateUtil {

    private static SessionFactory factory;

    static {

        try {

            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Product.class)
                    .buildSessionFactory();

        } catch (Throwable ex) {

            System.err.println("SessionFactory creation failed.");
            ex.printStackTrace();
        }
    }

    public static SessionFactory getSessionFactory() {
        return factory;
    }
}