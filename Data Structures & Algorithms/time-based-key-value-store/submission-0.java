class TimeMap {
    Map<String, Map<Integer, String>> map;
    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        if (map.containsKey(key)){
            map.get(key).put(timestamp, value);
        }else{
            Map<Integer,String> innerMap = new HashMap<>();
            innerMap.put(timestamp,value);
            map.put(key,innerMap);
        }
    }

    public String get(String key, int timestamp) {
        if (!map.containsKey(key)){ return "";
        }else{
            Map<Integer, String> valueMap = map.get(key);
            int maxKey=-1;
            for (Integer keys: valueMap.keySet()){
                if(keys<=timestamp) maxKey= Math.max(maxKey,keys);
            } if (maxKey==-1) return "";
            return valueMap.get(maxKey);
        }
    }
}
