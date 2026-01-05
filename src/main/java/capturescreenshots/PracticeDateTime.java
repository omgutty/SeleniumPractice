package capturescreenshots;

import java.text.SimpleDateFormat;
import java.util.Date;

public class PracticeDateTime {

	public static void main(String[] args) {
		//long t= System.currentTimeMillis();
		
		Date d= new Date();
		System.out.println(d);
		
		//yyyy-MM-dd'T'HH:mm:ss.SSS
		SimpleDateFormat currentdatetime= new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss_SSSS");
		String dateNewformate= currentdatetime.format(d);
		System.out.println(dateNewformate);
	}

}
