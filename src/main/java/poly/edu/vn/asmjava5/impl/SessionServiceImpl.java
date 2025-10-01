package poly.edu.vn.asmjava5.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;
import poly.edu.vn.asmjava5.service.SessionService;

@Service
public class SessionServiceImpl implements SessionService {
    @Autowired
    HttpSession session;

    @Override
    @SuppressWarnings("unchecked")
    public <T> T get(String key) {
        return (T) session.getAttribute(key);
    }

    @Override
    public void set(String key, Object value) {
        session.setAttribute(key, value);
    }

    @Override
    public void remove(String key) {
        session.removeAttribute(key);
    }
}