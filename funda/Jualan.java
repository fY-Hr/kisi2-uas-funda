package funda;

public class Jualan {
	private String nama;
	private long harga;
	private int kuantitas;

	public Jualan(String nama, long harga, int kuantitas){
		this.nama = nama;
		this.harga = harga;
		this.kuantitas = kuantitas;
	}

	public String getNama() {
		return this.nama;
	}

	public long getHarga() {
		return this.harga;
	}

	public int getKuantitas() {
		return this.kuantitas;
	}

	public void getInfo() {
		System.out.println(nama + " harga: Rp. " + harga + " stok: " + kuantitas);
	}
}
