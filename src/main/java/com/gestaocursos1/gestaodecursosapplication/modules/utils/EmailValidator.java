package com.gestaocursos1.gestaodecursosapplication.modules.utils;

import java.util.regex.Pattern;

public class EmailValidator {
   public static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    public static boolean isvalid(String email){
        Pattern pattern = Pattern.compile(EMAIL_PATTERN);
        return pattern.matcher(email).matches();

    }
}
