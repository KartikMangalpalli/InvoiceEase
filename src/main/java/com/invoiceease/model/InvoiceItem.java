package com.invoiceease.model;
import jakarta.persistence.*;import java.math.BigDecimal;
@Entity @Table(name="invoice_items")
public class InvoiceItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="invoice_id") private Invoice invoice;
 @Column(nullable=false,length=250) private String description;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal quantity;
 @Column(name="unit_price",nullable=false,precision=12,scale=2) private BigDecimal unitPrice;
 @Column(name="line_total",nullable=false,precision=12,scale=2) private BigDecimal lineTotal;
 public Long getId(){return id;} public Invoice getInvoice(){return invoice;} public void setInvoice(Invoice v){invoice=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public BigDecimal getQuantity(){return quantity;} public void setQuantity(BigDecimal v){quantity=v;} public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;} public BigDecimal getLineTotal(){return lineTotal;} public void setLineTotal(BigDecimal v){lineTotal=v;}
}