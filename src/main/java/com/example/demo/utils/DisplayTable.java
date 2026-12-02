package com.example.demo.utils;

import com.example.demo.exception.EmptyArrayException;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Class to display a table
 *
 * @param <T>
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
     * Current page
     */
    private int currentPage = 0;

    /**
     * Custom action
     */
    private List<Actions> currentAction = new ArrayList<>();

    /**
     * Custom action
     */
    private List<Actions> customAction = new ArrayList<>();

    /**
     * Is the table showing
     */
    private boolean isCurrentlyShowing;

    /**
     * Constructor by an array
     *
     * @param data
     */
    public DisplayTable(T[] data) {
        this.data = java.util.Arrays.asList(data);
        filteredData = this.data;
    }

    /**
     * Constructor by an list
     *
     * @param data
     */
    public DisplayTable(List<T> data) {
        this.data = data;
        filteredData = this.data;
    }

    /**
     * Add custom actions to the base Action
     *
     * @param action
     */
    public void setActions(List<Actions> action) {
        this.customAction = action;
    }

    /**
     * update the data
     */
    public void update(List<T> data) {
        this.data = data;
        filteredData = this.data;
        currentPage = 0;
    }

    /**
     * Do a search in the data
     *
     * @param search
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
     * Get the total number of page
     *
     * @return
     */
    protected int getTotalPages() {
        return (int) Math.ceil((double) filteredData.size() / itemsPerPage);
    }

    /**
     * Return the size by columns (number of char)
     *
     * @return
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
     * Return the data of the page
     *
     * @return
     */
    protected List<T> getCurrentPageData() {
        return filteredData.subList(currentPage * itemsPerPage, Math.min((currentPage + 1) * itemsPerPage, filteredData.size()));
    }

    /**
     * Display the table header and content
     *
     * @throws EmptyArrayException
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
     * Display the table and choices
     *
     * @param scanner
     * @param text
     * @return
     * @throws EmptyArrayException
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
     * Display choices
     *
     * @param text
     * @throws EmptyArrayException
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
     * Stop showing the table
     */
    private void stopShowing() {
        isCurrentlyShowing = false;
    }

    /**
     * Handle the choice
     *
     * @param choice
     * @return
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
     * Reset the search
     */
    private void clearFilter() {
        currentPage = 0;
        filteredData = data;
    }

    /**
     * Go to the next page
     */
    private void nextPage() {
        if (currentPage + 1 < getTotalPages()) {
            currentPage++;
        }
    }

    /**
     * Go to the previous page
     */
    private void previousPage() {
        if (currentPage > 0) {
            currentPage--;
        }
    }

    /**
     * Do a search
     *
     * @param scanner
     */
    private void promptSearch(Scanner scanner) {
        System.out.println("Entrez votre recherche: ");
        filterData(scanner.next());
    }


}
