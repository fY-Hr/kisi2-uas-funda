package funda;

import java.util.Scanner;
import java.util.ArrayList;

public class Warung {
	private ArrayList<Jualan> listJualan = new ArrayList<Jualan>();

	public void tambahJualan(Jualan objek) {
		listJualan.add(objek);
	}

	public void lihatJualan() {
		int i = 1;
		for (Jualan objek : listJualan ) {
			System.out.print(i + " ");
			objek.getInfo();
			i++;
		}
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		Warung warung = new Warung();
		Gorengan gorengan = new Gorengan();
		MieTekTek mieTekTek = new MieTekTek();

		warung.tambahJualan(gorengan);
		warung.tambahJualan(mieTekTek);

		System.out.println("Warung Bik Kori--------------------------------------");
		warung.lihatJualan();
		System.out.println("-----------------------------------------------------");

		System.out.println("masukkan pilihan yang ingin kamu beli (1/2):");
		int pilihMakanan = sc.nextInt();

		long hargaTotal = 0;

		if(pilihMakanan == 1) {

			System.out.println("tambahCabe? 1. Ya 2. Tidak");
			int tambahCabe = sc.nextInt();

			int banyakCabe = 0;

			if(tambahCabe == 1) {
				System.out.println("berapa Cabe?");
				banyakCabe = sc.nextInt();

				hargaTotal += gorengan.tambahCabeRawit(banyakCabe);
			}

			System.out.println("berapa banyak tahu?");
			int banyakTahu = sc.nextInt();
			hargaTotal += banyakTahu * gorengan.getHarga();

			System.out.println("anda beli tahu sebanyak: " + banyakTahu);
			System.out.println("dan tambah cabe sebanyak: " + banyakCabe);
			System.out.println("total belanja anda Rp. " + hargaTotal);

		} else if (pilihMakanan == 2) {

			System.out.println("Mie Lebar: Rp. " + mieTekTek.getHargaMieLebar());
			System.out.println("Mie Lurus: Rp. " + mieTekTek.getHargaMieLurus());
			System.out.println("Mie Keriting: Rp. " + mieTekTek.getHargaMieKeriting());
			System.out.println("pilih jenis mie (1/2/3): ");
			int pilihan2 = sc.nextInt();

			if(pilihan2 < 1 || pilihan2 > 3){
				System.out.println("pilihan tidak tersedia.");
			} else {

				hargaTotal += mieTekTek.pilihJenisMie(pilihan2);

				System.out.println("berapa banyak mie?");
				int banyakMie = sc.nextInt();
				hargaTotal += banyakMie * mieTekTek.getHarga();

				System.out.println("anda membeli mie sebanyak: " + banyakMie);
				System.out.println("dengan jenis mie 1. Lebar 2. Lurus 3. Keriting: " + pilihan2);
				System.out.println("total belanja anda: Rp." + hargaTotal);
			}
		} else {
			System.out.println("pilihan tidak tersedia.");
		}

		sc.close();
	}
}
