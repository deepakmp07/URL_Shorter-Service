package com.ABC.Url_ShortnerManagement.util;

public final class Base62Encoder {

    private static final String CHARACTERS =
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    private Base62Encoder() {
    }

    public static String encode(long value) {

        if (value == 0) {
            return "0";
        }

        StringBuilder builder = new StringBuilder();

        while (value > 0) {

            int remainder = (int) (value % 62);

            builder.append(CHARACTERS.charAt(remainder));

            value /= 62;
        }

        return builder.reverse().toString();
    }
}