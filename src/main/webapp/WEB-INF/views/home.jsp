<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!doctype html>

<html>

<head>

  <meta charset="utf-8"/>

  <meta name="viewport" content="width=device-width, initial-scale=1"/>

  <title>Flight Reservation | Home</title>

  <link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>

  <link rel="stylesheet" href="<c:url value='/resources/css/home.css'/>"/>

  <script defer src="<c:url value='/resources/js/home.js'/>"></script>

</head>

<body class="app-shell">

<jsp:include page="components/navbar.jsp" />
<c:if test="${not empty sessionScope.LOGGED_IN_USER and sessionScope.LOGGED_IN_USER.role ne 'ADMIN'}">
            <h2 class="center">My Dashboard</h2>
          </c:if>
<main class="app-main wrap home-main">
<c:if test="${not empty error_top}">
        <div class="danger"><c:out value="${error_top}"/></div>
      </c:if>
  <section class="grid">

    <div class="card">

      <div class="card-head">🔎 Search Flights</div>
      <c:if test="${not empty error}">
        <div class="danger"><c:out value="${error}"/></div>
      </c:if>
      <div class="card-body">

        <form:form id="searchForm" method="post"
                   action="${pageContext.request.contextPath}/home"
                   modelAttribute="searchFlight">

          <label for="from">From</label>

          <form:input path="from" id="from" placeholder="Enter departure city"/>

          <form:errors path="from" cssClass="err"/>

          <label for="to">To</label>

          <form:input path="to" id="to" placeholder="Enter destination city"/>

          <form:errors path="to" cssClass="err"/>

          <div id="clientErr" class="err" style="display:none"></div>

          <button class="btn primary" type="submit">Search Flights</button>

        </form:form>

      </div>

    </div>

    <div class="card">

      <div class="card-head">👤 User Actions</div>

      <div class="card-body">
        <c:choose>
          <c:when test="${not empty sessionScope.LOGGED_IN_USER and sessionScope.LOGGED_IN_USER.role ne 'ADMIN'}">
            <p class="muted">View your bookings and tickets.</p>
            <a class="btn primary full" href="<c:url value='/my'/>">View My Bookings</a>
            <a class="btn outline full" href="<c:url value='/home'/>">Go to Dashboard</a>
          </c:when>
          <c:otherwise>
            <p class="muted">Please login to book flights and access your account.</p>
            <a class="btn primary full" href="<c:url value='/login'/>">Login</a>
            <a class="btn outline full" href="<c:url value='/signup'/>">Sign Up</a>
          </c:otherwise>
        </c:choose>
      </div>

    </div>

  </section>

  <section class="card">

    <div class="card-head">🛫 Available Flights</div>

    <div class="card-body table-wrap">

      <table class="table" aria-label="Available flights">

        <thead>

          <tr>

            <th>Flight</th>

            <th>Route</th>

            <th>Schedule</th>

            <th>Price</th>

            <th class="right">Action</th>

          </tr>

        </thead>

        <tbody>

          <c:if test="${empty flights}">

            <tr><td colspan="5" class="muted">No flights found.</td></tr>

          </c:if>

          <c:forEach var="f" items="${flights}">

            <tr>

              <td class="mono"><strong><c:out value="${f.flightNumber}"/></strong></td>

              <td><c:out value="${f.source}"/> → <c:out value="${f.destination}"/></td>

              <td class="small">

                Dep: <c:out value="${f.departureTime}"/><br/>

                Arr: <c:out value="${f.arrivalTime}"/>

              </td>

              <td><strong>₹<c:out value="${f.pricePerSeat}"/></strong></td>

              <td class="right">

                <a class="btn tiny primary" href="<c:url value='/book/flight/${f.flightId}'/>">Book</a>

              </td>

            </tr>

          </c:forEach>

        </tbody>

      </table>

    </div>

  </section>

</main>

<jsp:include page="components/footer.jsp" />

</body>

</html>
