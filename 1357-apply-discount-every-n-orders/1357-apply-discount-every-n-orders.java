class Cashier {
    int a=0;
    int n,discount;
    HashMap<Integer,Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<products.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        a++;
        double sum=0;
        for(int i=0;i<amount.length;i++){
            sum+=(map.get(product[i])*amount[i]);
        }
        if(a%n==0) sum = sum - (sum * discount / 100.0);
        return sum;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */