<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Payments · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body>
            <%@ include file="nav.jsp" %>
            <main>
                <div class="page-head">
                    <div>
                        <p class="eyebrow">COLLECTIONS</p>
                            <h1>Payments</h1>
                                <p class="muted">Record full or partial payments.</p>
                                </div>
                            </div>
                            <c:if test="${not empty error}">
                                <p class="error">
                                    <c:out value="${error}"/>
                                </p>
                            </c:if>
                            <div class="panel table-wrap">
                                <table>
                                    <thead>
                                        <tr>
                                            <th>Invoice</th>
                                                <th>Customer</th>
                                                    <th>Total</th>
                                                        <th>Paid</th>
                                                            <th>Balance</th>
                                                                <th>Status</th>
                                                                    <th>Record payment</th>
                                                                    </tr>
                                                                </thead>
                                                                <tbody>
                                                                    <c:forEach items="${invoices}" var="i">
                                                                        <tr>
                                                                            <td>
                                                                                <c:out value="${i.invoiceNumber}"/>
                                                                            </td>
                                                                            <td>
                                                                                <c:out value="${i.customer.name}"/>
                                                                            </td>
                                                                            <td>₹ <c:out value="${i.total}"/>
                                                                        </td>
                                                                        <td>₹ <c:out value="${i.paidAmount}"/>
                                                                    </td>
                                                                    <td>₹ <c:out value="${i.balance}"/>
                                                                </td>
                                                                <td>
                                                                    <c:out value="${i.status}"/>
                                                                </td>
                                                                <td>
                                                                    <c:if test="${i.balance gt 0}">
                                                                        <form class="payment-form" method="post" action="<c:url value='/payments/add'/>">
                                                                            <input type="hidden" name="invoiceId" value="<c:out value='${i.id}'/>">
                                                                            <input name="amount" type="number" min="0.01" max="<c:out value='${i.balance}'/>" step="0.01" placeholder="Amount" required>
                                                                            <select name="method">
                                                                                <option>Cash</option>
                                                                                    <option>UPI</option>
                                                                                        <option>Bank Transfer</option>
                                                                                            <option>Card</option>
                                                                                                <option>Other</option>
                                                                                                </select>
                                                                                                <input name="paymentDate" type="date">
                                                                                                <input name="reference" placeholder="Reference">
                                                                                                <button>Save</button>
                                                                                                </form>
                                                                                            </c:if>
                                                                                        </td>
                                                                                    </tr>
                                                                                </c:forEach>
                                                                            </tbody>
                                                                        </table>
                                                                    </div>
                                                                </main>
                                                            </body>
                                                        </html>
