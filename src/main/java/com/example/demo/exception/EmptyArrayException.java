package com.example.demo.exception;

/**
 * Exception thrown when an operation is performed on an empty array or collection.
 */
public class EmptyArrayException extends Exception {

    /**
     * Creates an exception with the default message indicating that the array is empty.
     */
    public EmptyArrayException() {
        super("Array is empty");
    }
}
