/*
Author: Whittaker Yuen
Date: 12/11/2026

This program creates a MyInteger object class and tests all methods of the class.
*/
public class TestMyInteger {
    public static void main(String[] args) {
        MyInteger myInt = new MyInteger(7);
        System.out.println("Value: " + myInt.getValue());
        System.out.println("isEven: " + myInt.isEven());
        System.out.println("isOdd: " + myInt.isOdd());
        System.out.println("isPrime: " + myInt.isPrime());

        System.out.println("isEven(7): " + MyInteger.isEven(7));
        System.out.println("isOdd(7): " + MyInteger.isOdd(7));
        System.out.println("isPrime(7): " + MyInteger.isPrime(7));

        System.out.println("isEven(myInt): " + MyInteger.isEven(myInt));
        System.out.println("isOdd(myInt): " + MyInteger.isOdd(myInt));
        System.out.println("isPrime(myInt): " + MyInteger.isPrime(myInt));

        System.out.println("equals(7): " + myInt.equals(7));
        System.out.println("equals(myInt): " + myInt.equals(new MyInteger(7)));

        char[] charArray = {'1', '2', '3'};
        System.out.println("parseInt(charArray): " + MyInteger.parseInt(charArray));
        System.out.println("parseInt(\"123\"): " + MyInteger.parseInt("123"));
    }
}

/** Define the MyInteger class */
class MyInteger {
    private int value;

    /** Constructs a MyInteger for the specified value */
    public MyInteger(int value) {
        this.value = value;
    }

    /** Returns the value */
    public int getValue() {
        return value;
    }

    /** Returns true if the value in this object is even */
    public boolean isEven() {
        return value % 2 == 0;
    }

    /** Returns true if the value in this object is odd */
    public boolean isOdd() {
        return value % 2 != 0;
    }

    /** Returns true if the value in this object is prime */
    public boolean isPrime() {
        if (value <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(value); i++) {
            if (value % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Returns true if the specified value is even */
    public static boolean isEven(int value) {
        return value % 2 == 0;
    }

    /** Returns true if the specified value is odd */
    public static boolean isOdd(int value) {
        return value % 2 != 0;
    }

    /** Returns true if the specified value is prime */
    public static boolean isPrime(int value) {
        if (value <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(value); i++) {
            if(value % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Returns true if the specified MyInteger object is even */
    public static boolean isEven(MyInteger myInt) {
        return myInt.getValue() % 2 == 0;
    }

    /** Returns true if the specified MyInteger object is odd */
    public static boolean isOdd(MyInteger myInt) {
        return myInt.getValue() % 2 != 0;
    }

    /** Returns true if the specified MyInteger object is prime */
    public static boolean isPrime(MyInteger myInt) {
        int value = myInt.getValue();
        if (value <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(value); i++) {
            if(value % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Returns true if the value in this object is equal to the specified value */
    public boolean equals(int value) {
        return this.value == value;
    }

    /** Returns true if the value in this object is equal to the specified value */
    public boolean equals(MyInteger myInt) {
        return this.value == myInt.getValue();
    }

    /** Converts an array of numeric characters to an int value */
    public static int parseInt(char[] charArray) {
        int result = 0;
        for (int i = 0; i < charArray.length; i++) {
            result = result * 10 + (charArray[i] - '0');
        }
        return result;
    }

    /** Converts a string into an int value */
    public static int parseInt(String str) {
        int result = 0;
        for (int i = 0; i < str.length(); i++) {
            result = result * 10 + (str.charAt(i) - '0');
        }
        return result;
    }
}