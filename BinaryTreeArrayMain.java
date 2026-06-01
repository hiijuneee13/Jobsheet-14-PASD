public class BinaryTreeArrayMain {
    public static void main(String[] args) {

        BinaryTreeArray bta = new BinaryTreeArray();

        // Langkah 4: 
        Mahasiswa mhs1 = new Mahasiswa("244160121", "Ali",    "A", 3.57);
        Mahasiswa mhs2 = new Mahasiswa("244160185", "Candra", "C", 3.41);
        Mahasiswa mhs3 = new Mahasiswa("244160221", "Badar",  "B", 3.75);
        Mahasiswa mhs4 = new Mahasiswa("244160220", "Dewi",   "B", 3.35);
        Mahasiswa mhs5 = new Mahasiswa("244160131", "Devi",   "A", 3.48);
        Mahasiswa mhs6 = new Mahasiswa("244160205", "Ehsan",  "D", 3.61);
        Mahasiswa mhs7 = new Mahasiswa("244160170", "Fizi",   "B", 3.86);

        Mahasiswa[] dataMahasiswas = {mhs1, mhs2, mhs3, mhs4, mhs5, mhs6, mhs7, null, null, null};
        int idxLast = 6;
        bta.populateData(dataMahasiswas, idxLast);

        System.out.println("\nInorder Traversal Mahasiswa: ");
        bta.traverseInOrder(0);

        // TUGAS 4: demonstrasi add() dan traversePreOrder()
        System.out.println("\n--- TUGAS: traversePreOrder pada array ---");
        System.out.println("PreOrder Traversal Mahasiswa: ");
        bta.traversePreOrder(0);

        System.out.println("\n--- TUGAS: add() ke array tree ---");
        Mahasiswa mhsBaru = new Mahasiswa("244160300", "Gina", "C", 3.90);
        bta.add(mhsBaru);
        System.out.println("InOrder setelah tambah Gina:");
        bta.traverseInOrder(0);
    }
}
