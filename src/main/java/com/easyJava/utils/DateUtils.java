package com.easyJava.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {

    public static final String YYYY_MM_DD_HH_MM_SS = "yyyy-mm-dd HH:mm:ss";
    public static final String YYYY_MM_DD = "yyyy_mm_dd";
    public static final String _YYYYMMDD = "yyyy/mm/dd";
    public static final String YYYYMMDD = "yyyymmdd";

    public static String format(Date date, String patten) {
        return new SimpleDateFormat(patten).format(date);
    }

    public static String parse(String date,String patten) {
        try {
            new SimpleDateFormat(patten).parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }
}
