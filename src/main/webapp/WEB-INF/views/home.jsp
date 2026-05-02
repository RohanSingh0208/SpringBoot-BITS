<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html lang="en">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Library Management System</title>
            <style>
                * {
                    margin: 0;
                    padding: 0;
                    box-sizing: border-box;
                }

                body {
                    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                    background: linear-gradient(135deg, #0f0c29, #302b63, #24243e);
                    min-height: 100vh;
                    display: flex;
                    align-items: center;
                    justify-content: center;
                    color: #fff;
                }

                .container {
                    text-align: center;
                    padding: 60px 40px;
                    max-width: 800px;
                }

                h1 {
                    font-size: 3rem;
                    margin-bottom: 10px;
                    background: linear-gradient(90deg, #667eea, #764ba2);
                    -webkit-background-clip: text;
                    -webkit-text-fill-color: transparent;
                }

                .subtitle {
                    font-size: 1.2rem;
                    color: #aaa;
                    margin-bottom: 50px;
                }

                .card-grid {
                    display: grid;
                    grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
                    gap: 24px;
                    margin-top: 30px;
                }

                .card {
                    background: rgba(255, 255, 255, 0.06);
                    border: 1px solid rgba(255, 255, 255, 0.1);
                    border-radius: 16px;
                    padding: 40px 24px;
                    text-decoration: none;
                    color: #fff;
                    transition: all 0.3s ease;
                    backdrop-filter: blur(10px);
                }

                .card:hover {
                    transform: translateY(-6px);
                    background: rgba(255, 255, 255, 0.12);
                    border-color: #667eea;
                    box-shadow: 0 12px 40px rgba(102, 126, 234, 0.3);
                }

                .card .icon {
                    font-size: 2.5rem;
                    margin-bottom: 16px;
                }

                .card h3 {
                    font-size: 1.3rem;
                    margin-bottom: 8px;
                }

                .card p {
                    font-size: 0.9rem;
                    color: #bbb;
                }
            </style>
        </head>

        <body>
            <div class="container">
                <h1>📚 Library Management</h1>
                <p class="subtitle">A Spring Boot Application — Books &amp; Authors</p>
                <div class="card-grid">
                    <a href="${pageContext.request.contextPath}/authors" class="card">
                        <div class="icon">✍️</div>
                        <h3>Authors</h3>
                        <p>View, add, and update author information</p>
                    </a>
                    <a href="${pageContext.request.contextPath}/books" class="card">
                        <div class="icon">📖</div>
                        <h3>Books</h3>
                        <p>Browse, add, and update book details</p>
                    </a>
                    <a href="${pageContext.request.contextPath}/authors/books-with-authors" class="card">
                        <div class="icon">🔗</div>
                        <h3>Books &amp; Authors</h3>
                        <p>View inner join of books with their authors</p>
                    </a>
                </div>
            </div>
        </body>

        </html>