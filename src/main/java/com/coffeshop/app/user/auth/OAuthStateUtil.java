package com.coffeshop.app.user.auth;

import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public class OAuthStateUtil {
	private static final String STATE_SESSION_KEY = "oauth_state";

    public static String generateState(HttpServletRequest request) {
        String state = UUID.randomUUID().toString();
        request.getSession().setAttribute(STATE_SESSION_KEY, state);
        return state;
    }

    public static boolean isValidState(HttpServletRequest request) {
        HttpSession session = request.getSession();
        String returnedState = request.getParameter("state");
        String storedState = (String) session.getAttribute(STATE_SESSION_KEY);

        if (returnedState != null && returnedState.equals(storedState)) {
            session.removeAttribute(STATE_SESSION_KEY);
            return true;
        }
        return false;
    }
}
