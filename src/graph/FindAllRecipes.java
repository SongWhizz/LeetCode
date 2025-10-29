package graph;

import java.util.*;

public class FindAllRecipes {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies){
        int n = recipes.length;
        HashMap<String, Integer> inDegree = new HashMap<>();
        HashMap<String, List<String>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (String ingredient : ingredients.get(i)) {
                if (!map.containsKey(ingredient)){
                    map.put(ingredient, new ArrayList<>());
                }
                map.get(ingredient).add(recipes[i]);
                inDegree.merge(recipes[i], 1, Integer::sum);
            }
        }

        Queue<String> queue = new ArrayDeque<>();
        for (String supply : supplies) {
            queue.offer(supply);
        }
        while (!queue.isEmpty()){
            String supplyIngredient = queue.poll();
            if (map.get(supplyIngredient) == null){
                continue;
            }
            List<String> next = map.get(supplyIngredient);
            for (String s : next) {
                if (inDegree.merge(s, -1, Integer::sum) == 0){
                    queue.add(s);
                }
            }
        }

        List<String> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree.getOrDefault(recipes[i], 0) == 0){
                ans.add(recipes[i]);
            }
        }
        return ans;
    }
}
