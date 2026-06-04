package DDF;
import java.io.IOException;
import java.nio.file.Path;

import com.crm.baseClass.ExcelBAseClass;

	public class RealTimeExcel {
	    public static void main(String[] args) throws IOException {
	        
	        String username1 = ExcelBAseClass .singleData(Path.getDwsLogin(),"sheet1",0,0);
	        String password1 = ExcelBAseClass .singleData(Path.getDwsLogin(),"sheet1",0,1);
	        String username2 = ExcelBAseClass .singleData(Path.getDwsLogin(),"sheet1",1,0);
	        String password2 = ExcelBAseClass .singleData(Path.getDwsLogin(),"sheet1",1,1);
	        
	        System.out.println(username1);
	        System.out.println(password1);
	        System.out.println(username2);
	        System.out.println(password2);
	    }
	}


