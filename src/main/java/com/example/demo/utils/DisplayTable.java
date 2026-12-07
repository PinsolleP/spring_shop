package com.example.demo.utils;

import com.example.demo.exception.EmptyArrayException;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Displays data in a formatted table with pagination, search and custom actions.
 *
 * @param <T> the type of objects displayed in the table
 */
public class DisplayTable<T extends TableRow> {
    /**
     * Number of item per page
     */
    @Setter
    private int itemsPerPage = 5;
    /**
     * List of data of the table cannot be empty
     */
    protected List<T> data;
    /**
     * The list of Data corresponding to the search
     */
    private List<T> filteredData;

    /**
     * Index of the currently displayed page, starting at 0.
     */
    private int currentPage = 0;

    /**
     * Actions currently available in the table menu.
     */
    private List<Actions> currentAction = new ArrayList<>();

    /**
     * Additional actions provided by the caller.
     */
    private List<Actions> customAction = new ArrayList<>();

    /**
     * Indicates whether the table display loop is active.
     */
    private boolean isCurrentlyShowing;

    /**
     * Creates a table from an array of objects.
     *
     * @param data the array containing the table data
     */
    public DisplayTable(T[] data) {
        this.data = java.util.Arrays.asList(data);
        filteredData = this.data;
    }

    /**
     * Creates a table from a list of objects.
     *
     * @param data the list containing the table data
     */
    public DisplayTable(List<T> data) {
        this.data = data;
        filteredData = this.data;
    }

    /**
     * Sets the additional actions available in the table menu.
     *
     * @param action the list of custom actions
     */
    public void setActions(List<Actions> action) {
        this.customAction = action;
    }

    /**
     * Replaces the current table data and resets the search and pagination.
     *
     * @param data the new list of table data
     */
    public void update(List<T> data) {
        this.data = data;
        filteredData = this.data;
        currentPage = 0;
    }

    /**
     * Filters the table data by searching for a value in any column.
     * The search is case-insensitive. If no result is found,
     * the original data is restored.
     *
     * @param search the value to search for
     */
    protected void filterData(String search) {
        currentPage = 0;
        filteredData = data.stream().filter(ligne -> Arrays.stream(ligne.getRowData()).anyMatch(s -> s.toUpperCase().contains(search.toUpperCase()))).collect(Collectors.toCollection(ArrayList::new));
        if (filteredData.isEmpty()) {
            System.out.println("Aucun résultat trouvée pour la recherche");
            filteredData = data;
        }
    }

    /**
     * Calculates the total number of pages based on the filtered data
     * and the maximum number of items per page.
     *
     * @return the total number of pages
     */
    protected int getTotalPages() {
        return (int) Math.ceil((double) filteredData.size() / itemsPerPage);
    }

    /**
     * Calculates the required width of each column based on the column
     * headers and the data displayed on the current page.
     *
     * @return an array containing the width of each column
     */
    protected int[] getColumnWidths() {
        List<T> currentData = getCurrentPageData();
        String[] columnName = currentData.get(0).getColumnNames();

        int[] result = new int[columnName.length];

        for (int columnNumber = 0; columnNumber < columnName.length; columnNumber++) {
            result[columnNumber] = columnName[columnNumber].length();
            for (T currentDatum : currentData) {
                result[columnNumber] = Math.max(result[columnNumber], currentDatum.getRowData()[columnNumber].length());
            }
        }
        return result;
    }

    /**
     * Retrieves the data to display on the current page.
     *
     * @return the list of items belonging to the current page
     */
    protected List<T> getCurrentPageData() {
        return filteredData.subList(currentPage * itemsPerPage, Math.min((currentPage + 1) * itemsPerPage, filteredData.size()));
    }

    /**
     * Displays the table header and the data from the current page.
     *
     * @throws EmptyArrayException if the filtered data is empty
     */
    private void displayTable() throws EmptyArrayException {
        if (filteredData.isEmpty()) {
            throw new EmptyArrayException();
        }
        int[] sizeColumn = getColumnWidths();
        String[] columnName = filteredData.get(0).getColumnNames();

        /*
            Display First line +----+-------+------+
         */
        StringBuilder delimiter = new StringBuilder();
        for (int columnIndex = 0; columnIndex < columnName.length; columnIndex++) {
            delimiter.append("+");
            delimiter.append(StringUtils.repeat("─", sizeColumn[columnIndex] + 2));
        }
        delimiter.append("+");
        System.out.println(delimiter);

        /*
            Display Header
         */
        System.out.print("| ");
        for (int columnIndex = 0; columnIndex < columnName.length; columnIndex++) {
            System.out.print(StringUtils.padOrTrunc(columnName[columnIndex], sizeColumn[columnIndex]) + " | ");
        }
        System.out.println();
        System.out.println(delimiter);

        for (T line : getCurrentPageData()) {
            String[] colRowData = line.getRowData();
            System.out.print("| ");
            for (int columnIndex = 0; columnIndex < colRowData.length; columnIndex++)
                System.out.print(StringUtils.padOrTrunc(colRowData[columnIndex], sizeColumn[columnIndex]) + " | ");
            System.out.println();
        }
        System.out.println(delimiter);
        System.out.println();
    }

