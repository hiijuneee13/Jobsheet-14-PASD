public class BinaryTreeArray {
    // Langkah 3: Atribut data dan idxLast
    Mahasiswa[] dataMahasiswa;
    int idxLast;

    // Konstruktor
    public BinaryTreeArray() {
        this.dataMahasiswa = new Mahasiswa[10];
    }

    // Method populateData — isi array dari luar
    void populateData(Mahasiswa[] dataMhs, int idxLast) {
        this.dataMahasiswa = dataMhs;
        this.idxLast = idxLast;
    }

    // Traversal InOrder pada binary tree array
    // Indeks left child  = 2*idxStart+1
    // Indeks right child = 2*idxStart+2
    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                dataMahasiswa[idxStart].tampilInformasi();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }

    // TUGAS 4a: method add(Mahasiswa data)
    // Tambahkan di posisi idxLast+1 kemudian increment
    void add(Mahasiswa data) {
        if (idxLast < dataMahasiswa.length - 1) {
            idxLast++;
            dataMahasiswa[idxLast] = data;
        } else {
            System.out.println("Array tree penuh, tidak bisa menambah data.");
        }
    }

    // TUGAS 4b: traversePreOrder pada array
    // PreOrder: root -> left child -> right child
    void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (dataMahasiswa[idxStart] != null) {
                dataMahasiswa[idxStart].tampilInformasi();
                traversePreOrder(2 * idxStart + 1);
                traversePreOrder(2 * idxStart + 2);
            }
        }
    }
}
