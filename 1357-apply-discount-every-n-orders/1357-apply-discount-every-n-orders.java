class Cashier {
    int n, discount, count = 0;
    Map<Integer, Integer> priceOf = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) priceOf.put(products[i], prices[i]);
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;
        for (int i = 0; i < product.length; i++) total += priceOf.get(product[i]) * amount[i];
        if (++count % n == 0) total = total * (100 - discount) / 100.0;
        return total;
    }
}