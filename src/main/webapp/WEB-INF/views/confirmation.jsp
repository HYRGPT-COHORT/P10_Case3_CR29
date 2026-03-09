<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8" />
  <title>Booking Confirmation</title>
  <link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>
  <link rel="stylesheet" href="<c:url value='/resources/css/confirmation.css'/>"/>
</head>

<body class="app-shell">
  <jsp:include page="components/navbar.jsp" />

  <main class="app-main">
  <div class="container">
    <div class="card">
      <h2>Booking Confirmation</h2>

      <c:if test="${not empty error}">
        <div class="error"><c:out value="${error}"/></div>
      </c:if>

      <div class="banner">
        Your booking is confirmed. Please review the details below.
      </div>

      <div class="grid">
        <div class="kv">
          <div class="k">Booking ID</div>
          <div class="v"><c:out value="${booking.bookingId}"/></div>
        </div>
        <div class="kv">
          <div class="k">Status</div>
          <div class="v"><c:out value="${booking.status}"/></div>
        </div>

        <div class="kv">
          <div class="k">Journey Date</div>
          <div class="v">
            <c:out value="${booking.journeyDate}"/>
          </div>
        </div>
        <div class="kv">
          <div class="k">Seats</div>
          <div class="v"><c:out value="${booking.seats}"/></div>
        </div>

        <div class="kv">
          <div class="k">Total Price</div>
          <div class="v">
            <c:choose>
              <c:when test="${not empty booking.totalPrice}">
                <c:out value="${booking.totalPrice}"/>
              </c:when>
              <c:otherwise>
                <c:out value="${totalPrice}"/>
              </c:otherwise>
            </c:choose>
          </div>
        </div>

        <div class="kv">
          <div class="k">Flight Number</div>
          <div class="v">
            <c:choose>
              <c:when test="${not empty flight}">
                <c:out value="${flight.flightNumber}"/>
              </c:when>
              <c:otherwise>
                <c:out value="${booking.flightId}"/>
              </c:otherwise>
            </c:choose>
          </div>
        </div>
      </div>

      <!-- Passenger tickets table (expects model attribute: tickets OR bookingTickets) -->
      <c:set var="ticketsList" value="${not empty tickets ? tickets : bookingTickets}" />
      <c:if test="${not empty ticketsList}">
        <table>
          <thead>
            <tr>
              <th>PNR</th>
              <th>Passenger Name</th>
              <th>Gender</th>
              <th>Age</th>
              <th>Seat No</th>
              <th>Status</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach items="${ticketsList}" var="t">
              <tr>
                <td><c:out value="${t.pnrNo}"/></td>
                <td><c:out value="${t.passengerName}"/></td>
                <td><c:out value="${t.gender}"/></td>
                <td><c:out value="${t.age}"/></td>
                <td><c:out value="${t.seatNo}"/></td>
                <td><c:out value="${t.status}"/></td>
              </tr>
            </c:forEach>
          </tbody>
        </table>
      </c:if>

      <div class="note">
        <strong>Instructions:</strong><br/>
        1) Verify the journey date and passenger details.<br/>
        2) Use the PNR for future reference and support requests.
      </div>

      <div class="actions">
        <a class="btn secondary" href="${pageContext.request.contextPath}/home">Back to Dashboard</a>
        <button class="btn primary" type="button" onclick="window.print()">Print / Save</button>
      </div>
    </div>

  </div>
  </main>

  <jsp:include page="components/footer.jsp" />
</body>
</html>
