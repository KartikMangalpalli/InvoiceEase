package com.invoiceease.model;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.LocalDate;
@Entity @Table(name="payments")
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="invoice_id") private Invoice invoice;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal amount;
 @Column(name="payment_date",nullable=false) private LocalDate paymentDate;
 @Column(nullable=false,length=30) private String method;
 @Column(length=100) private String reference;
 public Long getId(){return id;} public Invoice getInvoice(){return invoice;} public void setInvoice(Invoice v){invoice=v;} public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;} public LocalDate getPaymentDate(){return paymentDate;} public void setPaymentDate(LocalDate v){paymentDate=v;} public String getMethod(){return method;} public void setMethod(String v){method=v;} public String getReference(){return reference;} public void setReference(String v){reference=v;}
}