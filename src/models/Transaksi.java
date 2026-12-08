package models;

import java.time.LocalDate;

public class Transaksi{
	private int idTransaksi;
	private LocalDate tanggal;
	private Pelanggan pelanggan;
	private Layanan layanan;
	private String metodePengambilan;
	private String kendaraanAntar;
	private String metodePembayaran;
	private double totalHarga;

	public Transaksi(int idTransaksi, LocalDate tanggal, Pelanggan pelanggan, Layanan layanan, String metodePengambilan,
	 String kendaraanAntar, String metodePembayaran, double totalHarga){
		this.idTransaksi = idTransaksi;
		this.tanggal = tanggal;
		this.pelanggan = pelanggan;
		this.layanan = layanan;
		this.metodePengambilan = metodePengambilan;
		this.kendaraanAntar = kendaraanAntar;
		this.metodePembayaran = metodePembayaran;
		this.totalHarga = totalHarga;
	}

	public String getIdTransaksi(){
		return idTransaksi;
	}
	public LocalDate getTanggal(){
		return tanggal;
	}
	public Pelanggan getPelanggan(){
		return pelanggan;
	}
	public Layanan getLayanan(){
		return layanan;
	}
	public String MetodePengambilan(){
		return metodePengambilan;
	}
	public String getKendaraanAntar(){
		return kendaraanAntar;
	}
	public String getMetodePembayaran(){
		return metodePembayaran;
	}
	public double getTotalHarga(){
		return totalHarga;
	}
}