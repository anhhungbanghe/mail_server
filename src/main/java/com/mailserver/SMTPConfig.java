package com.mailserver;

public final class SMTPConfig {
    public static final String HOST = "smtp.gmail.com";
    public static final int PORT = 587;

    public static final String USERNAME = ""; // Điền email Gmail (ví dụ: example@gmail.com)
    public static final String APP_PASSWORD = ""; // Điền App Password 16 ký tự của Google

    private SMTPConfig() {
    }

    public static boolean isConfigured() {
        return !USERNAME.isBlank() && !APP_PASSWORD.isBlank();
    }
}
