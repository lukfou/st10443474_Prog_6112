/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.st10443474.productsales;

/**
 *
 * @author lukef
 */
public class ST10443474ProductSales {
    public static void main(String[] args) {
        // Product sales data
        int[][] productSales = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };

        // Create an instance of ProductSales implementing Product interface
        Product sales = new ProductSales();

        int total = sales.TotalSales(productSales);
        double average = sales.AverageSales(productSales);
        int max = sales.Maxsale(productSales);
        int min = sales.MinSale(productSales);

        // Display report
        System.out.println("=== PRODUCT SALES REPORT ===\n");
        System.out.println("Year 1: Q1=300, Q2=150, Q3=700");
        System.out.println("Year 2: Q1=250, Q2=200, Q3=600\n");

        System.out.println("Total Sales   : " + total);
        System.out.printf("Average Sales : %.2f%n", average);
        System.out.println("Maximum Sale  : " + max);
        System.out.println("Minimum Sale  : " + min);
    }
}
