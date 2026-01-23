import java.util.*;
class BFS_DFS{
    public static void main(String[] args){
        Map<Integer,List<Integer>> adj = new HashMap<>();
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        list1.add(2);list1.add(3);
        list2.add(4);list2.add(5);
        adj.put(1,list1);adj.put(2,list2);
        adj.put(3,new ArrayList<>());adj.put(4,new ArrayList<>());adj.put(5,new ArrayList<>());

        dfs(adj,1,5);
        System.out.println();
        bfs(adj,1,5);
    }
    static void dfs(Map<Integer,List<Integer>> adj,int src, int nodes){
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[nodes+1];
        stack.push(src);
        visited[src]=true;
        while(!stack.isEmpty()){
            int curr = stack.pop();
            System.out.print(curr + " ");
            for(int ng : adj.get(curr)){
                if(!visited[ng]){
                stack.push(ng);
                visited[ng]=true;
                }
            }
        }
    }
    static void bfs(Map<Integer,List<Integer>> adj,int src,int nodes){
        Queue<Integer> queue = new LinkedList<>();
        boolean[] visited = new boolean[nodes+1];
        queue.offer(src);
        visited[src]=true;
        while(!queue.isEmpty()){
            int curr = queue.poll();
            System.out.print(curr + " ");
            for(int ng : adj.get(curr)){
                if(!visited[ng]){
                queue.offer(ng);
                visited[ng]=true;
                }
            }
        }


    }
}