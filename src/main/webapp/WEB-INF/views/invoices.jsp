<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Invoices · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body>
            <%@ include file="nav.jsp" %>
            <main>
                <div class="page-head">
                    <div>
                        <p class="eyebrow">BILLING</p>
                            <h1>Invoices</h1>
                                <p class="muted">Create and manage invoices.</p>
                                </div>
                                <a class="button" href="<c:url value='/invoices/new'/>">+ New invoice</a>
                                </div>
                                <%@ include file="invoice-table.jsp" %>
                            </main>
                        </body>
                    </html>
