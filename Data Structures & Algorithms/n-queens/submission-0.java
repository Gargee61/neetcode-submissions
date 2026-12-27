class Solution {
    List<List<String>> sol;
    List<String> subset;
    Map<Integer, String> map;
    Map<String, Integer> mapReverse;
    public List<List<String>> solveNQueens(int n) {
        sol = new ArrayList<>();
        subset = new ArrayList<>();
        map = new HashMap<>();
        mapReverse = new HashMap<>();
        String a = "";

        int j = 0;
        while (j < n) {
            a += ".";
            j++;
        }

        for (int i = 0; i < n; i++) {
            String s = a;
            StringBuilder sb = new StringBuilder(s);
            sb.setCharAt(i, 'Q');
            map.put(i, sb.toString());
            mapReverse.put(sb.toString(), i);
        }

        dfs(0);

        return sol;
    }
    
    private void dfs(int index) {
        if (index >= map.size()) {
            sol.add(new ArrayList<>(subset));
            return;
        }

        for (int i = 0; i < map.size(); i++) {
            if(!check(i)){
                continue;
            }
            subset.add(map.get(i));
            dfs(index + 1);
            subset.remove(subset.size()-1);
        }
    }

    private boolean check(int target){
        boolean sol = true;
        String placement = map.get(target);
        // check...

        // vertical
        for(int i = 0; i < subset.size(); i++){
            if(subset.get(i).equals(placement)){
                return false;
            }
        }
        // diagonal
        for(int i = 0; i < subset.size(); i++){
            String nLeft = map.getOrDefault(mapReverse.get(subset.get(i)) - (subset.size() - i), "");
            String nRight = map.getOrDefault(mapReverse.get(subset.get(i)) + (subset.size() - i), "");
            if(placement.equals(nLeft) || placement.equals(nRight)){
                return false;
            }
        }

        return sol;
        
    }
}
