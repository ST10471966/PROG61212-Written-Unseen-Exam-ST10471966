package Question1;

public class Product implements IProduct {
    
    private String[] products;
    private int[][] sales;
    
    public Product(String[] products, int[][] sales){
        this.products = products;
        this.sales = sales;
    }
    
    @Override
    public int GetTotalProductsSold(){
        int total = 0;
        for(int i = 0; i < sales.length; i++){
            for (int j = 0; j < sales[i].length; j++){
                total += sales[i][j];
            }
        }
        return total;
    }
    
    // 153 / 9 entries = 17
    @Override
    public double GetAverageProductSold(){
        int count = 0; 
        for (int i = 0; i < sales.length; i++){
            count += sales[i].length;
        }
        return (double) GetTotalProductsSold()/ count;
    }
    
    // Matches the sample: Cozy Nights Monarch(25)
    @Override
    public String GetMostPopularProduct() {
        int maxRow = 0;
        int maxValue = sales[0][0];
        for (int i = 0; i < sales.length; i++){
            for (int j = 0; j < sales[i].length; j++){
                if (sales[i][j] > maxValue){
                    maxValue = sales[i][j];
                    maxRow = i;
                }
            }
        }
        return products[maxRow] + "(" + maxValue + ")";
    }
}
