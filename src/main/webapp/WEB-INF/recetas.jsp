<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%> <%@ page import="java.util.*, java.text.*" %> <%@ taglib
prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Listado de recetas</title>
  </head>
  <body>
    <h1>${titulo}</h1>

    <ul>
      <c:forEach var="receta" items="${recetas}">
        <li>${receta}</li>
      </c:forEach>
    </ul>
  </body>
</html>
