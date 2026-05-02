<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Author - Library Management</title>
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
            background: linear-gradient(90deg, #667eea, #764ba2);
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
            color: #a5b4fc;
            font-size: 0.9rem;
        }
        input, textarea {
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
        input:focus, textarea:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.2);
        }
        textarea { resize: vertical; min-height: 80px; }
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
            background: linear-gradient(135deg, #667eea, #764ba2);
            color: #fff;
        }
        .btn-primary:hover { transform: translateY(-2px); box-shadow: 0 6px 20px rgba(102,126,234,0.4); }
        .btn-secondary {
            background: rgba(255,255,255,0.1);
            color: #ccc;
            border: 1px solid rgba(255,255,255,0.2);
            margin-right: 10px;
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
    </style>
</head>
<body>
    <div class="container">
        <h1>➕ Add New Author</h1>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">${errorMessage}</div>
        </c:if>

        <div class="form-card">
            <form:form action="${pageContext.request.contextPath}/authors/save" method="post" modelAttribute="author">
                <div class="form-group">
                    <label for="name">Name *</label>
                    <form:input path="name" id="name" placeholder="Enter author name"/>
                    <form:errors path="name" cssClass="error-text"/>
                </div>
                <div class="form-group">
                    <label for="email">Email</label>
                    <form:input path="email" id="email" placeholder="Enter email address"/>
                    <form:errors path="email" cssClass="error-text"/>
                </div>
                <div class="form-group">
                    <label for="nationality">Nationality</label>
                    <form:input path="nationality" id="nationality" placeholder="Enter nationality"/>
                    <form:errors path="nationality" cssClass="error-text"/>
                </div>
                <div class="form-group">
                    <label for="bio">Bio</label>
                    <form:textarea path="bio" id="bio" placeholder="Short biography..."/>
                    <form:errors path="bio" cssClass="error-text"/>
                </div>
                <div class="btn-group">
                    <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">← Back</a>
                    <button type="submit" class="btn btn-primary">Save Author</button>
                </div>
            </form:form>
        </div>
    </div>
</body>
</html>
