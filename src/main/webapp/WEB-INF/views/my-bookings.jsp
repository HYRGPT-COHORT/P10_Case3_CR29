<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!-- 
<jsp:useBean id="now" class="java.util.Date" />
<fmt:formatDate value="${now}" pattern="yyyy-MM-dd" var="todayStr" />
 -->
<!doctype html>
<html>
<head>
  <meta charset="utf-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>Flight Reservation | My Bookings</title>
  <link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>
</head>

<body class="app-shell">

<jsp:include page="components/navbar.jsp" />

<main class="app-main wrap">

  <section class="card">
    <div class="card-head">📄 My Bookings</div>

    <div class="card-body table-wrap">
      <c:if test="${not empty param.msg}">
        <div class="ok" style="margin-bottom:10px;"><c:out value="${param.msg}"/></div>
      </c:if>

      <table class="table" aria-label="My bookings">
        <thead>
          <tr>
            <th>Booking</th>
            <th>Flight</th>
            <th>Route</th>
            <th>Journey Date</th>
            <th>Seats</th>
            <th>Total</th>
            <th>Status</th>
            <th class="right">Actions</th>
          </tr>
        </thead>

        <tbody>
          <c:if test="${empty bookings}">
            <tr><td colspan="8" class="muted">No bookings found.</td></tr>
          </c:if>

          <c:forEach var="b" items="${bookings}">
			<fmt:formatDate value="${b.journeyDate}" pattern="yyyy-MM-dd" var="journeyStr" />
            <tr>
              <td class="mono"><strong>#<c:out value="${b.bookingId}"/></strong></td>
              <td class="mono"><c:out value="${b.flightNumber}"/></td>
              <td><c:out value="${b.source}"/> → <c:out value="${b.destination}"/></td>
              <td><c:out value="${journeyStr}"/></td>
              <td><c:out value="${b.seats}"/></td>
              <td><strong>₹<c:out value="${b.totalPrice}"/></strong></td>
              <td><c:out value="${b.status}"/></td>

              <td class="right">
                <a class="btn tiny outline" href="<c:url value='/view-tickets?bookingId=${b.bookingId}'/>">
                  View Ticket
                </a>

                <c:choose>
  <c:when test="${b.cancellable}">
    <form method="post" action="<c:url value='/cancel'/>" style="display:inline;">
      <input type="hidden" name="bookingId" value="${b.bookingId}"/>
      <button class="btn tiny danger" type="submit"
              onclick="return confirm('Cancel this booking?');">
        Cancel
      </button>
    </form>
  </c:when>
  <c:otherwise>
    <button class="btn tiny" type="button" disabled>
      Cancel
    </button>
  </c:otherwise>
</c:choose>
              </td>
            </tr>
          </c:forEach>
        </tbody>

      </table>

      <p class="muted" style="margin-top:10px;">
        Cancellation is disabled when the journey date is today.
      </p>
    </div>
  </section>

</main>

<jsp:include page="components/footer.jsp" />

</body>
</html>
