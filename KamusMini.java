import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

// Custom Exception untuk menangani kata yang tidak ditemukan
class KataTidakDitemukanException extends Exception {
    public KataTidakDitemukanException(String message) {
        super(message);
    }
}

public class KamusMini extends JFrame {
    private HashMap<String, String> kamus;
    private JTextField txtKata;
    private JTextField txtTerjemahan;
    private JButton btnTerjemahkan;

    public KamusMini() {
        // Inisialisasi HashMap dan isi minimal 100 kosakata
        kamus = new HashMap<>();
        isiKosakata();

        // Pengaturan Frame Utama
        setTitle("Kamus Mini - Struktur Data");
        setSize(420, 440);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel Utama
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(188, 195, 207));
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 15, 12, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Judul Aplikasi
        JLabel lblJudul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 26));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 15, 35, 15);
        mainPanel.add(lblJudul, gbc);

        // Reset insets dan gridwidth
        gbc.gridwidth = 1;
        gbc.insets = new Insets(12, 15, 12, 15);

        // Label & TextField Kata (Input)
        JLabel lblKata = new JLabel("Kata");
        lblKata.setFont(new Font("SansSerif", Font.PLAIN, 18));
        gbc.gridx = 0;
        gbc.gridy = 1;
        mainPanel.add(lblKata, gbc);

        txtKata = new JTextField(15);
        txtKata.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtKata.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1;
        gbc.gridy = 1;
        mainPanel.add(txtKata, gbc);

        // Label & TextField Terjemahan (Output)
        JLabel lblTerjemahan = new JLabel("Terjemahan");
        lblTerjemahan.setFont(new Font("SansSerif", Font.PLAIN, 18));
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(lblTerjemahan, gbc);

        txtTerjemahan = new JTextField(15);
        txtTerjemahan.setFont(new Font("SansSerif", Font.PLAIN, 16));
        txtTerjemahan.setPreferredSize(new Dimension(200, 35));
        txtTerjemahan.setEditable(false);
        txtTerjemahan.setBackground(Color.WHITE);
        gbc.gridx = 1;
        gbc.gridy = 2;
        mainPanel.add(txtTerjemahan, gbc);

        // Tombol Terjemahkan
        btnTerjemahkan = new JButton("Terjemahkan");
        btnTerjemahkan.setFont(new Font("SansSerif", Font.BOLD, 14));
        btnTerjemahkan.setBackground(new Color(128, 128, 128));
        btnTerjemahkan.setForeground(Color.BLACK);
        btnTerjemahkan.setFocusPainted(false);
        btnTerjemahkan.setPreferredSize(new Dimension(140, 38));
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(20, 15, 20, 15);
        mainPanel.add(btnTerjemahkan, gbc);

        add(mainPanel, BorderLayout.CENTER);

        // Event Listener Tombol & Enter pada TextField
        ActionListener aksiTerjemahkan = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesPencarian();
            }
        };

        btnTerjemahkan.addActionListener(aksiTerjemahkan);
        txtKata.addActionListener(aksiTerjemahkan);
    }

    private void prosesPencarian() {
        String inputKata = txtKata.getText().trim().toLowerCase();

        if (inputKata.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Silakan masukkan kata dalam bahasa Inggris terlebih dahulu!",
                    "Input Kosong",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String hasil = cariKata(inputKata);
            txtTerjemahan.setText(hasil);
        } catch (KataTidakDitemukanException ex) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    // Method pencarian dengan pengecekan null dan pelemparan Exception
    private String cariKata(String key) throws KataTidakDitemukanException {
        String arti = kamus.get(key);
        if (arti == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return arti;
    }

    private void isiKosakata() {
        // 115 Kosakata Inggris -> Indonesia
        kamus.put("algorithm", "Algoritma");
        kamus.put("array", "Larik");
        kamus.put("apple", "Apel");
        kamus.put("book", "Buku");
        kamus.put("bird", "Burung");
        kamus.put("blue", "Biru");
        kamus.put("black", "Hitam");
        kamus.put("bread", "Roti");
        kamus.put("bridge", "Jembatan");
        kamus.put("building", "Gedung");
        kamus.put("car", "Mobil");
        kamus.put("cat", "Kucing");
        kamus.put("chair", "Kursi");
        kamus.put("cloud", "Awan");
        kamus.put("code", "Kode");
        kamus.put("computer", "Komputer");
        kamus.put("city", "Kota");
        kamus.put("class", "Kelas");
        kamus.put("clock", "Jam");
        kamus.put("coffee", "Kopi");
        kamus.put("data", "Data");
        kamus.put("database", "Basis Data");
        kamus.put("day", "Hari");
        kamus.put("desk", "Meja Kerja");
        kamus.put("dictionary", "Kamus");
        kamus.put("dog", "Anjing");
        kamus.put("door", "Pintu");
        kamus.put("dream", "Mimpi");
        kamus.put("drink", "Minuman");
        kamus.put("earth", "Bumi");
        kamus.put("education", "Pendidikan");
        kamus.put("energy", "Energi");
        kamus.put("engine", "Mesin");
        kamus.put("error", "Kesalahan");
        kamus.put("eye", "Mata");
        kamus.put("family", "Keluarga");
        kamus.put("file", "Berkas");
        kamus.put("fire", "Api");
        kamus.put("fish", "Ikan");
        kamus.put("flower", "Bunga");
        kamus.put("food", "Makanan");
        kamus.put("forest", "Hutan");
        kamus.put("friend", "Teman");
        kamus.put("function", "Fungsi");
        kamus.put("future", "Masa Depan");
        kamus.put("game", "Permainan");
        kamus.put("garden", "Taman");
        kamus.put("glass", "Gelas / Kaca");
        kamus.put("gold", "Emas");
        kamus.put("green", "Hijau");
        kamus.put("hand", "Tangan");
        kamus.put("happiness", "Kebahagiaan");
        kamus.put("hardware", "Perangkat Keras");
        kamus.put("heart", "Hati / Jantung");
        kamus.put("history", "Sejarah");
        kamus.put("home", "Rumah");
        kamus.put("hope", "Harapan");
        kamus.put("horse", "Kuda");
        kamus.put("hospital", "Rumah Sakit");
        kamus.put("house", "Rumah");
        kamus.put("ice", "Es");
        kamus.put("idea", "Gagasan / Ide");
        kamus.put("image", "Gambar");
        kamus.put("index", "Indeks");
        kamus.put("information", "Informasi");
        kamus.put("input", "Masukan");
        kamus.put("internet", "Internet");
        kamus.put("island", "Pulau");
        kamus.put("key", "Kunci");
        kamus.put("keyboard", "Papan Ketik");
        kamus.put("knowledge", "Pengetahuan");
        kamus.put("lake", "Danau");
        kamus.put("language", "Bahasa");
        kamus.put("laptop", "Komputer Jinjing");
        kamus.put("leaf", "Daun");
        kamus.put("learn", "Belajar");
        kamus.put("library", "Perpustakaan");
        kamus.put("light", "Cahaya");
        kamus.put("loop", "Perulangan");
        kamus.put("memory", "Memori / Ingatan");
        kamus.put("method", "Metode");
        kamus.put("moon", "Bulan");
        kamus.put("mountain", "Gunung");
        kamus.put("mouse", "Tetikus / Tikus");
        kamus.put("music", "Musik");
        kamus.put("network", "Jaringan");
        kamus.put("night", "Malam");
        kamus.put("node", "Simpul");
        kamus.put("number", "Angka");
        kamus.put("object", "Objek");
        kamus.put("ocean", "Samudra");
        kamus.put("office", "Kantor");
        kamus.put("output", "Keluaran");
        kamus.put("paper", "Kertas");
        kamus.put("password", "Kata Sandi");
        kamus.put("pen", "Pena");
        kamus.put("phone", "Telepon");
        kamus.put("pointer", "Penunjuk");
        kamus.put("program", "Program");
        kamus.put("queue", "Antrean");
        kamus.put("rain", "Hujan");
        kamus.put("river", "Sungai");
        kamus.put("school", "Sekolah");
        kamus.put("science", "Sains / Ilmu");
        kamus.put("software", "Perangkat Lunak");
        kamus.put("stack", "Tumpukan");
        kamus.put("student", "Mahasiswa / Pelajar");
        kamus.put("sun", "Matahari");
        kamus.put("table", "Tabel / Meja");
        kamus.put("tree", "Pohon");
        kamus.put("university", "Universitas");
        kamus.put("value", "Nilai");
        kamus.put("variable", "Variabel");
        kamus.put("water", "Air");
        kamus.put("window", "Jendela");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new KamusMini().setVisible(true);
        });
    }
}