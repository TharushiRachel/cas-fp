package lk.sampath.cas_facility_paper.exception;

public class CipheringException extends RuntimeException {
    public CipheringException(String message) {
        super(message);
    }

    public CipheringException(String message, Throwable cause) {
        super(message, cause);
    }
}
