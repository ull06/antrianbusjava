import java.util.ArrayList;

class Bus {
    // === Atribut ===

    // Array List Penumpang
    private ArrayList<Penumpang> penumpangBiasa;
    private ArrayList<Penumpang> penumpangPrioritas;
    private ArrayList<Penumpang> penumpangBerdiri; 

    private final int ONGKOS_BUS = 2000;
    private int totalPendapatan;

    //Constructor
    public Bus(){
        this.penumpangBiasa = new ArrayList<>();
        this.penumpangPrioritas = new ArrayList<>();
        this.penumpangBerdiri = new ArrayList<>();
        this.totalPendapatan = 0; 
    }

    // === Method === 

    // === Getter === 
    public Penumpang[] getPenumpangBiasa(){
        return penumpangBiasa.toArray(new Penumpang[0]);
        // to array = untuk mengubah ArrayList menjadi array biasa, tanpa mengubah isi
        // datanya.
    }

    public Penumpang[] getPenumpangPrioritas(){
        return penumpangPrioritas.toArray(new Penumpang[0]);
    }

    public Penumpang[] getPenumpangBerdiri(){
        return penumpangBerdiri.toArray(new Penumpang[0]);
    }

    public int getJumlahPenumpangBiasa(){
        return penumpangBiasa.size();
    }

    public int getJumlahPenumpangPrioritas() {
        return penumpangPrioritas.size();
    }

    public int getJumlahPenumpangBerdiri() {
        return penumpangBerdiri.size();
    }


    // === Method bantu (helper method) === 

    // === method pengecekan kapasitas bus === 

    // Cek penumpang biasa penuh
    private boolean isPenumpangBiasaPenuh(){
        //kapasitas kursi 16
       return getJumlahPenumpangBiasa() >= 16;
    }

    // cek penumpang prioritas penuh
    private boolean isPenumpangPrioritasPenuh() {
        // kapasitas kursi 4
        return getJumlahPenumpangPrioritas() >= 4;
    }


    // menghitung total penumpang di bus
    private int getJumlahPenumpang(){
        return getJumlahPenumpangBiasa()
        + getJumlahPenumpangPrioritas()
        + getJumlahPenumpangBerdiri();
    }

    // mengecek apakah bus sudah penuh (max 40)
    private boolean isBusPenuh(){
        return getJumlahPenumpang() >= 40;
    }

    // Tambah pendapatan bus
    private void tambahPendapatanBus(){
        totalPendapatan += ONGKOS_BUS;
    }


    
    // === Menaikkan penumpang === 
    public boolean naikkanPenumpang (Penumpang penumpang){

        // 1. cek apakah bus penuh atau tidak
        if (isBusPenuh()){
            return false; // gagal naik
        }

        // 2. cek saldo penumpang
        if (penumpang.getSaldo() < ONGKOS_BUS){
            return false; // gagal naik
        }

        // 3. cek prioritas 
        if(penumpang.getUmur() > 60 || penumpang.getUmur() < 10 || penumpang.getHamil()){

            // === jalur penumpang prioritas ===

            //1. cek kursi prioritas
            if(isPenumpangPrioritasPenuh() == false){
                // add ke penumpang prioritas
                penumpangPrioritas.add(penumpang);

            }else if(isPenumpangBiasaPenuh() == false){
                // add ke penumpang biasa
                penumpangBiasa.add(penumpang);

            }else{
                // add ke penumpang berdiri
                penumpangBerdiri.add(penumpang);
            }

        
        }else{
            // jalur penumpang biasa
            if(isPenumpangBiasaPenuh() == false){
                penumpangBiasa.add(penumpang);
            }else{
                penumpangBerdiri.add(penumpang);
            }
        }

        //penumpang berhasil naik bus
        //4. bayar ongkos 
        penumpang.kurangiSaldo(ONGKOS_BUS);

        //5. tambah pendapatan bus
        tambahPendapatanBus();

        // berhasil menaikkan penumpang
        return true;
    }


