package com.volvo.vehicle.domain.model.objectvalue;

import java.util.List;

public record PagedResult<T>(
    List<T> content,
    int page,
    int pageSize,
    long totalElements,
    int totalPages,
    boolean hasNext,
    boolean hasPrevious
) {
  public PagedResult(List<T> content, int page, int pageSize, long totalElements) {
    this(
        content,
        page,
        pageSize,
        totalElements,
        (int) Math.ceil((double) totalElements / pageSize),
        (long) (page + 1) * pageSize < totalElements,
        page > 0
    );
  }

}
