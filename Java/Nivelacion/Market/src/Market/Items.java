package Market;

class Item {
    public String name;
    public int price;

    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

public class Items {
    public Item[] productos;
    private int count;

    public Items() {
        this.productos = new Item[10];
        this.count = 0;
    }

    public void mostar() {
        System.out.println("\nProductos: ");
        for (int i = 0; i < count; i++) {
            System.out.println(productos[i].name + " - $" + productos[i].price);
        }
    }

    public void add(String name, int price) {
        if (count == productos.length) {
            Item[] newProductos = new Item[productos.length * 2];

            productos = newProductos;
        }
        this.productos[count] = new Item(name, price);
        count++;
    }
}
