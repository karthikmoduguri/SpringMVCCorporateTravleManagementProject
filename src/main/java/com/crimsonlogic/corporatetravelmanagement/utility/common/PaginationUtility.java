package com.crimsonlogic.corporatetravelmanagement.utility.common;

import java.util.Collections;
import java.util.List;

public final class PaginationUtility {

    private PaginationUtility() {
    }

    // =========================================================
    // TOTAL PAGES
    // =========================================================

    public static int getTotalPages(
            int totalRecords,
            int pageSize) {

        if (totalRecords <= 0 ||
                pageSize <= 0) {

            return 0;
        }

        return (totalRecords + pageSize - 1)
                / pageSize;
    }


    // =========================================================
    // GET PAGE
    // =========================================================

    public static <T> List<T> getPage(
            List<T> data,
            int pageNumber,
            int pageSize) {

        if (data == null ||
                data.isEmpty() ||
                pageNumber <= 0 ||
                pageSize <= 0) {

            return Collections.emptyList();
        }

        int fromIndex =
                (pageNumber - 1) * pageSize;

        if (fromIndex >= data.size()) {

            return Collections.emptyList();
        }

        int toIndex =
                Math.min(
                        fromIndex + pageSize,
                        data.size()
                );

        return data.subList(
                fromIndex,
                toIndex
        );
    }


    // =========================================================
    // CHECK PAGE
    // =========================================================

    public static boolean isValidPage(
            int pageNumber,
            int totalPages) {

        return pageNumber >= 1 &&
                pageNumber <= totalPages;
    }
}