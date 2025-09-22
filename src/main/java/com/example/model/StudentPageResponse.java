package com.example.model;

import java.util.List;

public class StudentPageResponse {
    private List<Student> content;
    private int currentPage;
    private int totalPages;
    private long totalElements;
    private int pageSize;
    private String sortField;
    private String sortDir;

    // Constructor
    public StudentPageResponse(List<Student> content, int currentPage, int totalPages,
                               long totalElements, int pageSize, String sortField, String sortDir) {
        this.content = content;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
        this.totalElements = totalElements;
        this.pageSize = pageSize;
        this.sortField = sortField;
        this.sortDir = sortDir;
    }

    // Getters and setters
    public List<Student> getContent() { return content; }
    public int getCurrentPage() { return currentPage; }
    public int getTotalPages() { return totalPages; }
    public long getTotalElements() { return totalElements; }
    public int getPageSize() { return pageSize; }
    public String getSortField() { return sortField; }
    public String getSortDir() { return sortDir; }
}

