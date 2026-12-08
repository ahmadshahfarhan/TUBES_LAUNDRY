package utils;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatHelper{
	public static String formatRupiah(double nominal){
		NumberFormat format = NumberFormat.get(new Locale("id", "ID"));
		return format.format(nominal);
	}

	public static String formatTanggal(LocalDate tanggal){
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyy");
		return tanggal.format(formatter);
	}
}