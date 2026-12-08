package models;

public class Layanan {
	private String kategori;
	private String jenislayanan;
	private double beratAtauJumlah;
	private double hargaSatuan;
	private String keteranganBarang;

	public Layanan(String kategori, String jenislayanan, double beratAtauJumlah, double hargaSatuan, String keteranganBarang){
		this.kategori = kategori;
		this.jenislayanan = jenislayanan;
		this.beratAtauJumlah = beratAtauJumlah;
		this.hargaSatuan = hargaSatuan;
		this.keteranganBarang = keteranganBarang;
	}

	public double hitungSubtotal(){
		double subtotal = beratAtauJumlah * hargaSatuan;
		if (jenislayanan.equals("Express (1 hari)")) {
			subtotal += 5000;
		} else if (jenislayanan.equals("Premium (6 jam)")){
			subtotal += 12000;
		}
		return subtotal;
	}

	public String getKategori(){
		return kategori;
	}
	public String getJenisLayanan(){
		return jenislayanan;
	}
	public double getBeratAtauJumlah(){
		return beratAtauJumlah;
	}
	public double getHargaSatuan(){
		return hargaSatuan;
	}
	public String getKeteranganBarang(){
		return keteranganBarang;
	}
}