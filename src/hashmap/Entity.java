package hashmap;

public class Entity<K,V> {
    K key;
    V value;

    public Entity(K key, V value) {
        this.value = value;
        this.key = key;
    }
    @Override
    public String toString(){
        return this.key+"="+this.value;
    }
}
