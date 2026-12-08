package com.invoiceease.config;
import org.springframework.context.annotation.*;
@Configuration @ComponentScan({"com.invoiceease.service","com.invoiceease.dao"}) @Import({JpaConfig.class,SecurityConfig.class})
public class RootConfig {}