package com.yatracoders.config;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FirebaseLoginService {

    private static final String FIREBASE_LOGIN_URL =
            "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=";

    private static final String WEB_API_KEY =
            "AIzaSyBI8MrX9ct4A2deDW7xuHxyCzNSPlyIFRs";

    public FirebaseLoginService() {

        if (WEB_API_KEY == null
                || WEB_API_KEY.isBlank()
                || WEB_API_KEY.equals("PASTE_YOUR_FIREBASE_WEB_API_KEY_HERE")) {

            throw new IllegalStateException(
                    "Firebase Web API Key is missing."
            );
        }
    }

    public FirebaseLoginResponse signIn(String email, String password)
            throws Exception {

        HttpURLConnection connection = null;

        try {

            URL url = new URL(
                    FIREBASE_LOGIN_URL + WEB_API_KEY
            );

            connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(15000);

            connection.setRequestProperty(
                    "Content-Type",
                    "application/json; charset=UTF-8"
            );

            connection.setRequestProperty(
                    "Accept",
                    "application/json"
            );

            String jsonBody =
                    "{"
                            + "\"email\":\"" + escapeJson(email) + "\","
                            + "\"password\":\"" + escapeJson(password) + "\","
                            + "\"returnSecureToken\":true"
                            + "}";

            byte[] requestBytes =
                    jsonBody.getBytes(StandardCharsets.UTF_8);

            try (OutputStream outputStream =
                         connection.getOutputStream()) {

                outputStream.write(requestBytes);
                outputStream.flush();
            }

            int responseCode = connection.getResponseCode();

            InputStream inputStream;

            if (responseCode >= 200 && responseCode < 300) {
                inputStream = connection.getInputStream();
            } else {
                inputStream = connection.getErrorStream();
            }

            String responseBody = readResponse(inputStream);

            // IMPORTANT: Actual Firebase response पाहण्यासाठी
            System.out.println("========================================");
            System.out.println("FIREBASE LOGIN RESPONSE CODE: " + responseCode);
            System.out.println("FIREBASE LOGIN RESPONSE:");
            System.out.println(responseBody);
            System.out.println("========================================");

            // LOGIN FAILED
            if (responseCode < 200 || responseCode >= 300) {

                throw new Exception(
                        getFirebaseError(responseBody)
                );
            }

            // LOGIN SUCCESS
            String uid = extractJsonValue(
                    responseBody,
                    "localId"
            );

            String registeredEmail = extractJsonValue(
                    responseBody,
                    "email"
            );

            String idToken = extractJsonValue(
                    responseBody,
                    "idToken"
            );

            String refreshToken = extractJsonValue(
                    responseBody,
                    "refreshToken"
            );

            // काही कारणाने localId parse झाला नाही तर
            // पूर्ण response दिसेल
            if (uid == null || uid.isBlank()) {

                System.out.println(
                        "ERROR: localId was not found in Firebase response."
                );

                throw new Exception(
                        "Firebase login succeeded but UID was not returned. " +
                        "Check console Firebase response."
                );
            }

            System.out.println("Firebase Login Successful");
            System.out.println("Firebase UID: " + uid);
            System.out.println("Firebase Email: " + registeredEmail);

            return new FirebaseLoginResponse(
                    uid,
                    registeredEmail,
                    idToken,
                    refreshToken
            );

        } finally {

            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    // =========================================================
    // READ RESPONSE
    // =========================================================

    private String readResponse(InputStream inputStream)
            throws Exception {

        if (inputStream == null) {
            return "";
        }

        StringBuilder response = new StringBuilder();

        try (BufferedReader reader =
                     new BufferedReader(
                             new InputStreamReader(
                                     inputStream,
                                     StandardCharsets.UTF_8
                             )
                     )) {

            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
        }

        return response.toString();
    }

    // =========================================================
    // JSON VALUE EXTRACTOR
    // =========================================================

    private String extractJsonValue(
            String json,
            String key
    ) {

        if (json == null || json.isBlank()) {
            return null;
        }

        /*
         * Handles:
         *
         * "localId":"abc123"
         * "localId" : "abc123"
         * "localId": "abc123"
         */

        String patternText =
                "\"" + Pattern.quote(key) + "\""
                        + "\\s*:\\s*"
                        + "\"([^\"]*)\"";

        Pattern pattern =
                Pattern.compile(patternText);

        Matcher matcher =
                pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }

    // =========================================================
    // ESCAPE JSON
    // =========================================================

    private String escapeJson(String value) {

        if (value == null) {
            return "";
        }

        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
    }

    // =========================================================
    // FIREBASE ERROR HANDLING
    // =========================================================

    private String getFirebaseError(String response) {

        if (response == null || response.isBlank()) {
            return "Firebase login failed. No response received.";
        }

        System.out.println(
                "Firebase Error Response: " + response
        );

        if (response.contains("EMAIL_NOT_FOUND")) {
            return "No account found with this email address.";
        }

        if (response.contains("INVALID_PASSWORD")) {
            return "Incorrect password.";
        }

        if (response.contains("INVALID_LOGIN_CREDENTIALS")) {
            return "Email or password is incorrect.";
        }

        if (response.contains("USER_DISABLED")) {
            return "This account has been disabled.";
        }

        if (response.contains("TOO_MANY_ATTEMPTS_TRY_LATER")) {
            return "Too many login attempts. Please try again later.";
        }

        if (response.contains("OPERATION_NOT_ALLOWED")) {
            return "Email/Password authentication is not enabled in Firebase.";
        }

        if (response.contains("INVALID_EMAIL")) {
            return "Please enter a valid email address.";
        }

        return "Firebase login failed. Please check your email and password.";
    }

    // =========================================================
    // LOGIN RESPONSE MODEL
    // =========================================================

    public static class FirebaseLoginResponse {

        private final String uid;
        private final String email;
        private final String idToken;
        private final String refreshToken;

        public FirebaseLoginResponse(
                String uid,
                String email,
                String idToken,
                String refreshToken
        ) {
            this.uid = uid;
            this.email = email;
            this.idToken = idToken;
            this.refreshToken = refreshToken;
        }

        public String getUid() {
            return uid;
        }

        public String getEmail() {
            return email;
        }

        public String getIdToken() {
            return idToken;
        }

        public String getRefreshToken() {
            return refreshToken;
        }
    }
}