public class Store {
    private String storeName;
    private Product[] products;
    private int[] soldCount;
    private int productCount;

    Store(String storeName, int capacity){
        this.storeName = storeName;
        products = new Product[capacity];
        soldCount = new int[capacity];
        productCount = 0;
    }

    public boolean addProduct(Product product){
        if(product == null || productCount == products.length)
            return false;

        if(findProductIndex(product.getId()) != -1)
            return false;

        products[productCount] = product;
        productCount++;
        return true;
    }

    public int findProductIndex(int id){
        int index = -1;
        int i = 0;

        while(i < productCount){
            if(products[i].getId() == id){
                index = i;
                break;
            }
            i++;
        }

        return index;
    }

    public boolean sellProduct(int id, int quantity){
        int index = findProductIndex(id);
        if(index == -1)
            return false;
        if(products[index].sell(quantity)){
            soldCount[index] += quantity;
            return true;
        }

        return false;
    }

    public void printAvailableProducts(){
        for(int i=0; i<productCount; i++){
            if(products[i].getStock() == 0)
                continue;
        }
    }

    public void printSalesReport(){
        System.out.println(storeName);

        for(int i = 0; i < productCount; i++){
            System.out.println(products[i].getName() + ": " + soldCount[i]);
        }
    }

    public int getTotalUnitsSold(){
        int sum = 0;

        for(int i = 0; i < productCount; i++){
            sum += soldCount[i];
        }

        return sum;
    }
}
