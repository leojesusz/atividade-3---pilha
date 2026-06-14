import java.util.*;

public class App {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Sistema de Pilhas pronto.");
    }

    public static Stack<Integer> criarPilhaValoresFixos() {
        Stack<Integer> p = new Stack<>();
        p.push(10); p.push(20); p.push(30); p.push(40); p.push(50);
        return p;
    }

    public static Stack<String> criarPilhaNomes() {
        Stack<String> p = new Stack<>();
        p.push("Ana"); p.push("Beto"); p.push("Carla"); p.push("Juliana");
        return p;
    }

    public static List<Integer> removerTodosElementos(Stack<Integer> p) {
        List<Integer> list = new ArrayList<>();
        while (!p.isEmpty()) list.add(p.pop());
        return list;
    }

    public static String inverterPalavra(String s) {
        Stack<Character> p = new Stack<>();
        for (char c : s.toCharArray()) p.push(c);
        String inv = "";
        while (!p.isEmpty()) inv += p.pop();
        return inv;
    }

    public static void visitarPagina(Stack<String> p, String url) {
        p.push(url);
    }

    public static String voltarPagina(Stack<String> p) {
        return p.pop();
    }

    public static String paginaAtual(Stack<String> p) {
        return p.peek();
    }
}