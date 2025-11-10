/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ST10443474;

/**
 *
 * @author lukef
 */
public class ProductSales {

  
    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int[][] productSales = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };

        ProductSales ps = new ProductSales();
        int expectedTotal = 2200; // 300+150+700+250+200+600
        int actualTotal = ps.TotalSales(productSales);

        assertEquals("Total sales calculation should return 2200", expectedTotal, actualTotal);
    }

   
    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        int[][] productSales = {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };

        ProductSales ps = new ProductSales();
        double expectedAverage = 2200.0 / 6.0; // total / number of quarters
        double actualAverage = ps.AverageSales(productSales);

        // floating point delta
        assertEquals("Average sales calculation should match expected value",
                     expectedAverage, actualAverage, 0.0001);
    }
}
