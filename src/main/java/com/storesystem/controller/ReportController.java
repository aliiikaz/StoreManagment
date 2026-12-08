package com.storesystem.controller;

import com.storesystem.service.ReportService;
import com.storesystem.view.ReportPanel;

public class ReportController {

    private ReportPanel view;
    private ReportService service = new ReportService();

    public ReportController(ReportPanel view) {
        this.view = view;

        view.getRefreshBtn().addActionListener(e -> loadReport());

        loadReport();
    }

    private void loadReport() {
        long totalRevenue = service.calculateTotalRevenue();
        int orderCount = service.getTotalOrderCount();
        long avgValue = service.getAverageOrderValue();

        view.setTotalRevenue(totalRevenue);
        view.setOrderCount(orderCount);
        view.setAverageOrderValue(avgValue);
    }
}