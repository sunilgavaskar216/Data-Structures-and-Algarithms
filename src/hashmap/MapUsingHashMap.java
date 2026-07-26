package hashmap;

public class MapUsingHashMap<K,V> {
    Entity<K,V>[] entities;
    int size;

    @SuppressWarnings("unchecked")
    public MapUsingHashMap(int size){
        this.entities=new Entity[size];
        this.size=size;
    }
    @Override
    public String toString(){
        StringBuilder str = new StringBuilder();
        str.append("{");
        for(Entity<K,V> entity:this.entities){
            if(entity!=null){
                str.append(entity).append(", ");
            }
        }
        if(str.length() >2){
            str.delete(str.length()-2,str.length());
        }
        str.append("}");
        return str.toString();
    }
    public void put(K key,V value){
        int hash = key.hashCode();
        int index = hash % this.entities.length;

        if(this.entities[index] != null){
            this.entities[index].value=value;
        }
        this.entities[index]= new Entity<K,V>(key, value);
    }

    private int getIndex(K key){
        int hash = key.hashCode();
        return hash % this.size;
    }
    public Entity<K,V> get(Integer key){
        int hash = key.hashCode();
        int index = hash % this.entities.length;
        if(this.entities[index] != null){
            return this.entities[index];
        }
        return null;
    }
    public void remove(K key){
        int index=getIndex(key);
        if(this.entities[index] != null){
            this.entities[index]=null;
        }
    }

    public static void main(String[] args) {
        MapUsingHashMap<Integer,String> map = new MapUsingHashMap<>(16);
        map.put(1,"Sunil");
        map.put(2,"Malli");
        map.put(3,"Vijay");
        map.put(4,"Veeresh");

        System.out.println(map);
        System.out.println(map.get(3));
        map.remove(2);
        System.out.println(map);

    }
}
