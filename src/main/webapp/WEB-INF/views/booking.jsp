
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Book Flight</title>
  <link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>
  <link rel="stylesheet" href="<c:url value='/resources/css/booking.css'/>"/>
</head>
<body class="app-shell">
<jsp:include page="components/navbar.jsp" />

<main class="app-main">
<div class="wrap">
  <div class="card">
    <h2 style="margin:0 0 12px 0;">Book Flight</h2>

    <div class="banner">
      <strong>Flight Number:</strong> ${flight.flightNumber}
      &nbsp;|&nbsp; ${flight.source} → ${flight.destination}
      &nbsp;|&nbsp; Price/seat: ${flight.pricePerSeat}
    </div>

    <c:if test="${not empty error}">
      <div class="errBox">
        ${error}
        <c:if test="${not empty remainingSeats}">
          <div>Remaining seats: <strong>${remainingSeats}</strong></div>
        </c:if>
      </div>
    </c:if>

    <form:form method="post" modelAttribute="bookingRequest"
               action="${pageContext.request.contextPath}/book/flight/${flight.flightId}">

      <div class="row">
        <div class="field">
          <label>Journey Date *</label>
          <form:input path="journeyDate" type="date"  min="${today}"/>
          <form:errors path="journeyDate" cssClass="err" />
        </div>
		<form:hidden path="flightId" value="${flight.flightId}" />
        <div class="field">
          <label>Number of Passengers *</label>
          <form:input path="passengers" type="number" min="1" max="10"/>
          <div style="font-size:12px;color:#6b7280;margin-top:6px;">Maximum 10 passengers allowed</div>
          <form:errors path="passengers" cssClass="err" />
        </div>
      </div>

      <button class="btn" type="submit">Book Now</button>
      <div style="height:10px;"></div>
      <a class="btn secondary" style="display:block;text-align:center;text-decoration:none;"
         href="${pageContext.request.contextPath}/home">Back to Dashboard</a>
    </form:form>
  </div>
</div>
</main>

<jsp:include page="components/footer.jsp" />
</body>
</html>
