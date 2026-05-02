<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books with Authors - Library Management</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #0f0c29, #302b63, #24243e);
            min-height: 100vh;
            color: #fff;
            padding: 30px;
        }
        .container { max-width: 1200px; margin: 0 auto; }
        h1 {
            font-size: 2rem;
            margin-bottom: 10px;
            background: linear-gradient(90deg, #fa709a, #fee140);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }
        .subtitle {
            color: #aaa;
            margin-bottom: 30px;
            font-size: 0.95rem;
        }
        .btn {
            display: inline-block;
            padding: 10px 24px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            font-size: 0.9rem;
            transition: all 0.3s ease;
        }
        .btn-secondary {
            background: rgba(255,255,255,0.1);
            color: #ccc;
            border: 1px solid rgba(255,255,255,0.2);
        }
        .btn-secondary:hover { background: rgba(255,255,255,0.2); }
        table {
            width: 100%;
            border-collapse: separate;
            border-spacing: 0;
            background: rgba(255,255,255,0.05);
            border-radius: 12px;
            overflow: hidden;
            border: 1px solid rgba(255,255,255,0.1);
        }
        th {
            background: rgba(250, 112, 154, 0.15);
            padding: 14px 14px;
            text-align: left;
            font-weight: 600;
            font-size: 0.8rem;
            text-transform: uppercase;
            letter-spacing: 0.5px;
            color: #fa709a;
        }
        td {
            padding: 12px 14px;
            border-top: 1px solid rgba(255,255,255,0.05);
            font-size: 0.9rem;
        }
        tr:hover td { background: rgba(255,255,255,0.03); }
        .price { color: #43e97b; font-weight: 600; }
        .badge {
            display: inline-block;
            padding: 3px 10px;
            border-radius: 20px;
            font-size: 0.78rem;
            font-weight: 600;
            background: rgba(250, 112, 154, 0.2);
            color: #fa709a;
        }
        .nav-links { margin-bottom: 20px; }
        .nav-links a { margin-right: 12px; }
        .query-info {
            background: rgba(250, 112, 154, 0.1);
            border: 1px solid rgba(250, 112, 154, 0.2);
            border-radius: 8px;
            padding: 14px 20px;
            margin-bottom: 24px;
            font-size: 0.9rem;
            color: #fee140;
        }
        .query-info code {
            background: rgba(0,0,0,0.3);
            padding: 2px 8px;
            border-radius: 4px;
            font-family: 'Consolas', monospace;
            font-size: 0.85rem;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">🏠 Home</a>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">✍️ Authors</a>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">📖 Books</a>
        </div>

        <h1>🔗 Books with Authors (Inner Join)</h1>
        <p class="subtitle">Results from a custom JPQL inner join query between Books and Authors tables</p>

        <div class="query-info">
            📝 <strong>Query:</strong>
            <code>SELECT b.*, a.* FROM Book b INNER JOIN Author a ON b.author_id = a.id</code>
        </div>

        <table>
            <thead>
                <tr>
                    <th>Book ID</th>
                    <th>Title</th>
                    <th>ISBN</th>
                    <th>Genre</th>
                    <th>Price</th>
                    <th>Year</th>
                    <th>Author ID</th>
                    <th>Author Name</th>
                    <th>Email</th>
                    <th>Nationality</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${booksWithAuthors}">
                    <tr>
                        <td>${item.bookId}</td>
                        <td>${item.bookTitle}</td>
                        <td><span class="badge">${item.isbn}</span></td>
                        <td>${item.genre}</td>
                        <td class="price">$${item.price}</td>
                        <td>${item.publicationYear}</td>
                        <td>${item.authorId}</td>
                        <td><strong>${item.authorName}</strong></td>
                        <td>${item.authorEmail}</td>
                        <td>${item.authorNationality}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty booksWithAuthors}">
                    <tr><td colspan="10" style="text-align:center; color:#888;">No data found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
