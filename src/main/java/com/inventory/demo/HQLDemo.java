package com.inventory.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.loader.ProductDataLoader;
import com.inventory.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Run only once to insert sample data
        // ProductDataLoader.loadSampleProducts(session);

        sortPriceAsc(session);
        sortPriceDesc(session);
        sortQuantityDesc(session);

        firstThreeProducts(session);
        nextThreeProducts(session);

        countProducts(session);
        minMaxPrice(session);

        groupByDescription(session);

        filterPriceRange(session,20,100);

        likeStartsWith(session,"D");
        likeContains(session,"Desk");

        session.close();
        factory.close();
    }

    // 1️⃣ Sort by price ASC
    public static void sortPriceAsc(Session session){

        String hql="FROM Product p ORDER BY p.price ASC";

        Query<Product> q=session.createQuery(hql,Product.class);

        List<Product> list=q.list();

        System.out.println("\nProducts sorted by price ASC:");

        for(Product p:list)
            System.out.println(p);
    }

    // 2️⃣ Sort by price DESC
    public static void sortPriceDesc(Session session){

        String hql="FROM Product p ORDER BY p.price DESC";

        Query<Product> q=session.createQuery(hql,Product.class);

        List<Product> list=q.list();

        System.out.println("\nProducts sorted by price DESC:");

        for(Product p:list)
            System.out.println(p);
    }

    // 3️⃣ Sort by quantity
    public static void sortQuantityDesc(Session session){

        String hql="FROM Product p ORDER BY p.quantity DESC";

        Query<Product> q=session.createQuery(hql,Product.class);

        List<Product> list=q.list();

        System.out.println("\nProducts sorted by quantity:");

        for(Product p:list)
            System.out.println(p.getName()+" Quantity="+p.getQuantity());
    }

    // 4️⃣ Pagination - first 3
    public static void firstThreeProducts(Session session){

        String hql="FROM Product";

        Query<Product> q=session.createQuery(hql,Product.class);

        q.setFirstResult(0);
        q.setMaxResults(3);

        List<Product> list=q.list();

        System.out.println("\nFirst 3 products:");

        for(Product p:list)
            System.out.println(p);
    }

    // 5️⃣ Pagination - next 3
    public static void nextThreeProducts(Session session){

        String hql="FROM Product";

        Query<Product> q=session.createQuery(hql,Product.class);

        q.setFirstResult(3);
        q.setMaxResults(3);

        List<Product> list=q.list();

        System.out.println("\nNext 3 products:");

        for(Product p:list)
            System.out.println(p);
    }

    // 6️⃣ COUNT
    public static void countProducts(Session session){

        String hql="SELECT COUNT(p) FROM Product p";

        Query<Long> q=session.createQuery(hql,Long.class);

        Long count=q.uniqueResult();

        System.out.println("\nTotal products = "+count);
    }

    // 7️⃣ MIN / MAX price
    public static void minMaxPrice(Session session){

        String hql="SELECT MIN(p.price), MAX(p.price) FROM Product p";

        Query<Object[]> q=session.createQuery(hql,Object[].class);

        Object[] result=q.uniqueResult();

        System.out.println("\nMinimum price = "+result[0]);
        System.out.println("Maximum price = "+result[1]);
    }

    // 8️⃣ GROUP BY
    public static void groupByDescription(Session session){

        String hql="SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description";

        Query<Object[]> q=session.createQuery(hql,Object[].class);

        List<Object[]> list=q.list();

        System.out.println("\nProducts grouped by category:");

        for(Object[] row:list)
            System.out.println(row[0]+" : "+row[1]);
    }

    // 9️⃣ Price range filtering
    public static void filterPriceRange(Session session,double min,double max){

        String hql="FROM Product p WHERE p.price BETWEEN :min AND :max";

        Query<Product> q=session.createQuery(hql,Product.class);

        q.setParameter("min",min);
        q.setParameter("max",max);

        List<Product> list=q.list();

        System.out.println("\nProducts between "+min+" and "+max);

        for(Product p:list)
            System.out.println(p);
    }

    // 🔟 LIKE starts with
    public static void likeStartsWith(Session session,String prefix){

        String hql="FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> q=session.createQuery(hql,Product.class);

        q.setParameter("pattern",prefix+"%");

        List<Product> list=q.list();

        System.out.println("\nProducts starting with "+prefix);

        for(Product p:list)
            System.out.println(p.getName());
    }

    // LIKE contains
    public static void likeContains(Session session,String text){

        String hql="FROM Product p WHERE p.name LIKE :pattern";

        Query<Product> q=session.createQuery(hql,Product.class);

        q.setParameter("pattern","%"+text+"%");

        List<Product> list=q.list();

        System.out.println("\nProducts containing "+text);

        for(Product p:list)
            System.out.println(p.getName());
    }

}