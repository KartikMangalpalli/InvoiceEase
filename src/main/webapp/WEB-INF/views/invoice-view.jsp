<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Invoice · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body>
            <%@ include file="nav.jsp" %>
            <main>
                <div class="page-head no-print">
                    <div>
                        <p class="eyebrow">INVOICE DETAILS</p>
                            <h1>
                                <c:out value="${invoice.invoiceNumber}"/>
                            </h1>
                        </div>
                        <button onclick="window.print()">Print / Save PDF</button>
                        </div>
                        <section class="panel invoice-paper">
                            <div class="invoice-brand">
                                <div class="brand">Invoice<span>Ease</span>
                                </div>
                                <span class="status">
                                    <c:out value="${invoice.status}"/>
                                </span>
                            </div>
                            <h2>INVOICE</h2>
                                <p>Bill to: <strong>
                                    <c:out value="${invoice.customer.name}"/>
                                </strong>
                                <br>
                                <c:out value="${invoice.customer.email}"/>
                                <br>
                                <c:out value="${invoice.customer.address}"/>
                            </p>
                            <p>Issued: <c:out value="${invoice.issueDate}"/> · Due: <c:out value="${invoice.dueDate}"/>
                        </p>
                        <table>
                            <thead>
                                <tr>
                                    <th>Description</th>
                                        <th>Qty</th>
                                            <th>Unit price</th>
                                                <th>Amount</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <c:forEach items="${invoice.items}" var="it">
                                                    <tr>
                                                        <td>
                                                            <c:out value="${it.description}"/>
                                                        </td>
                                                        <td>
                                                            <c:out value="${it.quantity}"/>
                                                        </td>
                                                        <td>₹ <c:out value="${it.unitPrice}"/>
                                                    </td>
                                                    <td>₹ <c:out value="${it.lineTotal}"/>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                                <div class="totals">
                                    <p>Subtotal: ₹ <c:out value="${invoice.subtotal}"/>
                                </p>
                                <p>GST (<c:out value="${invoice.gstPercent}"/>%): ₹ <c:out value="${invoice.gstAmount}"/>
                            </p>
                            <h2>Total: ₹ <c:out value="${invoice.total}"/>
                        </h2>
                        <p>Paid: ₹ <c:out value="${invoice.paidAmount}"/>
                    </p>
                    <h2>Balance: ₹ <c:out value="${invoice.balance}"/>
                </h2>
            </div>
            <p>
                <c:out value="${invoice.notes}"/>
            </p>
        </section>
    </main>
</body>
</html>
