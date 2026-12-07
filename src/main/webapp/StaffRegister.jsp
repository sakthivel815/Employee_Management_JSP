<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Register</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.9/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-yEPZ7jP9S0QKiUQ0m3jjsO4ProIW7wvR9gXkI7JOGa2XVsw53Yke2bsdkBbjmmiX" crossorigin="anonymous">
</head>
<body>
<div class="row">
<div class="col-6">
</div>
<div class="col-6">
<form  class="container border border-primary p-3 mt-5 rounded-2" style="width:300px" method="post" action="StaffRegister">
<p class="h4 text-center">Staff Register</p>
<input class="form-control mt-2" type="text" placeholder="Enter your  id" name="id" required>

<input class="form-control mt-2" type="text" placeholder="Enter your name" name="name" required>

<input class="form-control mt-2" type="text" placeholder="Enter your role" name="role" required>

<input class="form-control mt-2" type="text" placeholder="Enter your password" name="password" required>

<input class="form-control mt-2" type="text" placeholder="Enter your Email" name="email" required>

<button class="btn btn-primary text-white w-100 mt-2 btn-outline-success" type="submit">Register</button>
<p class="mt-2 text-center">Do have an Account ?<a class="btn btn-warning" href="Adminlogin.jsp">Sign in</a></p>
</form>
</div>
</div>
</body>
</html>