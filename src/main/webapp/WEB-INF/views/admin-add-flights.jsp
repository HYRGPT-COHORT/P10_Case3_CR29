
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!doctype html>
<html>
<head>
<meta charset="utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1" />
<title>Flight Reservation | Admin - Add Flight</title>
<link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>" />
</head>
<body class="app-shell">

	<jsp:include page="components/navbar.jsp" />

	<main class="app-main wrap">
		<section class="card" style="max-width: 760px; margin: 0 auto;">
			<div class="card-head"
				style="display: flex; justify-content: space-between; align-items: center;">
				<span>Admin — Add Flight</span>
				<div style="display: flex; gap: 8px;">
					<a class="btn tiny outline" href="<c:url value='/admin'/>">Back</a>
					<a class="btn tiny outline" href="<c:url value='/admin/flights'/>">View
						Flights</a>
				</div>
			</div>

			<div class="card-body">
				<form:form method="post"
					action="${pageContext.request.contextPath}/admin/flights/add"
					modelAttribute="form">

					<div class="form-row">
						<label>Flight Number *</label>
						<form:input path="flightNumber" maxlength="50" placeholder="AI304" />
						<div class="err">
							<form:errors path="flightNumber" />
						</div>
					</div>

					<div class="form-grid-2">
						<div class="form-row">
							<label>Source *</label>
							<form:input path="source" maxlength="50" placeholder="Bangalore" />
							<div class="err">
								<form:errors path="source" />
							</div>
						</div>
						<div class="form-row">
							<label>Destination *</label>
							<form:input path="destination" maxlength="50"
								placeholder="Hyderabad" />
							<div class="err">
								<form:errors path="destination" />
							</div>
						</div>
						<div class="err">
							<form:errors path="sourceAndDestinationDifferent"
								cssClass="fieldError" />
						</div>
					</div>

					<div class="form-grid-2">
						<div class="form-row">
							<label>Departure Time *</label>
							<form:input path="departureTime" maxlength="50"
								placeholder="HH:mm" />
							<div class="err">
								<form:errors path="departureTime" />
							</div>
						</div>
						<div class="form-row">
							<label>Arrival Time *</label>
							<form:input path="arrivalTime" maxlength="50" placeholder="HH:mm" />
							<div class="err">
								<form:errors path="arrivalTime" />
							</div>
						</div>
					</div>

					<div class="form-grid-2">
						<div class="form-row">
							<label>Capacity *</label>
							<form:input path="capacity" type="number" min="1"
								placeholder="180" />
							<div class="err">
								<form:errors path="capacity" />
							</div>
						</div>
						<div class="form-row">
							<label>Price per Seat (₹) *</label>
							<form:input path="pricePerSeat" type="number" step="0.01" min="1"
								placeholder="5600" />
							<div class="err">
								<form:errors path="pricePerSeat" />
							</div>
						</div>
					</div>

					<div style="display: flex; gap: 10px; margin-top: 12px;">
						<button class="btn" type="submit">Save Flight</button>
						<a class="btn outline" href="<c:url value='/admin'/>">Cancel</a>
					</div>
				</form:form>

				<c:if test="${not empty error}">
					<div class="err" style="margin-top: 10px;">
						<c:out value="${error}" />
					</div>
				</c:if>
			</div>
		</section>
	</main>

	<jsp:include page="components/footer.jsp" />

</body>
</html>
