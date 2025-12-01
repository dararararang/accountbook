package file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import dto.accountbookdto;
import single.singleton;

public class fileproc {
	File file = new File("C:\\tmp\\test.txt");
	
	public void fileSave() {
		try {
			PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(file)));
			singleton s = singleton.getintstance();
			for (int i = 0; i < s.list.size(); i++) {
				
				pw.println(s.list.get(i).toString(20));
			}

			pw.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public boolean  sero() {
		boolean a=file.exists();
		return a;
		
	}
	
	public void fileLoad() throws Exception {
		FileReader fr = new FileReader(file);
		BufferedReader br = new BufferedReader(fr);
		singleton s= singleton.getintstance();
		s.list = new ArrayList<accountbookdto>();
		String str = "";

		int index = 0;
		
		String name;
	
		String memo;
		while ((str = br.readLine()) != null) {
			
			String array[] = str.split(",");
			int suip[]= new int [2];
			int day[]= new int[3];
			name = array[0];
			suip[0] = Integer.parseInt(array[1]);
			suip[1] = Integer.parseInt(array[2]);
			day[0]  = Integer.parseInt(array[3]);
			day[1]	=  Integer.parseInt(array[4]);
			day[2]	=  Integer.parseInt(array[5]);
			memo	= array[6];
			
			
			accountbookdto a = new accountbookdto(name,suip, 
					day, memo);
			s.list.add(a);
		}
		br.close();
		for (int i = 0; i < s.list.size(); i++) {
			System.out.println(s.list.get(i));
		}

	}
}
