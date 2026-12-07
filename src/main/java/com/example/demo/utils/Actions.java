package com.example.demo.utils;

import lombok.Getter;

/**
 * Represents an action available in the application menu.
 *
 * Each action has a key, a description and a task to execute.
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
    private final int key;

    /**
     * Creates a new action with the specified key, description and task.
     *
     * @param key the key used to select the action
     * @param val the description displayed in the menu
     * @param action the task executed when the action is selected
     */
    public Actions(int key, String val, Runnable action) {
        this.key = key;
        this.val = val;
        this.action = action;
    }

    /**
     * Executes the task associated with this action.
     */
    public void callRunnable() {
        action.run();
    }

    /**
     * Returns a string representation of the action for menu display.
     *
     * @return the action's key and description
     */
    @Override
    public String toString() {
        return "[" + key + "]" + val + " ";
    }
}