    /**
     * Displays all filtered data in a formatted table without pagination.
     *
     * @throws EmptyArrayException if the filtered data is empty
     */
    public void displayAllTable() throws EmptyArrayException{

        if (filteredData.isEmpty()) {
            throw new EmptyArrayException();
        }

        String[] columnName = filteredData.get(0).getColumnNames();
        int[] sizeColumn = new int[columnName.length];

        for (int columnNumber = 0; columnNumber < columnName.length; columnNumber++) {
            sizeColumn[columnNumber] = columnName[columnNumber].length();
        }

        for (T currentDatum : filteredData) {
            for (int columnNumber = 0; columnNumber < columnName.length; columnNumber++) {
                sizeColumn[columnNumber] = Math.max(
                        sizeColumn[columnNumber],
                        currentDatum.getRowData()[columnNumber].length()
                );
            }
        }

        StringBuilder delimiter = new StringBuilder();

        for (int columnIndex = 0; columnIndex < columnName.length; columnIndex++) {
            delimiter.append("+");
            delimiter.append(StringUtils.repeat("─", sizeColumn[columnIndex] + 2));
        }
        delimiter.append("+");

        System.out.println(delimiter);

        System.out.print("| ");
        for (int columnIndex = 0; columnIndex < columnName.length; columnIndex++) {
            System.out.print(StringUtils.padOrTrunc(columnName[columnIndex], sizeColumn[columnIndex]) + " | ");
        }
        System.out.println();
        System.out.println(delimiter);

        for (T line : filteredData) {
            String[] colRowData = line.getRowData();

            System.out.print("| ");

            for (int columnIndex = 0; columnIndex < colRowData.length; columnIndex++) {
                System.out.print(
                        StringUtils.padOrTrunc(colRowData[columnIndex], sizeColumn[columnIndex]) + " | "
                );
            }
            System.out.println();
        }
        System.out.println(delimiter);
    }

    /**
     * Displays the table menu and handles user interactions until the user exits.
     *
     * @param scanner the scanner used to read user input
     * @param text the optional message displayed below the menu
     * @return the selected action key, or null if the user chooses to return
     * @throws EmptyArrayException if the filtered data is empty
     */
    public String show(Scanner scanner, String text) throws EmptyArrayException {
        isCurrentlyShowing = true;
        String choice = "";
        while (isCurrentlyShowing) {
            displayMenu(text, scanner);

            choice = scanner.next();
            handleChoice(choice);
        }
        return choice.equalsIgnoreCase("Q") ? null : choice;
    }

    /**
     * Displays the current page, pagination information and available actions.
     *
     * @param text the optional message displayed below the menu
     * @param scanner the scanner used for search input
     * @throws EmptyArrayException if the filtered data is empty
     */
    private void displayMenu(String text, Scanner scanner) throws EmptyArrayException {
        displayTable();

        System.out.printf("Page %d sur %d  Total : %d éléments%n", currentPage + 1, getTotalPages(), filteredData.size());
        currentAction = new ArrayList<>();
        if (currentPage + 1 < getTotalPages()) {
            currentAction.add(new Actions('N', "Suivant", this::nextPage));
        }
        if (currentPage > 0) {
            currentAction.add(new Actions('P', "Précédent", this::previousPage));
        }

        currentAction.add(new Actions('S', "Rechercher", () -> promptSearch(scanner)));
        if (data.size() != filteredData.size()) {
            currentAction.add(new Actions('R', "Réinitialiser", this::clearFilter));
        }
        currentAction.addAll(customAction);
        currentAction.add(new Actions('Q', "Retour", this::stopShowing));

        for (Actions action : currentAction) {
            System.out.print(action.toString());
        }
        System.out.println();


        if (text != null) {
            System.out.println(text);
        }
    }

    /**
     * Stops the table display loop.
     */
    private void stopShowing() {
        isCurrentlyShowing = false;
    }

    /**
     * Executes the action corresponding to the user's choice.
     * Stops the display loop if the choice does not match an available action.
     *
     * @param choice the key entered by the user
     */
    private void handleChoice(String choice) {
        boolean find = false;
        for (Actions action : currentAction) {
            if (choice.equalsIgnoreCase(String.valueOf(action.getKey()))) {
                action.callRunnable();
                find = true;
            }
        }
        if (!find) {
            isCurrentlyShowing = false;
        }
    }

    /**
     * Clears the current search filter and restores the original data.
     * Resets the current page to the first page.
     */
    private void clearFilter() {
        currentPage = 0;
        filteredData = data;
    }

    /**
     * Moves to the next page if another page is available.
     */
    private void nextPage() {
        if (currentPage + 1 < getTotalPages()) {
            currentPage++;
        }
    }

    /**
     * Moves to the previous page if the current page is not the first one.
     */
    private void previousPage() {
        if (currentPage > 0) {
            currentPage--;
        }
    }

    /**
     * Prompts the user to enter a search term and filters the table data.
     *
     * @param scanner the scanner used to read the search term
     */
    private void promptSearch(Scanner scanner) {
        System.out.println("Entrez votre recherche: ");
        filterData(scanner.next());
    }


}
