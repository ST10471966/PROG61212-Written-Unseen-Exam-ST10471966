package Question1;

public class PrintProduct {
    
    public void PrintTotalProductSales (IProduct product){
        System.out.println("TOTAL Report Sales: " + product.GetTotalProductsSold());
    }
    
    public void PrintAverageProductSales(IProduct product){
        System.out.println("AVERAGE PRODUCT SALES:" + String.format("%.0f", product.GetAverageProductSold()));
    }
    
    public void PrintMostPopularProduct(IProduct product){
        System.out.println("MOST POPULAR PRODUCT: " + product.GetMostPopularProduct());
    }
}
