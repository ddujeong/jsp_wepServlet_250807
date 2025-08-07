package com.ddu.servlet;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.ddu.dto.BoardDto;
import com.ddu.dto.memberDto;

/**
 * Servlet implementation class FrontControler
 */
@WebServlet("*.do")
public class FrontControler extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FrontControler() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doProcess(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doProcess(request, response);
	}
	private void doProcess(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// request -> <login.jsp의 >mid, mpw
		request.setCharacterEncoding("utf-8");
		
		String uri = request.getRequestURI(); 
		// 사용자(클라이언트)가 요청한 주소 
		// System.out.println(uri);
		// => /jsp_wepServlet_250807/loginOk.do(POST 방식)
		String con = request.getContextPath(); 
		//컨텍스트 패스 가져오기
		// System.out.println(con);
		// => /jsp_wepServlet_250807
		
		// URI - CON = loginOk.do
		String command = uri.substring(con.length());
		// 컨텍스트 패스 길이 만큼 추출하기
		System.out.println("클라이언트의 요청 : " + command);
		// /loginOk.do
		
		
		String viewPage= "";
		HttpSession session = request.getSession(); // 세션 선언 후 세션 불러오기
		if (command.equals("/loginOk.do")) {
			String mid= request.getParameter("mid");
			String mpw= request.getParameter("mpw");
			
			if (mid.equals("tiger") && mpw.equals("12345")) { // 참이면 로그인 성공
				
				session.setAttribute("sid", mid); // 세션에 mid 값 올리기 -> 로그인 상태로 변경
				// response.sendRedirect("welcome.jsp"); -> 강제 이동 (request 객체 Parameter를 포함하여 갈 수 없음)
				request.setAttribute("mid", mid);
				viewPage = "welcome.jsp";
				
			} else { // 로그인 실패
				System.out.println("로그인 실패");
				
				request.setAttribute("errorMsg", "아이디 또는 비밀번호가 잘못되었습니다. 다시 확인하세요");
				viewPage = "login.jsp";
			}
		} else if (command.equals("/login.do")) { //login.jsp로 이동
				viewPage ="login.jsp";
		} else if (command.equals("/welcome.do")) { //welcome.jsp로 이동
			/*
			 * session = request.getSession(); request.setAttribute("mid",(String)
			 * session.getAttribute("sid"));
			 자바 스크립트 뒤로가기 하면 필요없음 */
			viewPage ="welcome.jsp";
		} else if (command.equals("/logout.do")) {
			session.invalidate(); // 세션 삭제 -> 로그아웃
			request.setAttribute("errorMsg", "로그아웃 하신 후에 다시 로그인 하시려면 계정정보를 입력해주세요.");
			viewPage = "login.jsp";
		} else if (command.equals("/freeboard.do")) {
			List<BoardDto> boardList = new ArrayList<BoardDto>();
			
			boardList.add(new BoardDto("안녕하세요.","홍길동", "250801"));
			boardList.add(new BoardDto("처음뵙겠습니다.","이순신", "250803"));
			boardList.add(new BoardDto("안녕하세요. 오늘 날씨가 너무 덥죠","김유신", "250803"));
			boardList.add(new BoardDto("벌써 25년이 끝나가네요.","홍길동", "250805"));
			boardList.add(new BoardDto("프론트 컨트롤러 패턴 연습입니다.프론트 컨트롤러 패턴 연습입니다.프론트 컨트롤러 패턴 연습입니다.프론트 컨트롤러 패턴 연습입니다.프론트 컨트롤러 패턴 연습입니다.프론트 컨트롤러 패턴 연습입니다.","강감찬", "250807"));
			
			request.setAttribute("boardList", boardList); // request 객체에 게시판 목록 싣기
			
			viewPage = "boardList.jsp";
		} else if (command.equals("/memlist.do")) {
			List<memberDto> memberList = new ArrayList<memberDto>();
			
			memberList.add(new memberDto("tiger", "홍길동", 17, "2025-03-01"));
			memberList.add(new memberDto("lion", "김유신", 19, "2025-04-09"));
			memberList.add(new memberDto("cat", "이순신", 21, "2025-04-11"));
			memberList.add(new memberDto("dog", "강감찬", 27, "2025-05-05"));
			memberList.add(new memberDto("redtiger", "이몽룡", 31, "2025-06-20"));
			
			request.setAttribute("memberList", memberList);
			
			viewPage ="memberList.jsp";
		}
		
		// response.sendRedirect(viewPage); 강제 이동 (request 객체 Parameter를 포함하여 갈 수 없음)
		
		// viewPage에 저장된 jsp 페이지로 이동 시킬때 request 객체를 포함해서 이동 시키는 방법
		RequestDispatcher dispatcher =request.getRequestDispatcher(viewPage);
		dispatcher.forward(request, response);
		
		
	}

}
