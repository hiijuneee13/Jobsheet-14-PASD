public class BinaryTree {

    // Langkah 3: Atribut root
    Node root;

    // Langkah 4: Konstruktor + isEmpty
    public BinaryTree() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    // =============================================
    // Langkah 5: Method add() — iteratif (non-rekursif)
    // Node ditempatkan berdasarkan nilai IPK
    // =============================================
    public void add(Mahasiswa mahasiswa) {
        Node newNode = new Node(mahasiswa);
        if (isEmpty()) {
            root = newNode;
        } else {
            Node current = root;
            Node parent = null;
            while (true) {
                parent = current;
                if (mahasiswa.ipk < current.mahasiswa.ipk) {
                    current = current.left;
                    if (current == null) {
                        parent.left = newNode;
                        return;
                    }
                } else {
                    current = current.right;
                    if (current == null) {
                        parent.right = newNode;
                        return;
                    }
                }
            }
        }
    }

    // =============================================
    // Langkah 6: Method find() — cari berdasarkan IPK
    // =============================================
    boolean find(double ipk) {
        boolean result = false;
        Node current = root;
        while (current != null) {
            if (current.mahasiswa.ipk == ipk) {
                result = true;
                break;
            } else if (ipk > current.mahasiswa.ipk) {
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return result;
    }

    // =============================================
    // Langkah 7: Tiga method traversal
    // =============================================

    // PreOrder: root -> left -> right
    void traversePreOrder(Node node) {
        if (node != null) {
            node.mahasiswa.tampilInformasi();
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }

    // InOrder: left -> root -> right (menghasilkan urutan sorted)
    void traverseInOrder(Node node) {
        if (node != null) {
            traverseInOrder(node.left);
            node.mahasiswa.tampilInformasi();
            traverseInOrder(node.right);
        }
    }

    // PostOrder: left -> right -> root
    void traversePostOrder(Node node) {
        if (node != null) {
            traversePostOrder(node.left);
            traversePostOrder(node.right);
            node.mahasiswa.tampilInformasi();
        }
    }

    // =============================================
    // Langkah 8: Method getSuccessor()
    // Digunakan saat delete node dengan 2 anak
    // =============================================
    Node getSuccessor(Node del) {
        Node successor = del.right;
        Node successorParent = del;
        while (successor.left != null) {
            successorParent = successor;
            successor = successor.left;
        }
        if (successor != del.right) {
            successorParent.left = successor.right;
            successor.right = del.right;
        }
        return successor;
    }

    // =============================================
    // Langkah 9 & 10: Method delete()
    // =============================================
    void delete(double ipk) {
        if (isEmpty()) {
            System.out.println("Binary tree kosong");
            return;
        }
        // Cari node yang akan dihapus
        Node parent = root;
        Node current = root;
        boolean isLeftChild = false;
        while (current != null) {
            if (current.mahasiswa.ipk == ipk) {
                break;
            } else if (ipk < current.mahasiswa.ipk) {
                parent = current;
                current = current.left;
                isLeftChild = true;
            } else if (ipk > current.mahasiswa.ipk) {
                parent = current;
                current = current.right;
                isLeftChild = false;
            }
        }

        // Penghapusan
        if (current == null) {
            System.out.println("Data tidak ditemukan");
            return;
        } else {
            // Jika tidak ada anak (leaf), hapus node langsung
            if (current.left == null && current.right == null) {
                if (current == root) {
                    root = null;
                } else {
                    if (isLeftChild) {
                        parent.left = null;
                    } else {
                        parent.right = null;
                    }
                }
            // Jika hanya punya 1 anak (kanan)
            } else if (current.left == null) {
                if (current == root) {
                    root = current.right;
                } else {
                    if (isLeftChild) {
                        parent.left = current.right;
                    } else {
                        parent.right = current.right;
                    }
                }
            // Jika hanya punya 1 anak (kiri)
            } else if (current.right == null) {
                if (current == root) {
                    root = current.left;
                } else {
                    if (isLeftChild) {
                        parent.left = current.left;
                    } else {
                        parent.right = current.left;
                    }
                }
            // Jika punya 2 anak
            } else {
                Node successor = getSuccessor(current);
                System.out.println("Jika 2 anak, current = ");
                successor.mahasiswa.tampilInformasi();
                if (current == root) {
                    root = successor;
                } else {
                    if (isLeftChild) {
                        parent.left = successor;
                    } else {
                        parent.right = successor;
                    }
                }
                successor.left = current.left;
            }
        }
    }


    // TUGAS 1: addRekursif() — tambah node secara rekursif
    public void addRekursif(Mahasiswa mahasiswa) {
        root = addRekursifHelper(root, mahasiswa);
    }

    private Node addRekursifHelper(Node current, Mahasiswa mahasiswa) {
        if (current == null) {
            return new Node(mahasiswa);
        }
        if (mahasiswa.ipk < current.mahasiswa.ipk) {
            current.left = addRekursifHelper(current.left, mahasiswa);
        } else {
            current.right = addRekursifHelper(current.right, mahasiswa);
        }
        return current;
    }

    // TUGAS 2: cariMinIPK() — IPK terkecil ada di node paling kiri
    public void cariMinIPK() {
        if (isEmpty()) {
            System.out.println("Tree kosong.");
            return;
        }
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        System.out.println("Mahasiswa dengan IPK terkecil:");
        current.mahasiswa.tampilInformasi();
    }

    // TUGAS 2: cariMaxIPK() — IPK terbesar ada di node paling kanan
    public void cariMaxIPK() {
        if (isEmpty()) {
            System.out.println("Tree kosong.");
            return;
        }
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        System.out.println("Mahasiswa dengan IPK terbesar:");
        current.mahasiswa.tampilInformasi();
    }

    // TUGAS 3: tampilMahasiswaIPKdiAtas()
    // Tampilkan semua mahasiswa dengan IPK di atas batas tertentu
    public void tampilMahasiswaIPKdiAtas(double ipkBatas) {
        System.out.println("Mahasiswa dengan IPK di atas " + ipkBatas + ":");
        tampilIPKdiAtasHelper(root, ipkBatas);
    }

    private void tampilIPKdiAtasHelper(Node node, double ipkBatas) {
        if (node == null) return;
        // Di BST: jika node.ipk > batas, kunjungi kiri, tampil, kunjungi kanan
        // Kiri mungkin juga ada yang > batas
        tampilIPKdiAtasHelper(node.left, ipkBatas);
        if (node.mahasiswa.ipk > ipkBatas) {
            node.mahasiswa.tampilInformasi();
        }
        tampilIPKdiAtasHelper(node.right, ipkBatas);
    }
}
