package com.crimsonlogic.corporatetravelmanagement.utility.common;

import java.util.List;

public final class TablePrinter {

    private TablePrinter() {
    }

    // =========================================================
    // GENERIC TABLE
    // =========================================================

    public static void printTable(
            String title,
            String[] headers,
            List<String[]> rows) {

        if (rows == null || rows.isEmpty()) {

            System.out.println(
                    "\nNo records available."
            );

            return;
        }

        if (headers == null ||
                headers.length == 0) {

            return;
        }

        System.out.println();
        System.out.println(
                "================ " +
                        title +
                        " ================"
        );

        int columnCount = headers.length;

        int[] widths =
                calculateColumnWidths(
                        headers,
                        rows
                );

        printSeparator(widths);

        printRow(headers, widths);

        printSeparator(widths);

        for (String[] row : rows) {

            printRow(row, widths);
        }

        printSeparator(widths);
    }


    // =========================================================
    // CALCULATE COLUMN WIDTHS
    // =========================================================

    private static int[] calculateColumnWidths(
            String[] headers,
            List<String[]> rows) {

        int[] widths =
                new int[headers.length];

        // Header width
        for (int i = 0;
             i < headers.length;
             i++) {

            widths[i] =
                    headers[i] != null
                            ? headers[i].length()
                            : 0;
        }

        // Data width
        for (String[] row : rows) {

            if (row == null) {
                continue;
            }

            for (int i = 0;
                 i < Math.min(
                         row.length,
                         widths.length);
                 i++) {

                String value =
                        row[i] == null
                                ? ""
                                : row[i];

                widths[i] =
                        Math.max(
                                widths[i],
                                value.length()
                        );
            }
        }

        return widths;
    }


    // =========================================================
    // PRINT ROW
    // =========================================================

    private static void printRow(
            String[] row,
            int[] widths) {

        System.out.print("| ");

        for (int i = 0;
             i < widths.length;
             i++) {

            String value = "";

            if (row != null &&
                    i < row.length &&
                    row[i] != null) {

                value = row[i];
            }

            System.out.printf(
                    "%-" + widths[i] + "s",
                    value
            );

            System.out.print(" | ");
        }

        System.out.println();
    }


    // =========================================================
    // PRINT SEPARATOR
    // =========================================================

    private static void printSeparator(
            int[] widths) {

        System.out.print("+");

        for (int width : widths) {

            System.out.print("-".repeat(
                    width + 2
            ));

            System.out.print("+");
        }

        System.out.println();
    }


    // =========================================================
    // PAGE INFORMATION
    // =========================================================

    public static void printPageInfo(
            int currentPage,
            int totalPages) {

        System.out.println();

        System.out.println(
                "Page " +
                        currentPage +
                        " of " +
                        totalPages
        );
    }
}