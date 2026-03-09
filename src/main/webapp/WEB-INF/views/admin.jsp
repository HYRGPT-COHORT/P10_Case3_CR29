<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!doctype html>
<html>
<head>
  <meta charset="utf-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <title>Flight Reservation | Admin Dashboard</title>
	<link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>"/>
  <link rel="stylesheet" href="<c:url value='/resources/css/admin-page.css'/>"/>
</head>

<body class="app-shell">

<jsp:include page="components/navbar.jsp" />

<main class="app-main wrap">

  <div class="admin-hero">
    <div class="admin-hero-top">
      <div>
        <div class="crumbs">Admin / Dashboard</div>
        <div class="title">Admin Dashboard</div>
        <div class="subtitle">Manage flights and review journey performance.</div>
      </div>

      <div>
        <div class="badge">ADMIN ACCESS</div>
      </div>
    </div>

    <c:if test="${not empty param.msg}">
      <div class="ok" style="margin-top:10px;"><c:out value="${param.msg}"/></div>
    </c:if>
  </div>

  <section class="actions-grid">

    <div class="action-tile">
      <div class="action-head">
        <div class="icon-dot">V</div>
        <div>
          <p class="action-title">View Flights</p>
          <div class="action-desc">
            See Upcoming and Completed journeys with passengers, bookings, revenue, and days-to/from journey date.
          </div>
        </div>
      </div>

      <div class="action-foot">
        <a class="btn" href="<c:url value='/admin/flights'/>">Open Report</a>
        <span class="mini">Includes Upcoming + Completed tabs</span>
      </div>
    </div>

    <div class="action-tile">
      <div class="action-head">
        <div class="icon-dot" style="background:rgba(0,124,176,.12);">+</div>
        <div>
          <p class="action-title">Add Flight</p>
          <div class="action-desc">
            Create a new flight (Spring forms validation). Flight number must be unique.
          </div>
        </div>
      </div>

      <div class="action-foot">
        <a class="btn outline" href="<c:url value='/admin/flights/add'/>">Add New Flight</a>
        <span class="mini">Fast entry • Validated fields</span>
      </div>
    </div>

  </section>

</main>

<jsp:include page="components/footer.jsp" />

</body>
</html>
