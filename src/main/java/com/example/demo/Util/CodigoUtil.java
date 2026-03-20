package com.example.demo.Util;

public class CodigoUtil {

    public static String generarCodigo() {
        int codigo = (int)(Math.random() * 900000) + 100000;
        return String.valueOf(codigo);
    }
}