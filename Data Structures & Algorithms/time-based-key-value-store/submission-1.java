class TimeMap {
    Map<String, List<Pair<Integer, String>>> map;
    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        if (map.containsKey(key)) {
            map.get(key).add(new Pair(timestamp, value));
        } else {
            List<Pair<Integer, String>> innerList = new ArrayList<>();
            innerList.add(new Pair(timestamp, value));
            map.put(key, innerList);
        }
    }

    public String get(String key, int timestamp) {
        String ans="";
        if (!map.containsKey(key)) {
            return "";
        } else {
            List<Pair<Integer, String>> innerList = map.get(key);
            int left = 0, right = innerList.size() - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (innerList.get(mid).getKey() <= timestamp){
                    ans = innerList.get(mid).getValue();
                    left = mid + 1;
                    }
                else
                    right = mid - 1;
            }
        }
        return ans;
    }
}
