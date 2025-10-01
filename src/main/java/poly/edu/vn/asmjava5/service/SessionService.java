package poly.edu.vn.asmjava5.service;

public interface SessionService {
    <T> T get(String key);
    void set(String key, Object value);
    void remove(String key);
}