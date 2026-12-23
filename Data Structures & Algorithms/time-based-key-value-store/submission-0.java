class TimeMap {

    record Entry(String value, int timestamp) {}

    Map<String, List<Entry>> store;

    public TimeMap() {
        store = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        Entry entry = new Entry(value, timestamp);
        store.computeIfAbsent(key, k -> new ArrayList<>()).add(entry);
    }
    
    public String get(String key, int timestamp) {
        List<Entry> entries = store.get(key);
        if (entries == null) {
            return "";
        }

        String result = "";
        for (int i = entries.size() - 1; i >= 0; i--) {
            Entry e = entries.get(i);
            if (e.timestamp <= timestamp) {
                result = e.value;
                break;
            }
        }

        return result;
    }
}
