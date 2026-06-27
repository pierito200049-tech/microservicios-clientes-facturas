package com.idat.facturas;
import org.springframework.boot.SpringApplication; import org.springframework.boot.autoconfigure.SpringBootApplication; import org.springframework.cloud.openfeign.EnableFeignClients;
@EnableFeignClients @SpringBootApplication public class FacturaServiceApplication { public static void main(String[] args){ SpringApplication.run(FacturaServiceApplication.class,args); } }
