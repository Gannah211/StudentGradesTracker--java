<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Grades Tracker</title>
    <style>
        body { font-family: sans-serif; max-width: 600px; margin: 40px auto; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 10px 14px; border: 1px solid #ddd; text-align: left; }
        th { background: #f4f4f4; }
        input { padding: 8px; margin-right: 8px; }
        button { padding: 8px 16px; cursor: pointer; }
        .empty { color: #888; margin-top: 16px; }
    </style>
</head>
<body>

    <h2>Student Grades</h2>

    <%-- Form to add a student --%>
    <form action="${pageContext.request.contextPath}/students" method="post">
        <input type="hidden" name="action" value="add"/>
        <input type="text"   name="name"  placeholder="Student name"  required/>
        <input type="number" name="grade" placeholder="Grade" min="0" max="100" required/>
        <button type="submit">Add</button>
    </form>

    <%-- Students table --%>
    <c:choose>
        <c:when test="${empty students}">
            <p class="empty">No students yet. Add one above.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Grade</th>
                    <th>Action</th>
                </tr>
                <c:forEach items="${students}" var="s">
                    <tr>
                        <td>${s.id}</td>
                        <td>${s.name}</td>
                        <td>${s.grade}</td>
                        <td><form action="${pageContext.request.contextPath}/students" method="post">
                                    <input type="hidden" name="student_id" value="${s.id}"/>
                                    <input type="hidden" name="action" value="delete"/>
                                    <button type="submit">Delete</button>
                                </form></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>

</body>
</html>