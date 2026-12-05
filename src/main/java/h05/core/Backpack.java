package h05.core;

import h05.worlds.collecting.items.trash.Collectible;

public interface Backpack {
    boolean addItems(Item...items);
    boolean removeItem(Item item);
    Item[] getItems();

    int MAX_WEIGHT_CAPACITY =42;

    default int getCurrentWeight(){
        int weight=0;
        for(int i=0;i< getItems().length;i++){
            if(getItems()[i]instanceof Collectible){
                weight+=((Collectible)getItems()[i]).getWeight();
            }
        }
        return weight;
    }
    default boolean hasWeightCapacityFor(Item... items){
        int newWeight = 0;
        for(int i = 0; i < items.length; i++){      // (A) loop over what array?
            if(items[i] instanceof Collectible){     // (B) same array as (A)
                newWeight += ((Collectible)items[i]).getWeight();   // (C) same array
            }
        }
        return getCurrentWeight() + newWeight <= MAX_WEIGHT_CAPACITY;
    }
}
