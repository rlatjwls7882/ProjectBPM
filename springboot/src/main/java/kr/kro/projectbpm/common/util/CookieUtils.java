package kr.kro.projectbpm.common.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

public class CookieUtils {
    private CookieUtils() {} // 유틸 클래스 인스턴스화 방지
    /**
     * 특정 이름의 쿠키가 존재하는지 확인함
     *
     * @param cookieName 확인할 쿠키 이름
     * @param request HTTP 요청 객체
     * @return 쿠키가 존재하면 true, 그렇지 않으면 false
     */
    public static String getCookie(String cookieName, HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if(cookies!=null) {
            for(Cookie cookie : cookies) {
                if(cookie.getName().equals(cookieName)) return cookie.getValue();
            }
        }
        return null;
    }
}
