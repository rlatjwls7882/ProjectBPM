package kr.kro.projectbpm.common.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

public class CookieUtils {
    private CookieUtils() {} // 유틸 클래스 인스턴스화 방지
    /**
     * 쿠키에서 특정 이름의 값을 가져옴
     *
     * @param cookieName 쿠키 이름
     * @param request HTTP 요청
     * @return 쿠키 값, 없으면 null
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
