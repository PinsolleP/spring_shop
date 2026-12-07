package com.example.demo.utils;

/**
 * Defines the methods required to display an object as a table row.
 *
 * Implementing classes must provide their column headers and row data.
 */
public interface TableRow {
    /**
     * Returns the column headers used to display the table.
     *
     * @return an array containing the column names
     */
    String[] getColumnNames();

    /**
     * Returns the data of the current object as a row.
     *
     * @return an array containing the row values
     */
    String[] getRowData();

    /**
     * Returns the index of the column used as the default search criterion.
     *
     * @return the index of the default search column (0 by default)
     */
    default int getIdColumnIndex() {
        return 0;
    }
}
