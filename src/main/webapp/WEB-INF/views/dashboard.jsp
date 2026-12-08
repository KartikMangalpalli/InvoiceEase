<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Dashboard · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body>
            <%@ include file="nav.jsp" %>
            <main>
                <div class="page-head">
                    <div>
                        <p class="eyebrow">OVERVIEW</p>
                            <h1>Hello, <c:out value="${user.name}"/>
                        </h1>
                        <p class="muted">Your business at a glance.</p>
                        </div>
                        <a class="button" href="<c:url value='/invoices/new'/>">+ New invoice</a>
                        </div>
                        <section class="stats">
                            <div class="stat">
                                <span>Customers</span>
                                    <strong>
                                        <c:out value="${customerCount}"/>
                                    </strong>
                                </div>
                                <div class="stat">
                                    <span>Invoices</span>
                                        <strong>
                                            <c:out value="${invoiceCount}"/>
                                        </strong>
                                    </div>
                                    <div class="stat">
                                        <span>Outstanding</span>
                                            <strong>₹ <c:out value="${outstanding}"/>
                                        </strong>
                                    </div>
                                </section>
                                <h2>Recent invoices</h2>
                                    <%@ include file="invoice-table.jsp" %>
                                </main>
                            </body>
                        </html>
