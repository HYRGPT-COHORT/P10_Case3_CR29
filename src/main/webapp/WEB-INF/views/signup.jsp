 <%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Sign Up</title>
  <link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>
  <link rel="stylesheet" href="<c:url value='/resources/css/login.css'/>"/>
 </head>

<body class="app-shell">
  <jsp:include page="components/navbar.jsp" />

  <main class="app-main">
  <div class="card">
    <h2 class="title">Create Account</h2>

    <c:if test="${not empty error}">
      <div class="errorBox">${error}</div>
    </c:if>

    <form:form method="post"
               modelAttribute="signupRequest"
               action="${pageContext.request.contextPath}/signup">


      <div class="field">
        <label for="email">Email</label>
        <form:input id="email" path="email" type="email" autocomplete="username" />
        <form:errors path="email" cssClass="fieldError" />
      </div>

      <div class="field">
        <label for="password">Password</label>
        <form:password id="password" path="password" autocomplete="new-password" />
        <form:errors path="password" cssClass="fieldError" />
      </div>

      <div class="field">
        <label for="confirmPassword">Confirm Password</label>
        <form:password id="confirmPassword" path="confirmPassword" autocomplete="new-password" />
        <form:errors path="confirmPassword" cssClass="fieldError" />
        <form:errors path="*" cssClass="fieldError" />
      </div>
      
      <div class="field">
  		<label for="role">Role</label>
  		<form:select id="role" path="role">
    	<form:option value="USER">User</form:option>
    	<form:option value="ADMIN">Admin</form:option>
  		</form:select>
  		<form:errors path="role" cssClass="fieldError" />
	  </div>

      <button class="btn" type="submit">Sign Up</button>

      <div class="muted">
        Already have an account?
        <a href="${pageContext.request.contextPath}/login">Login</a>
      </div>
    </form:form>
  </div>
  </main>

  <jsp:include page="components/footer.jsp" />
</body>
</html>
