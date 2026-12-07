<%@page import="packBean.AdminBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Store dashboard | NCart</title>
	<link rel="stylesheet" href="styles.css">
</head>
<body>
	<header class="topbar">
		<a class="brand" href="index.html">N<b>Cart</b></a>
		<nav class="nav">
			<a href="AddProduct.html">Add product</a>
			<a href="View1">Product catalog</a>
			<a href="logout">Sign out</a>
		</nav>
	</header>
	<main class="page">
	<section class="welcome">
		<span class="eyebrow">Store management</span>
		<h1>Welcome, <%=((AdminBean)session.getAttribute("abean")).getFname()%>.</h1>
		<p class="intro">Manage your product catalog and keep your NCart storefront up to date.</p>
		<div class="stack-links">
			<a class="btn" href="View1">View product catalog&nbsp; →</a>
			<a class="btn secondary" href="AddProduct.html">+ Add a product</a>
		</div>
	</section>
	<div class="tiles">
		
		<article class="tile">
			<div class="tile-icon">▦</div>
				<h3>Product catalog</h3>
				<p>Review the products currently available in your store.</p>
		</article>
		
		<article class="tile">
			<div class="tile-icon">＋</div>
			<h3>Add products</h3>
			<p>Expand your selection with new products and details.</p>
		</article>
		
		<article class="tile">
			<div class="tile-icon">✎</div><h3>Keep details current</h3><p>Update pricing and inventory as your catalog changes.</p></article></div></main><footer class="site-footer">© NCart · Store management</footer></body></html>
