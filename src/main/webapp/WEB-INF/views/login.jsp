
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
  <title>Login</title>
  <link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>
  <link rel="stylesheet" href="<c:url value='/resources/css/login.css'/>"/>

</head>

<body class="app-shell">
<jsp:include page="components/navbar.jsp" />

<main class="app-main">
<div class="card">
  <h2 class="title">Login</h2>


  <%-- For validation errors --%>
  <form:form method="post"
             action="${pageContext.request.contextPath}/login"
             modelAttribute="loginRequest">

 <!--   <form:errors path="*" cssClass="msg err"/>  --> 
 <c:if test="${not empty error}">
      <div class="errorBox">${error}</div>
    </c:if>

    <div class="field">
      <label>Email</label>
      <form:input path="email" placeholder="you@example.com"/>
      <form:errors path="email" cssClass="fieldErr"/>
    </div>

    <div class="field">
      <label>Password</label>
      <form:password path="password" placeholder="••••••••"/>
      <form:errors path="password" cssClass="fieldErr"/>
    </div>

    <button class="btn" type="submit">Sign in</button>
  </form:form>

  <p style="margin-top:12px;">
    Don’t have an account? <a href="${pageContext.request.contextPath}/signup">Sign up</a>
  </p>
</div>
</main>

<jsp:include page="components/footer.jsp" />
</body>
</html>
