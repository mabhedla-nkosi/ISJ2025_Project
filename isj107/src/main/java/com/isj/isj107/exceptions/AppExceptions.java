package com.isj.isj107.exceptions;

public class AppExceptions {
    // --- Patient exceptions ---
    public static class PatientNotFoundException extends RuntimeException {
        public PatientNotFoundException(String message) {
            super(message);
        }
    }

    // --- Doctor exceptions ---
    public static class DoctorNotFoundException extends RuntimeException {
        public DoctorNotFoundException(String message) {
            super(message);
        }
    }

    // --- Authentication ---
    public static class InvalidCredentialsException extends RuntimeException {
        public InvalidCredentialsException(String message) {
            super(message);
        }
    }

    // --- Access requests ---
    public static class AccessRequestNotFoundException extends RuntimeException {
        public AccessRequestNotFoundException(String message) {
            super(message);
        }
    }

    public static class AccessDeniedException extends RuntimeException {
        public AccessDeniedException(String message) {
            super(message);
        }
    }

    public static class InvalidActionException extends RuntimeException {
        public InvalidActionException(String message) {
            super(message);
        }
    }

    // --- Medical records ---
    public static class MedicalRecordNotFoundException extends RuntimeException {
        public MedicalRecordNotFoundException(String message) {
            super(message);
        }
    }
}
