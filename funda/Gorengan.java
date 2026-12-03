package funda;

public class Gorengan extends Jualan {
	private long hargaCabe = 500;

	public Gorengan(){
		super("Gorengan", 2000, 10);
	}

	public Gorengan(int kuantitas){
		super("Gorengan", 2000, kuantitas);
	}

	public long getHargaCabe() {
		return hargaCabe;
	}

	long tambahCabeRawit(int banyak) {
		long hargaAkhir = hargaCabe * banyak;
		return hargaAkhir;
	}
}
