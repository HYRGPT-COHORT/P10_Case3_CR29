<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="requestUri" value="${pageContext.request.requestURI}" />

<header class="nav">
  <div class="nav-left">
    <span class="brand">✈ Flight Reservation</span>
    

    <c:if test="${not empty sessionScope.LOGGED_IN_USER and sessionScope.LOGGED_IN_USER.role eq 'ADMIN'}">
      <a class="nav-link ${fn:contains(requestUri, '/admin') ? 'active' : ''}" href="<c:url value='/admin'/>">Admin</a>
    </c:if>

    <c:if test="${not empty sessionScope.LOGGED_IN_USER and sessionScope.LOGGED_IN_USER.role ne 'ADMIN'}">
    <a class="nav-link ${fn:endsWith(requestUri, '/') or fn:contains(requestUri, '/home') ? 'active' : ''}" href="<c:url value='/'/>">Home</a>
      <a class="nav-link ${fn:contains(requestUri, '/my') ? 'active' : ''}" href="<c:url value='/my'/>">My Bookings</a>
    </c:if>
  </div>

  <div class="nav-right">
    <c:choose>
      <c:when test="${not empty sessionScope.LOGGED_IN_USER}">
        <span class="user-chip">
          <span class="user-chip-icon" aria-hidden="true">👤</span>
          <span class="user-chip-name">
            <c:out value="${fn:substringBefore(sessionScope.LOGGED_IN_USER.email,'@')}"/>
          </span>
        </span>
        <a class="nav-link" href="<c:url value='/logout'/>">Logout</a>
      </c:when>
      <c:otherwise>
        <a class="nav-link ${fn:contains(requestUri, '/login') ? 'active' : ''}" href="<c:url value='/login'/>">Login</a>
        <a class="nav-link ${fn:contains(requestUri, '/signup') ? 'active' : ''}" href="<c:url value='/signup'/>">Sign Up</a>
      </c:otherwise>
    </c:choose>
  </div>
</header>