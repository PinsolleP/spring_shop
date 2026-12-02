package com.example.demo.utils;

import lombok.Getter;

/**
 * Actions for the display table
 */
public class Actions {
    /**
     * Display information about this action
     */
    private final String val;
    /**
     * Method called when the action is executed
     */
    private final Runnable action;
    /**
     * Key to press to activate the action
     */
    @Getter
    private final char key;

    /**
     * Constructor
     *
     * @param key
     * @param val
     * @param action
     */
    public Actions(char key, String val, Runnable action) {
        this.key = key;
        this.val = val;
        this.action = action;
    }

    /**
     * Execute the actions
     */
    public void callRunnable() {
        action.run();
    }

    /**
     * Print the action ex: [S]Rechercher
     *
     * @return
     */
    @Override
    public String toString() {
        return "[" + key + "]" + val + " ";
    }
}
