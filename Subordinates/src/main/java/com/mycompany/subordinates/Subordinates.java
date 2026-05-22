import java.io.*;
import java.util.*;

public class Subordinates {

    static ArrayList<Integer>[] tree;
    static int[] subordinates;

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        tree = new ArrayList[n + 1];
        subordinates = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            tree[i] = new ArrayList<>();
        }

        String[] input = br.readLine().split(" ");

        for (int i = 2; i <= n; i++) {
            int boss = Integer.parseInt(input[i - 2]);
            tree[boss].add(i);
        }

        // DFS iterativo (postorden)
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> order = new Stack<>();

        stack.push(1);

        while (!stack.isEmpty()) {
            int node = stack.pop();
            order.push(node);

            for (int child : tree[node]) {
                stack.push(child);
            }
        }

        // procesar en postorden
        while (!order.isEmpty()) {
            int node = order.pop();

            for (int child : tree[node]) {
                subordinates[node] += subordinates[child] + 1;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(subordinates[i]).append(" ");
        }

        System.out.println(sb);
    }
}
