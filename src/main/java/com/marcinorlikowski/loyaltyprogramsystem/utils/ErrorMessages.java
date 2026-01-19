package com.marcinorlikowski.loyaltyprogramsystem.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ErrorMessages {

    public static String nullMessage() {
        return "ERROR - Null provided";
    }
}
