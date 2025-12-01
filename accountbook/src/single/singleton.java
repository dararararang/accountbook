package single;

import java.util.ArrayList;
import java.util.List;

import dto.accountbookdto;



public class singleton {
	private static singleton sc = null;
	public List<accountbookdto> list=null;
	private singleton() {
		list = new ArrayList<accountbookdto>();
	}
	public static singleton getintstance() {
		if(sc==null) {
			sc= new singleton();
		}
		return sc;
	}
}
