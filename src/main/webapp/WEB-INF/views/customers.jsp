<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Customers · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body>
            <%@ include file="nav.jsp" %>
            <main>
                <div class="page-head">
                    <div>
                        <p class="eyebrow">DIRECTORY</p>
                            <h1>Customers</h1>
                                <p class="muted">Manage your customer records.</p>
                                </div>
                            </div>
                            <div class="columns">
                                <form class="panel" method="post" action="<c:url value='/customers/save'/>">
                                    <h2>Add customer</h2>
                                        <label>Name</label>
                                            <input name="name" required>
                                            <label>Email</label>
                                                <input type="email" name="email">
                                                <label>Phone</label>
                                                    <input name="phone">
                                                    <label>Address</label>
                                                        <textarea name="address">
                                                        </textarea>
                                                        <button>Save customer</button>
                                                        </form>
                                                        <div class="panel">
                                                            <h2>Customer list</h2>
                                                                <div class="table-wrap">
                                                                    <table>
                                                                        <thead>
                                                                            <tr>
                                                                                <th>Name</th>
                                                                                    <th>Email</th>
                                                                                        <th>Phone</th>
                                                                                            <th>
                                                                                            </th>
                                                                                        </tr>
                                                                                    </thead>
                                                                                    <tbody>
                                                                                        <c:forEach items="${customers}" var="c">
                                                                                            <tr>
                                                                                                <td>
                                                                                                    <c:out value="${c.name}"/>
                                                                                                </td>
                                                                                                <td>
                                                                                                    <c:out value="${c.email}"/>
                                                                                                </td>
                                                                                                <td>
                                                                                                    <c:out value="${c.phone}"/>
                                                                                                </td>
                                                                                                <td>
                                                                                                    <form method="post" action="<c:url value='/customers/delete/${c.id}'/>" onsubmit="return confirm('Delete this customer?')">
                                                                                                        <button class="link-button" type="submit">Delete</button>
                                                                                                        </form>
                                                                                                    </td>
                                                                                                </tr>
                                                                                            </c:forEach>
                                                                                        </tbody>
                                                                                    </table>
                                                                                </div>
                                                                            </div>
                                                                        </div>
                                                                    </main>
                                                                </body>
                                                            </html>
