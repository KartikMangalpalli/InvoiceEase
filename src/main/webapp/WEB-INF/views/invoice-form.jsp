<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>New invoice · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body>
            <%@ include file="nav.jsp" %>
            <main>
                <div class="page-head">
                    <div>
                        <p class="eyebrow">BILLING</p>
                            <h1>Create invoice</h1>
                            </div>
                        </div>
                        <c:if test="${not empty error}">
                            <p class="error">
                                <c:out value="${error}"/>
                            </p>
                        </c:if>
                        <form class="panel" method="post" action="<c:url value='/invoices/save'/>">
                            <label>Customer</label>
                                <select name="customerId" required>
                                    <c:forEach items="${customers}" var="c">
                                        <option value="<c:out value='${c.id}'/>">
                                            <c:out value="${c.name}"/>
                                        </option>
                                    </c:forEach>
                                </select>
                                <h2>Invoice items</h2>
                                    <div id="items">
                                        <div class="item-row">
                                            <input name="description" placeholder="Description" required>
                                            <input name="quantity" type="number" min="0.01" step="0.01" value="1" required>
                                            <input name="unitPrice" type="number" min="0" step="0.01" placeholder="Unit price ₹" required>
                                        </div>
                                    </div>
                                    <button type="button" class="secondary" onclick="addItem()">+ Add item</button>
                                        <div class="form-grid">
                                            <div>
                                                <label>GST (%)</label>
                                                    <input name="gstPercent" type="number" min="0" max="100" step="0.01" value="0">
                                                </div>
                                                <div>
                                                    <label>Due date</label>
                                                        <input name="dueDate" type="date">
                                                    </div>
                                                </div>
                                                <label>Notes</label>
                                                    <textarea name="notes">
                                                    </textarea>
                                                    <button>Create invoice</button>
                                                    </form>
                                                </main>__SCRIPT_BLOCK_0__</body>
                                            </html>
