<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Book - Library Management</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #0f0c29, #302b63, #24243e);
            min-height: 100vh;
            color: #fff;
            padding: 30px;
            display: flex;
            justify-content: center;
            align-items: flex-start;
        }
        .container { max-width: 600px; width: 100%; margin-top: 20px; }
        h1 {
            font-size: 2rem;
            margin-bottom: 30px;
            background: linear-gradient(90deg, #43e97b, #38f9d7);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }
        .form-card {
            background: rgba(255,255,255,0.06);
            border: 1px solid rgba(255,255,255,0.1);
            border-radius: 16px;
            padding: 40px;
            backdrop-filter: blur(10px);
        }
        .form-group { margin-bottom: 20px; }
        label {
            display: block;
            margin-bottom: 6px;
            font-weight: 600;
            color: #43e97b;
            font-size: 0.9rem;
        }
        input, select {
            width: 100%;
            padding: 12px 16px;
            border-radius: 8px;
            border: 1px solid rgba(255,255,255,0.15);
            background: rgba(255,255,255,0.08);
            color: #fff;
            font-size: 1rem;
            font-family: inherit;
            transition: border-color 0.3s;
        }
        select option { background: #302b63; color: #fff; }
        input:focus, select:focus {
            outline: none;
            border-color: #43e97b;
            box-shadow: 0 0 0 3px rgba(67, 233, 123, 0.2);
        }
        .error-text { color: #ff4757; font-size: 0.85rem; margin-top: 4px; }
        .btn {
            display: inline-block;
            padding: 12px 28px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            font-size: 1rem;
            transition: all 0.3s ease;
            border: none;
            cursor: pointer;
        }
        .btn-primary {
            background: linear-gradient(135deg, #43e97b, #38f9d7);
            color: #1a1a2e;
        }
        .btn-primary:hover { transform: translateY(-2px); box-shadow: 0 6px 20px rgba(67,233,123,0.4); }
        .btn-secondary {
            background: rgba(255,255,255,0.1);
            color: #ccc;
            border: 1px solid rgba(255,255,255,0.2);
        }
        .btn-secondary:hover { background: rgba(255,255,255,0.2); }
        .alert {
            padding: 14px 20px;
            border-radius: 8px;
            margin-bottom: 20px;
        }
        .alert-error {
            background: rgba(255, 71, 87, 0.15);
            border: 1px solid rgba(255, 71, 87, 0.3);
            color: #ff4757;
        }
        .btn-group { display: flex; gap: 12px; margin-top: 10px; }
        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 16px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>➕ Add New Book</h1>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <div class="form-card">
            <form:form action="${pageContext.request.contextPath}/books/save" method="post" modelAttribute="book">
                <div class="form-group">
                    <label for="title">Title *</label>
                    <form:input path="title" id="title" placeholder="Enter book title"/>
                    <form:errors path="title" cssClass="error-text"/>
                </div>
                <div class="form-group">
                    <label for="isbn">ISBN *</label>
                    <form:input path="isbn" id="isbn" placeholder="e.g., 978-0451524935"/>
                    <form:errors path="isbn" cssClass="error-text"/>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="genre">Genre</label>
                        <form:input path="genre" id="genre" placeholder="e.g., Fiction"/>
                        <form:errors path="genre" cssClass="error-text"/>
                    </div>
                    <div class="form-group">
                        <label for="price">Price ($)</label>
                        <form:input path="price" id="price" type="number" step="0.01" placeholder="0.00"/>
                        <form:errors path="price" cssClass="error-text"/>
                    </div>
                </div>
                <div class="form-row">
                    <div class="form-group">
                        <label for="publicationYear">Publication Year</label>
                        <form:input path="publicationYear" id="publicationYear" type="number" placeholder="e.g., 2024"/>
                        <form:errors path="publicationYear" cssClass="error-text"/>
                    </div>
                    <div class="form-group">
                        <label for="authorId">Author *</label>
                        <select name="authorId" id="authorId">
                            <option value="">-- Select Author --</option>
                            <c:forEach var="author" items="${authors}">
                                <option value="${author.id}">${author.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                <div class="btn-group">
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">← Back</a>
                    <button type="submit" class="btn btn-primary">Save Book</button>
                </div>
            </form:form>
        </div>
    </div>
</body>
</html>
