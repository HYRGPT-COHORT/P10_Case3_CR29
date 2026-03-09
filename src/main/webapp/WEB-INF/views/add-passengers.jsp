
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<title>Add Passenger</title>
<link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>" />
<link rel="stylesheet"
	href="<c:url value='/resources/css/add-passengers.css'/>" />
</head>

<body class="app-shell">
	<jsp:include page="components/navbar.jsp" />

	<main class="app-main">
		<div class="container">
			<div class="grid">

				<div class="card">
					<h2>Add Passenger</h2>

					<div class="info">
						<div
							style="display: flex; gap: 10px; flex-wrap: wrap; align-items: center;">
							<!-- <span class="pill">Booking ID: <c:out value="${booking.bookingId}"/></span> -->
							<span class="pill">Journey Date: <c:out
									value="${booking.journeyDate}" /></span> <span class="pill">Seats:
								<c:out value="${booking.seats}" />
							</span> <span class="pill">Added: <c:out value="${addedCount}" /></span>
							<span class="pill">Remaining: <c:out
									value="${remainingCount}" /></span>
						</div>
						<div class="muted" style="margin-top: 8px;">
							Enter passenger <strong><c:out value="${addedCount + 1}" /></strong>
							of <strong><c:out value="${booking.seats}" /></strong>.
						</div>
					</div>

					<c:if test="${not empty error}">
						<div class="error">
							<c:out value="${error}" />
						</div>
					</c:if>

					<!-- Keep your existing modelAttribute name: passengerRequest -->
					<form:form method="post" modelAttribute="passengerRequest"
						action="${pageContext.request.contextPath}/passenger/add">

						<input type="hidden" name="bookingId" value="${booking.bookingId}" />

						<form:errors path="*" cssClass="error" />

						<!-- One passenger at a time: bind directly to PassengerDto -->
						<div class="row">
							<div>
								<label for="pname">Passenger Name *</label> <input id="pname"
									name="passengerName" type="text" value="${param.passengerName}"
									placeholder="Enter full name" required />
							</div>

							<div>
								<label for="gender">Gender *</label> <select id="gender"
									name="gender" required>
									<option value="">Select</option>
									<option value="Male"
										<c:if test="${param.gender == 'Male'}">selected</c:if>>Male</option>
									<option value="Female"
										<c:if test="${param.gender == 'Female'}">selected</c:if>>Female</option>
									<option value="Other"
										<c:if test="${param.gender == 'Other'}">selected</c:if>>Other</option>
								</select>
							</div>

							<div>
								<label for="age">Age *</label> <input id="age" name="age"
									type="number" min="1" max="120" value="${param.age}"
									placeholder="Age" required />
							</div>
						</div>

						<div class="actions">
							<button class="btn primary" type="submit">
								<c:choose>
									<c:when test="${remainingCount == 1}">
      									Complete Booking
    								</c:when>
									<c:otherwise>
      									Add Passenger
    								</c:otherwise>
								</c:choose>
							</button>
							<a class="btn secondary"
								href="${pageContext.request.contextPath}/home">Back to
								Dashboard</a>
						</div>

						<div class="muted">You’ll be prompted to add the next
							passenger until all seats are filled.</div>

					</form:form>
				</div>

			</div>
		</div>
	</main>

	<jsp:include page="components/footer.jsp" />
</body>
</html>
