import java.util.*;

class StockSpanner {

    ArrayList<Integer> price;

    public StockSpanner() {
        price = new ArrayList<>();
    }

    public int next(int p) {
        price.add(p);
        int i = price.size() - 1;
        int span = 1;
        for (int j = i - 1; j >= 0; j--) {
            if (price.get(j) > price.get(i)) {
                break;
            }
            span++;
        }
        return span;
    }
}