<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="table-wrap">
    <table>
        <thead>
            <tr>
                <th>Invoice</th>
                    <th>Customer</th>
                        <th>Date</th>
                            <th>Total</th>
                                <th>Status</th>
                                    <th>
                                    </th>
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
                                        <td>
                                            <c:out value="${i.issueDate}"/>
                                        </td>
                                        <td>₹ <c:out value="${i.total}"/>
                                    </td>
                                    <td>
                                        <span class="status">
                                            <c:out value="${i.status}"/>
                                        </span>
                                    </td>
                                    <td>
                                        <a href="<c:url value='/invoices/view/${i.id}'/>">View</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty invoices}">
                                    <tr>
                                        <td colspan="6" class="empty">No invoices created yet.</td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>
