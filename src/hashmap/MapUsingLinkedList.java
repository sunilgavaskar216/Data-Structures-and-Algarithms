package hashmap;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Optional;

public class MapUsingLinkedList<K, V> {

    ArrayList<LinkedList<Entity<K, V>>> list;
    int size = 0;
    float loadFactor = 0.75f;

    public MapUsingLinkedList() {
        this.list = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            this.list.add(new LinkedList<>());
        }
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append("{");
        for (LinkedList<Entity<K, V>> entities : list) {
            for (Entity<K, V> entity : entities) {
                if (entity != null) {
                    str.append(entity.key);
                    str.append("=");
                    str.append(entity.value);
                    str.append(",");
                }
            }
        }
        if (str.length() > 1) {
            str.deleteCharAt(str.length() - 1);
        }
        str.append("}");
        return str.toString();
    }

    private int getIndex(K key) {
        int hash = key.hashCode();
        return Math.abs(hash % this.list.size());
    }

    public Entity<K, V> get(K key) {
        int index = getIndex(key);
        return this.list.get(index).stream().filter(ele -> ele.key.equals(key)).findAny().orElse(null);
    }

    public V getValue(K key) {
        int index = getIndex(key);
        Optional<Entity<K, V>> entity = this.list.get(index).stream().filter(ele -> ele.key.equals(key)).findAny();
        return entity.map(kvEntity -> kvEntity.value).orElse(null);
    }

    public void put(K key, V value) {
        int index = getIndex(key);
        if (!this.list.get(index).isEmpty() && this.list.get(index).stream().anyMatch(ele -> ele.key.equals(key))) {
            this.list.get(index).forEach(ele -> {
                if (ele.key.equals(key)) {
                    ele.value = value;
                }
            });
            return;
        }
        this.list.get(index).add(new Entity<>(key, value));
        size++;
        if ((float) size / this.list.size() > loadFactor) {
            reHash();
        }
    }

    private void reHash() {
        ArrayList<LinkedList<Entity<K, V>>> old = list;
        list = new ArrayList<>();
        size = 0;
        for (int i = 0; i < 2 * old.size(); i++) {
            list.add(new LinkedList<>());
        }
        for (LinkedList<Entity<K, V>> entities : old) {
            for (Entity<K, V> entity : entities) {
                put(entity.key, entity.value);
            }
        }
    }

    public boolean remove(K key) {
        int index = getIndex(key);
        if (!this.list.get(index).isEmpty()) {
            boolean removed = this.list.get(index).removeIf(ele -> ele.key.equals(key));
            if (removed) {
                size--;
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public boolean containsKey(K key) {
        int index = getIndex(key);
        for (Entity<K, V> entity : this.list.get(index)) {
            if (entity.key.equals(key)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        MapUsingLinkedList<String, String> map = new MapUsingLinkedList<>();

        // ✅ Put some values
        map.put("Sunil", "Developer");
        map.put("1", "One");
        map.put("FB", "ValueForFB");
        map.put("Ea", "ValueForEa"); // Will collide with "FB" due to hash collision
        map.put("Test", "Value1");
        map.put("Another", "Value2");

        System.out.println("Map after inserts: " + map);

        // ✅ Get values
        System.out.println("Get Sunil: " + map.get("Sunil"));
        System.out.println("Get FB: " + map.get("FB"));
        System.out.println("Get Ea: " + map.get("Ea"));
        System.out.println("Get NonExisting: " + map.get("Nothing"));

        // ✅ Contains key check
        System.out.println("Contains 'Sunil'? " + map.containsKey("Sunil"));
        System.out.println("Contains 'Nothing'? " + map.containsKey("Nothing"));

        // ✅ Update an existing key
        map.put("Sunil", "Senior Developer");
        System.out.println("After updating Sunil: " + map);

        // ✅ Remove a key
        boolean removed = map.remove("Sunil");
        System.out.println("Removed Sunil? " + removed);
        System.out.println("After removal: " + map);

        System.out.println(map.getValue("Ea"));

    }
}
