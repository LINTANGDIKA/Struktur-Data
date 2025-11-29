import java.util.*;

public class Tugas3StrukturData {
    
   
    private static Map<String, List<String>> graph = new HashMap<>();

   
    public static void main(String[] args) {
        
        addEdge("a1", "a2");
        addEdge("a1", "a3");
        addEdge("a2", "a4");
        addEdge("a2", "a5");
        addEdge("a3", "a6");
        addEdge("a3", "a7");
        addEdge("a4", "a8");

       
        Scanner input = new Scanner(System.in);
        String startNode = "a1";

        System.out.println("===========================================");
        System.out.println("   PROGRAM PENCARIAN GRAF (DFS & BFS)      ");
        System.out.println("===========================================");
        System.out.println("Node tersedia: a1, a2, a3, a4, a5, a6, a7, a8");
        System.out.println("Start Node   : " + startNode);
        System.out.println("-------------------------------------------");
        
      
        System.out.print("Masukkan Node yang ingin dicari (misal a8): ");
        String targetNode = input.nextLine();

       
        System.out.println("\nPilih Algoritma Pencarian:");
        System.out.println("1. Depth-First Search (DFS)");
        System.out.println("2. Breadth-First Search (BFS)");
        System.out.print("Masukkan pilihan (1 atau 2): ");
        int pilihan = input.nextInt();

        System.out.println("\n---------------- HASIL --------------------");

        
        switch (pilihan) {
            case 1:
                searchDFS(startNode, targetNode);
                break;
            case 2:
                searchBFS(startNode, targetNode);
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }
        
        System.out.println("===========================================");
        input.close(); 
    }

    
    private static void addEdge(String source, String destination) {
        graph.putIfAbsent(source, new ArrayList<>());
        graph.get(source).add(destination);
    }

    
    private static void searchDFS(String start, String target) {
        Stack<String> stack = new Stack<>();
        Set<String> visited = new HashSet<>();
        boolean found = false;

        System.out.println("Metode: DFS (Menggunakan Stack/Tumpukan)");
        System.out.println("Jalur Penelusuran:");

        stack.push(start);

        while (!stack.isEmpty()) {
            String current = stack.pop(); 
            if (!visited.contains(current)) {
                visited.add(current);
                System.out.print(current + " "); 

                if (current.equals(target)) {
                    found = true;
                    System.out.println("\n\n[BERHASIL] Node " + target + " ditemukan!");
                    break; 
                }

               
                List<String> neighbors = graph.getOrDefault(current, new ArrayList<>());
                Collections.reverse(neighbors);
                
                for (String n : neighbors) {
                    if (!visited.contains(n)) {
                        stack.push(n);
                    }
                }
            }
        }
        if (!found) System.out.println("\n\n[GAGAL] Node " + target + " tidak ditemukan.");
    }

    
    private static void searchBFS(String start, String target) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        boolean found = false;

        System.out.println("Metode: BFS (Menggunakan Queue/Antrean)");
        System.out.println("Jalur Penelusuran:");

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.print(current + " "); 

            if (current.equals(target)) {
                found = true;
                System.out.println("\n\n[BERHASIL] Node " + target + " ditemukan!");
                break;
            }

            // Masukkan tetangga ke Queue
            List<String> neighbors = graph.getOrDefault(current, new ArrayList<>());
            for (String n : neighbors) {
                if (!visited.contains(n)) { 
                    visited.add(n);
                    queue.add(n);
                }
            }
        }
        if (!found) System.out.println("\n\n[GAGAL] Node " + target + " tidak ditemukan.");
    }
}