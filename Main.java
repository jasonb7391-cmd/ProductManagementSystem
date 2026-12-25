public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Phone");
        products[0].setCategory("Electronics");
        products[0].setPrice(200000);

        products[1] = new Product("Table", "Furniture", 40000);

        products[2] = new Product();
        products[2].setName("Pen");
        products[2].setCategory("Stationery");
        products[2].setPrice(300);

        products[3] = new Product("Keyboard", "Electronics", 15000);

        products[4] = new Product("Bag", "Accessories", 12000);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].toString());
        }

        System.out.println();
        System.out.println("Test getters:");
        System.out.println(products[0].getId());
        System.out.println(products[0].getName());
        System.out.println(products[0].getCategory());
        System.out.println(products[0].getPrice());
    }
}