    // === Turunkan penumpang === 
    public boolean turunkanPenumpang (String nama){

        // cek & hapus dari penumpang prioritas
        for (int i = 0; i < penumpangPrioritas.size(); i++){
            if(penumpangPrioritas.get(i).getNama().equals(nama)){
                penumpangPrioritas.remove(i);
                return true; // ditemukan
            }
        }

        // cek & hapus dari penumpang biasa
        for (int i = 0; i < penumpangBiasa.size(); i++) {
            if (penumpangBiasa.get(i).getNama().equals(nama)) {
                penumpangBiasa.remove(i);
                return true; // ditemukan
            }
        }

        // cek & hapus dari penumpang berdiri
        for (int i = 0; i < penumpangBerdiri.size(); i++) {
            if (penumpangBerdiri.get(i).getNama().equals(nama)) {
                penumpangBerdiri.remove(i);
                return true; // ditemukan
            }
        }

        return false; // tidak ditemukan
    
    } 

    // === menampilkan informasi ringkas penumpang & bus === 
    @Override
    public String toString() {

        // String builder dipakai agar penggabungan string lebih efisien
        StringBuilder sb = new StringBuilder();

        sb.append("\n=======================================\n");

        // penumpang prioritas
        sb.append("\nPenumpang Prioritas (Kursi: ")
            .append(penumpangPrioritas.size())
            .append("/4):\n");
            
        // jika tidak ada penumpang
        if (penumpangPrioritas.isEmpty()){
            sb.append("<kosong>");
        }else{
            // menampilkan nama setiap penumpang
            for (Penumpang p : penumpangPrioritas) {
                sb.append("- ").append(p.getNama()).append("\n");
            }
        }

        // penumpang biasa  
        sb.append("\nPenumpang Biasa (Kursi: ")
                .append(penumpangBiasa.size())
                .append("/16):\n");

        if (penumpangBiasa.isEmpty()){
            sb.append("<kosong>\n");
        }else{
            for (Penumpang p : penumpangBiasa) {
                sb.append("- ").append(p.getNama()).append("\n");
            }
        }
        

        // penumpang berdiri
        sb.append("Penumpang Berdiri (Total: ")
                .append(penumpangBerdiri.size())
                .append("/20):\n");

        if (penumpangBerdiri.isEmpty()) {
            sb.append("<kosong>");
        }else{
            for (Penumpang p : penumpangBerdiri) {
                sb.append("- ").append(p.getNama()).append("\n");
            }
        }
        

        // Menghitung total seluruh penumpang di dalam bus
        int totalPenumpang =
                penumpangPrioritas.size() +
                penumpangBiasa.size() +
                penumpangBerdiri.size();

        sb.append("\n\nJumlah Penumpang: ").append(totalPenumpang).append(" (Max: 40)");
        sb.append("\nTotal Pendapatan: ").append(totalPendapatan);

        sb.append("\n=======================================\n");
        
        // Mengembalikan hasil akhir dalam bentuk string
        return sb.toString();
    }



    // === Menampilkan detail penumpang === 
    public String tampilkanDetailPenumpang(){
        StringBuilder sb = new StringBuilder();

        sb.append("\n=========== DETAIL PENUMPANG ===========\n");

        sb.append("\nPenumpang Prioritas:");
        cetakDetail(sb, penumpangPrioritas);

        sb.append("\nPenumpang Biasa:");
        cetakDetail(sb, penumpangBiasa);

        sb.append("\nPenumpang Berdiri:");
        cetakDetail(sb, penumpangBerdiri);

        sb.append("\n==================================\n");
        
        // Mengembalikan hasil tampilan dalam bentuk String
        return sb.toString();

    }

    // === membantu mencetak detail penumpang dalam bentuk tabel === 
    private void cetakDetail(StringBuilder sb, ArrayList<Penumpang> list) {

        // jika daftar penumpang kosong
        if (list.isEmpty()) {
            sb.append("<kosong>\n");
            return; // keluar dari method
        }

        // Header tabel
        sb.append("\n+----+------------+------+--------+--------+\n");
        sb.append("| ID | Nama       | Umur | Hamil  | Saldo  |\n");
        sb.append("+----+------------+------+--------+--------+\n");

        // menampilkan setiap penumpang
        for (Penumpang p : list) {
            sb.append(String.format(
                    "| %-2d | %-10s | %-4d | %-6s | %6d |\n",
                    p.getID(),
                    p.getNama(),
                    p.getUmur(),
                    p.getHamil() ? "Ya" : "Tidak",
                    p.getSaldo()));
        }

        sb.append("+----+------------+------+--------+--------+\n");

    }

    


}
