package graph;

import java.util.*;

public class AccountMerge {
    public List<List<String>> accountMerge(List<List<String>> accounts){
        Map<String, List<Integer>> emailToIdx = new HashMap<>();
        for (int i = 0; i < accounts.size(); i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String email = accounts.get(i).get(j);
                if (!emailToIdx.containsKey(email)){
                    emailToIdx.put(email, new ArrayList<>());
                }
                emailToIdx.get(email).add(i);
            }
        }

        List<List<String>> ans = new ArrayList<>();
        boolean[] vis = new boolean[accounts.size()];
        Set<String> emailSet = new HashSet<>();
        for (int i = 0; i < accounts.size(); i++) {
            if (vis[i]){
                continue;
            }
            emailSet.clear();
            dfs(i, accounts, emailToIdx, vis, emailSet);

            List<String> res = new ArrayList<>(emailSet);
            Collections.sort(res);
            res.add(0, accounts.get(i).get(0));

            ans.add(res);
        }
        return ans;
    }

    private void dfs(int i, List<List<String>> accounts, Map<String, List<Integer>> emailToIdx, boolean[] vis, Set<String> emailSet) {
        vis[i]=true;
        for (int k = 1; k < accounts.get(i).size(); k++) {
            String email = accounts.get(i).get(k);
            if (emailSet.contains(email)){
                continue;
            }
            emailSet.add(email);
            for (int j : emailToIdx.get(email)) {
                if (!vis[j]){
                    dfs(j, accounts, emailToIdx, vis, emailSet);
                }
            }
        }
    }
}
