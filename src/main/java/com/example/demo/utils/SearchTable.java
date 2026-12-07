package com.example.demo.utils;


import com.example.demo.exception.EmptyArrayException;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

/**
 * Displays a searchable table and allows the user to select an item by its ID.
 * Extends DisplayTable to reuse its pagination, filtering and menu features.
 *
 * @param <T> the type of objects displayed in the table
 */
public class SearchTable<T extends TableRow> extends DisplayTable<T> {

    /**
     * Creates a searchable table from an array of objects.
     * Validates that all IDs are unique.
     *
     * @param data the array containing the table data
     */
    public SearchTable(T[] data) {
        super(data);
        validateUniqueIds();
    }

    /**
     * Creates a searchable table from a list of objects.
     * Validates that all IDs are unique.
     *
     * @param data the list containing the table data
     */
    public SearchTable(List<T> data) {
        super(data);
        validateUniqueIds();
    }


    /**
     * Checks that all items have unique IDs.
     * The comparison is case-insensitive.
     *
     * @throws IllegalArgumentException if duplicate IDs are found
     */
    private void validateUniqueIds() {
        Set<String> checked = new HashSet<>();
        this.data.forEach(currentToCheck -> {
            String value = currentToCheck.getRowData()[currentToCheck.getIdColumnIndex()].toUpperCase();
            if (!checked.add(value)) {
                throw new IllegalArgumentException("Duplicate item: " + value);
            }
        });
    }

    /**
     * Checks whether an item with the specified ID exists in the original data.
     *
     * @param id the ID to search for
     * @return true if an item with the specified ID exists, false otherwise
     */
    private boolean containsId(String id) {
        return this.data.stream().anyMatch(maData -> maData.getRowData()[maData.getIdColumnIndex()].equalsIgnoreCase(id));
    }

    /**
     * Displays the searchable table and prompts the user to select an item by ID.
     * Repeats the selection process until a valid ID is entered or the user exits.
     *
     * @param scanner the scanner used to read user input
     * @param text the optional message displayed below the menu
     * @return the selected item ID, or null if the user chooses to return
     * @throws EmptyArrayException if the filtered data is empty
     */
    @Override
        public String show(Scanner scanner, String text) throws EmptyArrayException {
        String s = "";
        do {
            s = super.show(scanner, text);
            if (s == null) {
                break;
            }
        } while (!containsId(s));
        return s;
    }
}
