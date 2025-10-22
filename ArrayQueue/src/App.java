public class App {
    public static void main(String[] args) throws Exception {
        ArrayQueue<Character> aaaa = new ArrayQueue<>();
        aaaa.printQ();
        aaaa.offer('A');
        aaaa.offer('B');
        aaaa.offer('C');
        aaaa.offer('D');
        aaaa.offer('E');
        aaaa.printQ();
        aaaa.poll();
        aaaa.printQ();
        aaaa.offer('F');
        aaaa.offer('G');
        aaaa.offer('H');
        aaaa.printQ();

    }
}
