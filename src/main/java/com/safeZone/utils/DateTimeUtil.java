// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.safezone.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");


    public static String format(LocalDateTime dateTime) {
        return dateTime.format(FORMATTER);
    }

}
