<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 목록</title>
<style>
  body {
    font-family: "Noto Sans KR", "Malgun Gothic", "Apple SD Gothic Neo", sans-serif;
    background: #fff;
    padding: 20px;
  }

  table {
    width: 60%;
    border-collapse: collapse;
    font-size: 14px;
    color: #333;
  }

  thead tr {
    background-color: #f0f0f0;
    border-bottom: 2px solid #ddd;
  }

  thead th {
    padding: 10px 15px;
    text-align: center;
    font-weight: 600;
    color: #555;
  }

  tbody tr {
    border-bottom: 1px solid #e1e1e1;
  }

  tbody tr:hover {
    background-color: #f9f9f9;
  }

  tbody td {
    padding: 10px 15px;
    vertical-align: middle;
  }

  tbody td:nth-child(1) {
    width: 5%;
    text-align: center;
    color: #666;
  }

  tbody td:nth-child(2) {
    width: 65%;
  }

  tbody td:nth-child(3) {
    width: 15%;
    color: #777;
    text-align: center;
  }

  tbody td:nth-child(4) {
    width: 15%;
    color: #777;
    text-align: center;
  }

  /* 제목 링크 스타일 */
  tbody td:nth-child(2) a {
    color: #2a78f4;
    text-decoration: none;
  }
  tbody td:nth-child(2) a:hover {
    text-decoration: underline;
  }
</style>
</head>
<body>
	<h2>가입회원 리스트</h2>
	<hr>
	<table>
	<thead>
		<tr>
			<th>NO.</th>
			<th>회원 아이디</th>
			<th>회원 이름</th>
			<th>회원 나이</th>
			<th>회원 등록일</th>
		</tr>
	</thead>
		<c:forEach var="memberDto" items="${memberList }" varStatus="status">
	<tbody>	
		<tr>
			<td>${status.count }</td>
			<td>${memberDto.memberId }</td>
			<td>${memberDto.memberName }</td>
			<td>${memberDto.memberAge }</td>
			<td>${memberDto.date }</td>
		</tr>
	</tbody>
		</c:forEach>
	</table>
	
	<a href="welcome.do">홈으로 돌아가기</a>
	
	<!-- 자바 스크립트 뒤로가기 -->
	<a href="javascript:history.go(-1)">뒤로가기</a>
	<input type="button" value="뒤로가기" onclick="javascript:history.go(-1)">
</body>
</html>