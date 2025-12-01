package main;

import java.util.Scanner;


import dao.accountdao;
import dto.accountbookdto;

public class Main {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		//menue
		int swi=0;
		accountdao a= new accountdao();
		a.sero();
//		if (a.sero()) {
//			System.out.println("데이터를 불러옵니다");
//			a.load();
//		}
	
		System.out.println("-------------------------------------");
		System.out.println("가계부 관리 프로그램");
		System.out.println("1.정보 추가");
		System.out.println("2.정보 삭제");
		System.out.println("3.정보 검색");
		System.out.println("4.정보 수정");
		System.out.println("5.정보 저장");
		System.out.println("6.정보 불러오기");
		System.out.println("7.전체 정보 출력");
		System.out.println("8.시스템종료하기");
		System.out.println("9.날자 결산");
		System.out.println("-------------------------------------");
		while (swi==0) {
		System.out.println("위에서 원하시는 번호를 입력해주세요 ");
		int menue=sc.nextInt();
		switch (menue) {
		case 1:	a.insert();
			break;
		case 2: a.Delete();
			break;
		case 3: a.Select();
			break;
		case 4: a.update();
			break;
		case 5: a.save();
			break;
		case 6: a.load();
		
			break;
		case 7: a.allprint();
		break;
		case 8: {
		System.out.println("시스템을 종료합니다 안녕히가세요~!");
			swi++;
			break;
		
		}
		case 9: {
			a.pluss();
			break;
		}
		}
		
		
	
		
	}
	}

}
