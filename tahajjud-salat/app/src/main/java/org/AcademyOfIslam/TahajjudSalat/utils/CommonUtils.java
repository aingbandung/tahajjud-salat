package org.AcademyOfIslam.TahajjudSalat.utils;


public class CommonUtils {
    public static String getFileNameByUrl(String url) {
        String[] temp = url.split("/");
        int length = temp.length;
        return temp[length - 1].replace("%20", "").trim();
    }
}
