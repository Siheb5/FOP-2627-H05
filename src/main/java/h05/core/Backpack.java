package h05.core;

public interface Backpack {
    boolean addItems(Item...items);
    boolean removeItem(Item item);
    Item[] getItems();
}
