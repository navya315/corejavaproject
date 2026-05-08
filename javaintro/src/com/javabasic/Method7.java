package com.javabasic;

public class Method7 {

    
   static int datatype1() {
        return 10;
    }

   static float datatype2() {
        return 5.5f;
    }

    static double datatype3() {
        return 20.99;
    }

    static char datatype4() {
        return 'A';
    }

   static  boolean datatype5() {
        return true;
    }

    static long datatype6() {
        return 123456789L;
    }

    static short datatype7() {
        return 100;
    }

    static byte datatype8() {
        return 50;
    }

    
   static void show() {
        System.out.println("int: " + datatype1());
        System.out.println("float: " + datatype2());
        System.out.println("double: " + datatype3());
        System.out.println("char: " + datatype4());
        System.out.println("boolean: " + datatype5());
        System.out.println("long: " + datatype6());
        System.out.println("short: " + datatype7());
        System.out.println("byte: " + datatype8());
    }

    
    public static void main(String[] args) {
        
        show();
    }
}