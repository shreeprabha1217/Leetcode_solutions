class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
      Map<String,String> name=new HashMap<>();
      Map<String,Set<String>> graph=new HashMap<>();
      for(List<String> account:accounts){
        String userName=account.get(0);
        for(int i=1;i<account.size();i++){
            if(!graph.containsKey(account.get(i))){
                graph.put(account.get(i),new HashSet<>());
            }
            name.put(account.get(i),userName);
            if(i==1) continue;
            graph.get(account.get(i)).add(account.get(i-1));
            graph.get(account.get(i-1)).add(account.get(i));
        }
      }
        List<List<String>> res=new LinkedList<>();
        Set<String> visited=new HashSet<>();
        for(String email:name.keySet()){
            List<String> l=new LinkedList<>();
            if(visited.add(email)){
                dfs(graph,email,visited,l);
                Collections.sort(l);
                l.add(0,name.get(email));
                res.add(l);
            }
        }
        return res;
      }
    public void dfs(Map<String,Set<String>> graph,String email,Set<String> visited,List<String> l){
        l.add(email);
        for(String next:graph.get(email)){
            if(visited.add(next)){
                dfs(graph,next,visited,l);    
            }
        }
    }
}
