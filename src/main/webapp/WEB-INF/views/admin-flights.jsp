<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<c:choose>
	<c:when test="${not empty upcomingRows}">
		<c:set var="defaultTab" value="upcoming" />
	</c:when>
	<c:when test="${not empty completedRows}">
		<c:set var="defaultTab" value="completed" />
	</c:when>
	<c:otherwise>
		<c:set var="defaultTab" value="upcoming" />
	</c:otherwise>
</c:choose>

<!doctype html>
<html>
<head>
<meta charset="utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1" />
<title>Flight Reservation | Admin - Flight Report</title>

<link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>" />
<link rel="stylesheet"
	href="<c:url value='/resources/css/admin-flights.css'/>" />
<script defer src="<c:url value='/resources/js/admin-flights.js'/>"></script>

</head>

<body class="app-shell">

	<jsp:include page="components/navbar.jsp" />

	<main class="app-main wrap">
		<section class="card">
			<div class="card-head"
				style="display: flex; justify-content: space-between; align-items: center; gap: 12px; flex-wrap: wrap;">
				<span>Admin — Flight Report</span>

				<div
					style="display: flex; gap: 10px; align-items: center; flex-wrap: wrap;">
					<div class="tabs" role="tablist" aria-label="Flight report tabs"
						data-default-tab="<c:out value='${defaultTab}'/>">
						<button type="button" id="tab-upcoming" class="tab-btn" role="tab"
							aria-controls="panel-upcoming" aria-selected="false"
							data-tab="upcoming"
							<c:if test="${empty upcomingRows}">disabled</c:if>>
							Upcoming</button>

						<button type="button" id="tab-completed" class="tab-btn"
							role="tab" aria-controls="panel-completed" aria-selected="false"
							data-tab="completed"
							<c:if test="${empty completedRows}">disabled</c:if>>
							Completed</button>
					</div>

					<a class="btn tiny outline" href="<c:url value='/admin'/>">Back</a>
				</div>
			</div>

			<div class="card-body table-wrap">

				<c:if test="${empty upcomingRows and empty completedRows}">
					<div class="muted">No data found.</div>
				</c:if>

				<!-- UPCOMING -->
				<div id="panel-upcoming" role="tabpanel"
					aria-labelledby="tab-upcoming" hidden>
					<c:if test="${empty upcomingRows}">
						<div class="muted">No upcoming journeys found.</div>
					</c:if>

					<c:if test="${not empty upcomingRows}">
						<h3 style="margin: 0 0 10px 0;">Upcoming Journeys</h3>

						<table class="table" aria-label="Upcoming flights report">
							<thead>
								<tr>
									<th>Flight #</th>
									<th>Journey Date</th>
									<th>Total Passengers</th>
									<th>Total Bookings</th>
									<th>Total Revenue</th>
									<th>Days Until Journey</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="r" items="${upcomingRows}">
									<tr>
										<td class="mono"><strong><c:out
													value="${r.flightNumber}" /></strong></td>
										<td class="mono"><fmt:formatDate value="${r.journeyDate}"
												pattern="yyyy-MM-dd" /></td>
										<td><c:out value="${r.totalPassengers}" /></td>
										<td><c:out value="${r.totalBookings}" /></td>
										<td><strong>₹<fmt:formatNumber
													value="${r.totalRevenue}" minFractionDigits="2"
													maxFractionDigits="2" /></strong></td>
										<td><c:out value="${r.daysUntilJourney}" /></td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</c:if>
				</div>

				<!-- COMPLETED (no Days Until Journey) -->
				<div id="panel-completed" role="tabpanel"
					aria-labelledby="tab-completed" hidden>
					<c:if test="${empty completedRows}">
						<div class="muted">No completed journeys found.</div>
					</c:if>

					<c:if test="${not empty completedRows}">
						<h3 style="margin: 0 0 10px 0;">Completed Journeys</h3>

						<table class="table" aria-label="Completed flights report">
							<thead>
								<tr>
									<th>Flight #</th>
									<th>Journey Date</th>
									<th>Total Passengers</th>
									<th>Total Bookings</th>
									<th>Total Revenue</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="r" items="${completedRows}">
									<tr>
										<td class="mono"><strong><c:out
													value="${r.flightNumber}" /></strong></td>
										<td class="mono"><fmt:formatDate value="${r.journeyDate}"
												pattern="yyyy-MM-dd" /></td>
										<td><c:out value="${r.totalPassengers}" /></td>
										<td><c:out value="${r.totalBookings}" /></td>
										<td><strong>₹<fmt:formatNumber
													value="${r.totalRevenue}" minFractionDigits="2"
													maxFractionDigits="2" /></strong></td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</c:if>
				</div>

				<p class="muted" style="margin-top: 10px;">Totals exclude
					CANCELLED bookings.</p>

			</div>
		</section>
	</main>

	<jsp:include page="components/footer.jsp" />


</body>
</html>