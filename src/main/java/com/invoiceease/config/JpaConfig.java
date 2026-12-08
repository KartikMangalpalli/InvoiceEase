package com.invoiceease.config;
import java.util.Properties;import javax.sql.DataSource;import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Value;import org.springframework.context.annotation.*;import org.springframework.jdbc.datasource.DriverManagerDataSource;import org.springframework.orm.jpa.*;import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;import org.springframework.transaction.PlatformTransactionManager;import org.springframework.transaction.annotation.EnableTransactionManagement;
@Configuration @EnableTransactionManagement @PropertySource("classpath:application.properties")
public class JpaConfig {
 @Value("${db.url}") private String url;@Value("${db.username}") private String username;@Value("${db.password}") private String password;
 @Bean DataSource dataSource(){var d=new DriverManagerDataSource();d.setDriverClassName("com.mysql.cj.jdbc.Driver");d.setUrl(url);d.setUsername(username);d.setPassword(password);return d;}
 @Bean LocalContainerEntityManagerFactoryBean entityManagerFactory(){var f=new LocalContainerEntityManagerFactoryBean();f.setDataSource(dataSource());f.setPackagesToScan("com.invoiceease.model");f.setJpaVendorAdapter(new HibernateJpaVendorAdapter());var p=new Properties();p.setProperty("hibernate.hbm2ddl.auto","validate");p.setProperty("hibernate.show_sql","false");f.setJpaProperties(p);return f;}
 @Bean PlatformTransactionManager transactionManager(EntityManagerFactory emf){return new JpaTransactionManager(emf);}
}