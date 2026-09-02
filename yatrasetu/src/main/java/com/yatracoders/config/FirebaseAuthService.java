package com.yatracoders.config;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserRecord;

public class FirebaseAuthService {

    public String createUser(String email, String password, String displayName)
            throws Exception {

        UserRecord.CreateRequest request =
                new UserRecord.CreateRequest()
                        .setEmail(email)
                        .setPassword(password)
                        .setDisplayName(displayName)
                        .setEmailVerified(false)
                        .setDisabled(false);

        UserRecord userRecord =
                FirebaseAuth.getInstance().createUser(request);

        return userRecord.getUid();
    }

    public boolean userExists(String email) {

        try {
            FirebaseAuth.getInstance().getUserByEmail(email);
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public boolean deleteUser(String uid) {

        try {
            FirebaseAuth.getInstance().deleteUser(uid);
            return true;

        } catch (Exception e) {
            return false;
        }
    }
}