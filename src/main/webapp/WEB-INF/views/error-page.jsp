<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
<title>Error</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f4f6f8;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

.error-box {
	background: white;
	padding: 30px 40px;
	border-radius: 8px;
	text-align: center;
	box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
	width: 350px;
}

h2 {
	color: #d9534f;
	margin-bottom: 15px;
}

p {
	color: #555;
	margin-bottom: 20px;
}

a {
	text-decoration: none;
	background-color: #5b57d9;
	color: white;
	padding: 10px 18px;
	border-radius: 4px;
	font-size: 14px;
}

a:hover {
	background-color: #4f46e5;
}
</style>
</head>

<body>

<div class="error-box">
    <h2>Oops! Something went wrong</h2>

    <p>${errorMessage}</p>

    <a href="${pageContext.request.contextPath}/">Go Home</a>
</div>

</body>
</html>