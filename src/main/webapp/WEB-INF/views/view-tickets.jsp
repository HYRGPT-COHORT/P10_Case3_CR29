<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>View Tickets</title>

<link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>
  <link rel="stylesheet" href="<c:url value='/resources/css/view-tickets.css'/>"/>

</head>

<body>
<jsp:include page="components/navbar.jsp" />


<div class="container">

<h2 class="heading">Your Tickets</h2>

<c:forEach var="t" items="${tickets}" varStatus="status">

<div class="ticket">

<div class="ticket-header">
<h3>Ticket #${status.index + 1}</h3>
<div>Booking ID: ${booking.bookingId}</div>
</div>

<div class="ticket-grid">

<div>
<span class="label">PNR Number:</span><br>
<span class="value">${t.pnrNo}</span>
</div>

<div>
<span class="label">Passenger Name:</span><br>
<span class="value">${t.passengerName}</span>
</div>

<div>
<span class="label">Gender:</span><br>
<span class="value">${t.gender}</span>
</div>

<div>
<span class="label">Age:</span><br>
<span class="value">${t.age}</span>
</div>

<div>
<span class="label">Seat Number:</span><br>
<span class="value">${t.seatNo}</span>
</div>

<div>
<span class="label">Journey Date:</span><br>
<span class="value">${booking.journeyDate}</span>
</div>

</div>


</div>

</c:forEach>

<a class="btn" href="${pageContext.request.contextPath}/home">
Back to Dashboard
</a>
<a class="btn" onclick="window.print()">
Download Tickets
</a>

</div>
 <jsp:include page="components/footer.jsp" />
</body>
</html>