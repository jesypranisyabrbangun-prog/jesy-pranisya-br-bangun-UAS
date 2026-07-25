public class Target {

    private int id;
    private String namaTarget;
    private int hargaBounty;

    // Constructor kosong
    public Target() {
    }

    // Constructor dengan parameter
    public Target(String namaTarget, int hargaBounty) {
        this.namaTarget = namaTarget;
        this.hargaBounty = hargaBounty;
    }

    // Getter dan Setter ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter dan Setter Nama Target
    public String getNamaTarget() {
        return namaTarget;
    }

    public void setNamaTarget(String namaTarget) {
        this.namaTarget = namaTarget;
    }

    // Getter dan Setter Harga Bounty
    public int getHargaBounty() {
        return hargaBounty;
    }

    public void setHargaBounty(int hargaBounty) {
        this.hargaBounty = hargaBounty;
    }
}