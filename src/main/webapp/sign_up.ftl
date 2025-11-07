<html lang="en">

<head>
    <meta charset="UTF-8">
    <title>SignUp page</title>
    <script src="http://code.jquery.com/jquery-latest.min.js"></script>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</head>

<body>

<#include "sign_up_login_logout.ftl">

<form action="/sign_up" method="post" enctype="multipart/form-data">
    Login:
    <input type="text" name="login" id="login-text" placeholder="type your login here">
    <div class="flex-box" id="ajax-response">
    </div>
    <script>
        $("#login-text").on("input", function () {
            $("#mySubmit").prop('disabled', true)
            $.post("/ajax/sign_up_check", {login : document.getElementById("login-text").value}, function (response) {
                $("#ajax-response").text(response)
                if(response.toString() != "User with this login already exists!" &&
                    response.toString() != "Login too short") {
                    $("#mySubmit").prop('disabled', false);
                }
            });
        })
    </script>
    Password:
    <input type="password" name="password" id = "password-text" placeholder="type your password here">
    <div class="flex-box" id="ajax-password-response">
    </div>
    <script>
        $("#password-text").on("input", function () {
            $("#mySubmit").prop('disabled', true)
            $.post("/ajax/sign_up_check_password", {password : document.getElementById("password-text").value}, function (response) {
                $("#ajax-password-response").text(response)
                if(response.toString() != "Password too short") {
                    $("#mySubmit").prop('disabled', false);
                }
            });
        })
    </script>
    <br>
    Name:
    <input type="text" name="name" placeholder="type your name here">
    <br>
    Lastname:
    <input type="text" name="lastname" placeholder="type your lastname here">
    <br>
    Avatar:
    <input type="file" name="file">
    <br>
    <input type="submit" id="mySubmit" value="signUp">
</form>

</body>

</html>