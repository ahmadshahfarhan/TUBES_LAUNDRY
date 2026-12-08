package models;

public class pelanggan{
	private String nama;
	private String alamat;
	private String noTelp;

	public pelanggan(String nama, String alamat, String noTelp){
		this.nama = nama;
		this.alamat = alamat;
		this.noTelp = noTelp;
	}
	public String getNama(){
		return nama;
	}
	public String getAlamat(){
		return alamat;
	}
	public String getNoTelp(){
		return noTelp;
	}
}