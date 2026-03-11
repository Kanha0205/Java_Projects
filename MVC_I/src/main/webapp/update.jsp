 <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
</head>
<body>

		<div class="container">
			<div class="row">
				<div class="col-5 mx-auto mt-3 p-5 card">
<h2>Update Registration </h2>
<hr>
 <span class="text-success">${msg}</span>
<form action="edit" method="post">
<input type="hidden"  name="id"  value="${st_info.id  }">
<input type="text" name="name" placeholder="Enter yourname " class="form-control"  value="${st_info.name }">
<br>
<input type="text" name="email"  placeholder="Enter youremail" class="form-control"  value="${st_info.email }">	
<br>
<input type="text" name="contact" placeholder="Enter yournumber" class="form-control" value="${st_info.contact }">
<br>
<input type="text" name="age"  placeholder="Enter yourage" class="form-control" value="${st_info.age }">
<br>
<input type="text" name="location"  placeholder="Enter yourloaction" class="form-control" value="${st_info.location }">


<input type="submit" class="btn btn-success">
<input type="reset" class = "btn  btn-primary">
<a href="display" class="btn btn-warning" > Display</a> 

</form>
</div>
</div>
</div>
</body>
</html>