public class Main {
    public static void main(String[] args) {
        Store store = new Store("My Store", 3);

        Product notebook = new Product("Notebook", 12.5, 3);
        Product pen = new Product("Pen", 4.0, 2);
        Product bottle = new Product("Bottle", 30.0, 0);

        System.out.println("Adding products:");
        if(store.addProduct(notebook))
            System.out.println("Notebook added successfully");
        else
            System.out.println("Failed to add Notebook");

        if(store.addProduct(pen))
            System.out.println("Pen added successfully");
        else
            System.out.println("Failed to add Pen");

        if(store.addProduct(bottle))
            System.out.println("Bottle added successfully");
        else
            System.out.println("Failed to add Bottle");

        Product extra = new Product("Ruler", 7.0, 5);
        if(store.addProduct(extra))
            System.out.println("Ruler added successfully");
        else
            System.out.println("Failed to add Ruler (store is full)");

        System.out.println();
        System.out.println("Selling products:");
        if(store.sellProduct(notebook.getId(), 2))
            System.out.println("Sold 2 Notebooks successfully");
        else
            System.out.println("Failed to sell 2 Notebooks");

        if(store.sellProduct(pen.getId(), 3))
            System.out.println("Sold 3 Pens successfully");
        else
            System.out.println("Failed to sell 3 Pens (not enough stock)");

        if(store.sellProduct(pen.getId(), 2))
            System.out.println("Sold 2 Pens successfully");
        else
            System.out.println("Failed to sell 2 Pens");

        System.out.println();
        System.out.println("Changing price:");
        System.out.println("Pen price before: " + pen.getPrice());
        if(pen.setPrice(-5))
            System.out.println("Price changed successfully");
        else
            System.out.println("Failed to change price (invalid price)");
        System.out.println("Pen price after: " + pen.getPrice());

        System.out.println();
        System.out.println("Stock left:");
        System.out.println("Notebook: " + notebook.getStock());
        System.out.println("Pen: " + pen.getStock());

        System.out.println();
        System.out.println("Available products:");
        store.printAvailableProducts();

        System.out.println();
        System.out.println("Sales report:");
        store.printSalesReport();
        System.out.println("Total units sold: " + store.getTotalUnitsSold());

        System.out.println();
        System.out.println("Product ids:");
        System.out.println("Notebook: " + notebook.getId());
        System.out.println("Pen: " + pen.getId());
        System.out.println("Bottle: " + bottle.getId());
        System.out.println("Ruler: " + extra.getId());
        System.out.println("Next id: " + Product.getNextId());
    }

}