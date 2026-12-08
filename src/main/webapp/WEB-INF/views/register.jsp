<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Register · InvoiceEase</title>
            <link rel="stylesheet" href="<c:url value='/assets/style.css'/>">
        </head>
        <body class="auth">
            <form class="panel auth-panel" method="post" action="<c:url value='/register'/>">
                <div class="brand">Invoice<span>Ease</span>
                </div>
                <h1>Create your workspace</h1>
                    <c:if test="${not empty error}">
                        <p class="error">
                            <c:out value="${error}"/>
                        </p>
                    </c:if>
                    <label>Your name / business</label>
                        <input name="name" required>
                        <label>Email</label>
                            <input type="email" name="email" required>
                            <label>Password (8+ characters)</label>
                                <input type="password" name="password" minlength="8" required>
                                <button>Create account</button>
                                    <p class="muted center">Already registered? <a href="<c:url value='/login'/>">Sign in</a>
                                    </p>
                                </form>
                            </body>
                        </html>
