public class Node {
    // Langkah 2: Atribut sesuai class diagram
    Mahasiswa mahasiswa;
    Node left;
    Node right;

    // Konstruktor default
    public Node() {}

    // Konstruktor berparameter sesuai class diagram: Node(left, mahasiswa, right)
    public Node(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
        left = right = null;
    }
}
