class TimeMap {
    private final Map<String, ValueHistory> entries;

    public TimeMap() {
        this.entries = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        ValueHistory h = entries.computeIfAbsent(key, k -> new ValueHistory());
        h.set(value, timestamp);
    }
    
    public String get(String key, int timestamp) {
        ValueHistory h = entries.get(key);
        return h == null ? "" : h.get(timestamp);
    }

    private static final class ValueHistory {
        private final List<String> values = new ArrayList<>();
        private final List<Integer> times = new ArrayList<>();

        void set(String value, int timestamp) {
            values.add(value);
            times.add(timestamp);
        }

        String get(int timestamp) {
            if (times.isEmpty() || timestamp < times.get(0)) {
                return "";
            }

            int l = 0;
            int r = times.size() - 1;
            if (timestamp >= times.get(r)) {
                return values.get(r);
            }

            while (l <= r) {
                int m = l + (r - l) / 2;
                int t = times.get(m);

                if (timestamp < t) {
                    r = m - 1;
                } else { // timestamp >= t
                    l = m + 1;
                }
            }

            return values.get(r);
        }
    }
}
