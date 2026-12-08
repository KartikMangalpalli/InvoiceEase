package com.invoiceease.model;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.LocalDate;import java.util.*;
@Entity @Table(name="invoices")
public class Invoice {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
 @ManyToOne(optional=false) @JoinColumn(name="customer_id") private Customer customer;
 @Column(name="invoice_number",nullable=false,length=40) private String invoiceNumber;
 @Column(name="issue_date",nullable=false) private LocalDate issueDate;
 @Column(name="due_date") private LocalDate dueDate;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal subtotal=BigDecimal.ZERO;
 @Column(name="gst_percent",nullable=false,precision=5,scale=2) private BigDecimal gstPercent=BigDecimal.ZERO;
 @Column(name="gst_amount",nullable=false,precision=12,scale=2) private BigDecimal gstAmount=BigDecimal.ZERO;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal total=BigDecimal.ZERO;
 @Column(nullable=false,length=20) private String status="UNPAID";
 @Column(length=1000) private String notes;
 @OneToMany(mappedBy="invoice",cascade=CascadeType.ALL,orphanRemoval=true) private List<InvoiceItem> items=new ArrayList<>();
 @OneToMany(mappedBy="invoice",cascade=CascadeType.ALL,orphanRemoval=true) private List<Payment> payments=new ArrayList<>();
 public Long getId(){return id;} public User getUser(){return user;} public void setUser(User v){user=v;} public Customer getCustomer(){return customer;} public void setCustomer(Customer v){customer=v;}
 public String getInvoiceNumber(){return invoiceNumber;} public void setInvoiceNumber(String v){invoiceNumber=v;} public LocalDate getIssueDate(){return issueDate;} public void setIssueDate(LocalDate v){issueDate=v;} public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate v){dueDate=v;}
 public BigDecimal getSubtotal(){return subtotal;} public void setSubtotal(BigDecimal v){subtotal=v;} public BigDecimal getGstPercent(){return gstPercent;} public void setGstPercent(BigDecimal v){gstPercent=v;} public BigDecimal getGstAmount(){return gstAmount;} public void setGstAmount(BigDecimal v){gstAmount=v;} public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal v){total=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;} public String getNotes(){return notes;} public void setNotes(String v){notes=v;} public List<InvoiceItem> getItems(){return items;} public List<Payment> getPayments(){return payments;}
 public BigDecimal getPaidAmount(){return payments.stream().map(Payment::getAmount).reduce(BigDecimal.ZERO,BigDecimal::add);} public BigDecimal getBalance(){return total.subtract(getPaidAmount());}
}