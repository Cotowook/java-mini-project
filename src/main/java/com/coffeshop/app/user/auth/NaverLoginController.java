package com.coffeshop.app.user.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Properties;

import com.coffeshop.app.user.UserDTO;
import com.coffeshop.app.user.UserService;
import com.coffeshop.app.util.ConfigLoader;

@WebServlet("/naverLogin")
public class NaverLoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService service = new UserService();
	
    public NaverLoginController() {
        super();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	if (!OAuthStateUtil.isValidState(request)) { // 비정상적인 접근(CSRF 공격 등) 차단
            response.sendRedirect(request.getContextPath() + "/login?error=invalid_state");
            return;
        }
    	
    	// 1. 네이버가 보내준 임시 코드와 상태값 받기
        String code = request.getParameter("code");
        String state = request.getParameter("state");

        // 2. 내 정보 (네이버 개발자 센터에서 받은 것)
        String clientId = ConfigLoader.getClientId(); 
        String clientSecret = ConfigLoader.getClientSecret(); 
        
        // 3. Access Token을 받기 위한 요청 URL 생성
        String tokenUrl = "https://nid.naver.com/oauth2.0/token?grant_type=authorization_code"
                        + "&client_id=" + clientId
                        + "&client_secret=" + clientSecret
                        + "&code=" + code
                        + "&state=" + state;

        try {
            // 4. 네이버에 Access Token 요청하기 (GET 방식)
            String tokenResponse = getHttpResponse(tokenUrl, null);
            
            // Jackson으로 JSON 파싱하여 access_token 추출
            ObjectMapper mapper = new ObjectMapper();
            JsonNode tokenNode = mapper.readTree(tokenResponse);
            String accessToken = tokenNode.get("access_token").asString();

            // 5. 발급받은 Access Token으로 실제 유저 프로필 정보 가져오기
            String profileUrl = "https://openapi.naver.com/v1/nid/me";
            String profileResponse = getHttpResponse(profileUrl, accessToken);

            // 6. 유저 정보 파싱 (email, name 등)
            JsonNode userNode = mapper.readTree(profileResponse).get("response");
            String email = userNode.get("email").asString();
            String name = userNode.get("name").asString();
            
            // 7. 세션에 저장하여 로그인 완료 처리
            UserDTO user = service.loginWithNaver(email, name);
            user.setUser_id(email);    
            user.setName(name);
            
            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user); 
                session.setAttribute("loginType", "naver");
                
                response.sendRedirect(request.getContextPath() + "/main");
            } else {
                response.sendRedirect(request.getContextPath() + "/login?error=auth");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/login?error=true");
        }
        return;
    }

    // HTTP 통신을 위한 공통 메소드
    private String getHttpResponse(String apiUrl, String accessToken) throws IOException {
        URL url = new URL(apiUrl);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        
        // 프로필 정보 요청 시에는 Header에 Access Token을 넣어줘야 함
        if (accessToken != null) {
            con.setRequestProperty("Authorization", "Bearer " + accessToken);
        }

        int responseCode = con.getResponseCode();
        BufferedReader br;
        if (responseCode == 200) { // 정상 호출
            br = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
        } else { // 에러 발생
            br = new BufferedReader(new InputStreamReader(con.getErrorStream(), "UTF-8"));
        }

        StringBuilder res = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            res.append(line);
        }
        br.close();
        return res.toString();
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}


	
}
