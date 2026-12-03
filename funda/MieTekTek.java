package funda;

public class MieTekTek extends Jualan {
	private long hargaMieLebar = 2000;
	private long hargaMieLurus = 1000;
	private long hargaMieKeriting = 1500;

	public MieTekTek(){
		super("Mie Tek Tek", 8000, 10);
	}

	public MieTekTek(int kuantitas){
		super("Mie Tek Tek", 8000, kuantitas);
	}

	public long getHargaMieLebar() {
		return this.hargaMieLebar;
	}

	public long getHargaMieLurus() {
		return this.hargaMieLurus;
	}

	public long getHargaMieKeriting() {
		return this.hargaMieKeriting;
	}

	public long pilihJenisMie(int pilihan){
		if(pilihan == 1){
			return hargaMieLebar;
		} else if(pilihan == 2){
			return hargaMieLurus;
		} else if(pilihan == 3){
			return hargaMieKeriting;
		} else {
			return 0;
		}
	}
}
