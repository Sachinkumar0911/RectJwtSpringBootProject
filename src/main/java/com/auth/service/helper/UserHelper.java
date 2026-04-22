package com.auth.service.helper;

import java.util.UUID;

public class UserHelper {// it help to change UUID into String
    public static UUID parseUUID(String uuid){
        return UUID.fromString(uuid);
    }
    
}
