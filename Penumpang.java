class Penumpang{
    //=== Atribut === 
    private int id;
    private String nama;
    private int umur;
    private boolean hamil;
    private int saldo;

    // === Constuctor ===
    public Penumpang(int id, String nama, int umur, boolean hamil){
        this.id = id;
        this.nama = nama;
        this.umur = umur;
        this.hamil =hamil;
        this.saldo = 10000;  // saldo awal 10k

    }

    // === Method GETTER (Accessor) ===
    public int getID(){
        return id;
    }

    public String getNama(){
        return nama;
    }

    public int getUmur(){
        return umur;
    }

    public boolean getHamil(){
        return hamil;
    }

    public int getSaldo(){
        return saldo;
    }

    // === METHOD UNTUK SALDO ===

    public void tambahSaldo(int saldoBaru){
         saldo += saldoBaru;
    }

    public void kurangiSaldo(int ongkos){
        saldo -= ongkos;
    }
}