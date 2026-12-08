<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Login · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body class="auth">
            <form class="panel auth-panel" method="post" action="<c:url value='/login'/>">
                <div class="brand">Invoice<span>Ease</span>
                </div>
                <h1>Welcome back</h1>
                    <p class="muted">Sign in to manage your invoices.</p>
                        <c:if test="${not empty error}">
                            <p class="error">
                                <c:out value="${error}"/>
                            </p>
                        </c:if>
                        <label>Email</label>
                            <input type="email" name="email" required>
                            <label>Password</label>
                                <input type="password" name="password" required>
                                <button>Sign in</button>
                                    <p class="muted center">New here? <a href="<c:url value='/register'/>">Create an account</a>
                                    </p>
                                </form>
                            </body>
                        </html>
