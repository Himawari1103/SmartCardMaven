/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.utils;


/**
 *
 * @author nhnquang
 */
public class Utils {

    public Utils() {
    }
    
    public static void printChars(String s) {
        System.out.print("{");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            System.out.print("'" + c + "'");
            if (i < s.length() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
    
    public static String bytesToHex(byte[] data) {
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02X ", b));
        }
        return sb.toString();
    }
    
    public static String bytesToHexNonSpace(byte[] data) {
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }

    public static byte[] hexStringToBytes(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) * 16) + Character.digit(s.charAt(i + 1), 16));
        }
        return data;
    }
    
    public static byte[] stringToBytes(String s){ 
        int len = s.length();
        byte[] data = new byte[len];
        for (int i = 0; i < len; i ++) {
            data[i] = (byte)s.charAt(i);
        }
        return data;
    }
    
    public static String bytesToString(byte[] data){
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append((char)b);
        }
        return sb.toString();
    }
    
    public static String bytesToDecString(byte[] data) {
        StringBuilder sb = new StringBuilder();
        for (byte b : data) {
            sb.append((int)b);
        }
        return sb.toString();
    }

}


