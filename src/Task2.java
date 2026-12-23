import java.util.*;


//To be honest, I don't really understand these kinds of graph problems
public class Task2 {

    private static final long INF = Long.MAX_VALUE / 4;

    public static long dijkstra(List<int[]>[] adj, int src, int dst, int n) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[src] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));
        pq.offer(new long[]{0, src});

        while (!pq.isEmpty()) {
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int) cur[1];

            if (d > dist[u]) continue;
            if (u == dst) return d;

            for (int[] edge : adj[u]) {
                int v = edge[0];
                int w = edge[1];
                long nd = d + w;
                if (nd < dist[v]) {
                    dist[v] = nd;
                    pq.offer(new long[]{nd, v});
                }
            }
        }
        return dist[dst];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SHPATH: Найкоротший шлях ===");

        System.out.print("Кількість тестів (s): ");
        int t = sc.nextInt();

        for (int test = 1; test <= t; test++) {
            System.out.println("\n--- Тест #" + test + " ---");

            System.out.print("Кількість міст (n): ");
            int n = sc.nextInt();

            Map<String, Integer> nameToIdx = new HashMap<>();
            List<int[]>[] adj = new ArrayList[n + 1];
            for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();

            for (int i = 1; i <= n; i++) {
                System.out.print("\nМісто #" + i + " — назва: ");
                String name = sc.next();
                nameToIdx.put(name, i);

                System.out.print("  Кількість сусідів для '" + name + "': ");
                int p = sc.nextInt();

                for (int j = 0; j < p; j++) {
                    System.out.print("    Сусід #" + (j+1) + " (індекс вага): ");
                    int nr = sc.nextInt();
                    int cost = sc.nextInt();
                    adj[i].add(new int[]{nr, cost});
                }
            }

            System.out.print("\nКількість запитів (r): ");
            int r = sc.nextInt();

            for (int i = 1; i <= r; i++) {
                System.out.print("  Запит #" + i + " (від де): ");
                String from = sc.next();
                System.out.print("  Запит #" + i + " (куди): ");
                String to = sc.next();

                int src = nameToIdx.get(from);
                int dst = nameToIdx.get(to);
                long ans = dijkstra(adj, src, dst, n);

                System.out.println("  → Відповідь: " + ans);
            }
        }

        System.out.println("\n=== Готово ===");
        sc.close();
    }
}