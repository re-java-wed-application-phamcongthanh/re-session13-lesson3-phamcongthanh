package com.example.session13lesson1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        // Cấu hình kết nối MySQL
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/pharmacy_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC");
        dataSource.setUsername("root"); // Cập nhật lại user của bạn
        dataSource.setPassword(""); // Cập nhật lại mật khẩu của bạn

        // Nếu sử dụng PostgreSQL thì bỏ comment đoạn dưới và đóng MySQL:
        // dataSource.setDriverClassName("org.postgresql.Driver");
        // dataSource.setUrl("jdbc:postgresql://localhost:5432/pharmacy_db");
        // dataSource.setUsername("postgres");
        // dataSource.setPassword("postgres");

        return dataSource;
    }

    @Bean
    public LocalSessionFactoryBean sessionFactory() {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource());
        
        // Cấu hình package chứa Entity để tự động tạo bảng
        sessionFactory.setPackagesToScan("com.example.session13lesson1.entity");
        
        Properties properties = new Properties();
        // Thuộc tính quan trọng 1: Khắc phục lỗi "Hibernate Dialect must be explicitly set"
        properties.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        // Cho PostgreSQL:
        // properties.put("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect");

        // Thuộc tính quan trọng 2: Tự động tạo bảng dựa trên class Entity
        properties.put("hibernate.hbm2ddl.auto", "update");
        
        // Log SQL
        properties.put("hibernate.show_sql", "true");
        properties.put("hibernate.format_sql", "true");
        
        sessionFactory.setHibernateProperties(properties);
        
        return sessionFactory;
    }

    @Bean
    public HibernateTransactionManager transactionManager() {
        HibernateTransactionManager transactionManager = new HibernateTransactionManager();
        transactionManager.setSessionFactory(sessionFactory().getObject());
        return transactionManager;
    }
}
