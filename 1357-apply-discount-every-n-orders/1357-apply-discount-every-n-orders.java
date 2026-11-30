import java.util.*;
class Cashier
 {
    int n,discount,count;
    HashMap<Integer, Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices)
     {
        this.n=n;
        this.discount=discount;
        this.count=0;
        map = new HashMap<>();
        for (int i=0;i<products.length;i++) 
        {
            map.put(products[i], prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) 
    {
        count++;
        double total = 0;
        for (int i = 0; i < product.length; i++) 
        {
            total+=(double)map.get(product[i])*amount[i];
        }
        if (count%n==0) 
        {
            total=total-(total*discount/100.0);
        }
        return total;
    }
}