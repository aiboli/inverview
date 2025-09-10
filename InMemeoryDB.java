import java.util.*;

public class InMemeoryDB {

    public class Pair<K, V> {
    public final K first;
    public final V second;

    public Pair(K first, V second) {
        this.first = first;
        this.second = second;
    }
}

    Map<String, Map<String, String>> table;

    public InMemeoryDB() {
       table = new HashMap<>();
    }   

    public boolean set(String key, String field, String value) {
        if (table.containsKey(key)) {
            if (!table.get(key).containsKey(field)) {
                table.put(key, new HashMap<>());
            }
            table.get(key).put(field, value);
        } else {
            table.put(key, new HashMap<>());
            table.get(key).put(field, value);
        }
        return true;
    }

    public String get(String key, String field) {
        if (!table.containsKey(key) || !table.get(key).containsKey(field)) {
            return null;
        }
        return table.get(key).get(field);
    }

    public boolean delete(String key, String field) {
        if (!table.containsKey(key) || !table.get(key).containsKey(field)) {
            return false;
        }
        return table.get(key).remove(field) != null;
    }

    public List<Pair<String, String>> scan(String key) {
        if (!table.containsKey(key)) {
            return Collections.emptyList();
        }
        List<Pair<String, String>> result = new ArrayList<>();
        for (Map.Entry<String, String> entry : table.get(key).entrySet()) {
            result.add(new Pair<>(entry.getKey(), entry.getValue()));
        }
        Collections.sort(result, new Comparator<Pair<String, String>>() {
            public int compare(Pair<String, String> p1, Pair<String, String> p2) {
                if (p1.first.equals(p2.first)) {
                    return p1.second.compareTo(p2.second);
                }
                return p1.first.compareTo(p2.first);
            }
        });
        return result;
    }
}