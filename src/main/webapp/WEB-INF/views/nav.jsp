<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<header class="topbar">
    <a class="brand" href="<c:url value='/dashboard'/>">Invoice<span>Ease</span>
    </a>
    <nav>
        <a href="<c:url value='/dashboard'/>">Dashboard</a>
            <a href="<c:url value='/customers'/>">Customers</a>
                <a href="<c:url value='/invoices'/>">Invoices</a>
                    <a href="<c:url value='/payments'/>">Payments</a>
                        <a href="<c:url value='/logout'/>">Logout</a>
                        </nav>
                    </header>
