package capturescreenshots;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTimeFormat {

	public static void main(String[] args) 
	{
		Date currentDate=new Date();
		
		System.out.println(currentDate);
		
		SimpleDateFormat currentDateFormat=new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss");
		
		String dateNewFormat=currentDateFormat.format(currentDate);
		
		System.out.println(dateNewFormat);
		
	}

}
