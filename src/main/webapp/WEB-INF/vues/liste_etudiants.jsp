<%--
  Created by IntelliJ IDEA.
  User: smtg
  Date: 23-07-2026
  Time: 12:48
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Liste des étudiants</title></head>
<body>
<h1>Liste des étudiants</h1>
<a href="etudiants?action=nouveau">Ajouter un étudiant</a>
<table border="1">
  <tr><th>ID</th><th>Nom</th><th>Prénom</th><th>Action</th></tr>
  <c:forEach var="etudiant" items="${etudiants}">
    <tr>
      <td>${etudiant.id}</td>
      <td>${etudiant.nom}</td>
      <td>${etudiant.prenom}</td>
      <td><a href="etudiants?action=supprimer&id=${etudiant.id}">Supprimer</a></td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
