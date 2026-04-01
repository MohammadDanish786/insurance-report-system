<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Report Application</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<style>
.form-label {
	font-weight: bold;
	margin-right: 5px;
}

.filter-row {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 15px;
}

th {
	background-color: #f8f9fa !important;
}
</style>
</head>
<body class="p-4">

	<div class="container">
		<h2 class="mb-4">Report Application</h2>

		<form action="search" method="POST">
			<div class="filter-row mb-3">
				<div>
					<label class="form-label">Plan Name:</label> <select
						name="planName" class="form-select d-inline-block w-auto">
						<option value="">-Select-</option>
						<c:forEach items="${names}" var="p">
							<option value="${p}">${p}</option>
						</c:forEach>
					</select>
				</div>

				<div>
					<label class="form-label">Plan Status:</label> <select
						name="planStatus" class="form-select d-inline-block w-auto">
						<option value="">-Select-</option>
						<c:forEach items="${status}" var="s">
							<option value="${s}">${s}</option>
						</c:forEach>
					</select>
				</div>

				<div>
					<label class="form-label">Gender:</label> <select name="gender"
						class="form-select d-inline-block w-auto">
						<option value="">-Select-</option>
						<option value="Male">Male</option>
						<option value="Female">Female</option>
					</select>
				</div>
			</div>

		<div class="filter-row mb-4">
    <div>
        <label class="form-label">Start Date:</label> 
        <input type="date" name="startDate" class="form-control d-inline-block w-auto">
    </div>

    <div>
        <label class="form-label">End Date:</label> 
        <input type="date" name="endDate" class="form-control d-inline-block w-auto">
    </div>

    <div>
        <button type="submit" class="btn btn-primary px-4">Search</button>
        <a href="/" class="btn btn-secondary px-4 ms-2">Reset</a>
    </div>
</div>
</form>

<hr>

<hr>

<div class="mt-3 mb-4">
    <span>Export: </span> 
    <a href="excel" class="text-decoration-none">Excel</a> | 
    <a href="pdf" class="text-decoration-none">PDF</a>
</div>

<table class="table table-striped table-hover border">
    </table>

		<table class="table table-striped table-hover border">
			<thead>
				<tr>
					<th>S.No</th>
					<th>Holder Name</th>
					<th>Gender</th>
					<th>Plan Name</th>
					<th>Plan Status</th>
					<th>Start Date</th>
					<th>End Date</th>
					<th>Benefit Amt</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${plans}" var="plan" varStatus="index">
					<tr>
						<td>${index.count}</td>
						<td>${plan.citizenName}</td>
						<td>${plan.gender}</td>
						<td>${plan.planName}</td>
						<td>${plan.planStatus}</td>
						<td>${plan.planStartDate}</td>
						<td>${plan.planEndDate}</td>
						<td>${plan.benefitAmt}</td>
					</tr>
				</c:forEach>

				<c:if test="${empty plans}">
					<tr>
						<td colspan="8" class="text-center text-danger py-3">No
							Records Found</td>
					</tr>
				</c:if>
			</tbody>
		</table>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>