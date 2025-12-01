package dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import dto.accountbookdto;
import file.fileproc;
import single.singleton;




public class accountdao implements accountdaoinfo{
	Scanner sc = new Scanner(System.in);
	private List<accountbookdto> list;

	fileproc f = new fileproc();
	public accountdao() {
		list = new ArrayList<accountbookdto>();
	}
	public void sero() throws Exception {
	boolean z=f.sero();
	if (z) {
		System.out.println("파일을 불러옵니다.");
		System.out.println("불러온리스트 목록");
		System.out.println("---------------------------------------------------");
	f.fileLoad();
	}
	else {
		f.fileSave();
	}
	}

	@Override
	public void insert() {
		singleton s = singleton.getintstance();
		System.out.println("제목을 입력해주세요");
		String name = sc.next();
		int suip[] = new int [2];
		int day[]= new int[3];
		System.out.println("지출을 입력해주세요 (수입 1) (지출 2)");
		int menu=sc.nextInt();
		while(!((menu==1)||(menu==2))) {
		System.out.println("잘못입력하셨습니다 \n 지출을 입력해주세요 (수입 1) (지출 2)");
		menu= sc.nextInt();
		}
		switch (menu) {
		case 1: {
			int x=0;
			while(x==0) {
				try {
					System.out.println("수입을 입력해주세요.");
					 menu= sc.nextInt();
					 x++;
					}
						
				 catch (Exception e) {
					System.out.println("숫자로 입력해주세요");
					sc= new Scanner(System.in);
				}}
			
		
			suip[0]=menu;
			suip[1]=0;
			break;
		}
		case 2: {
			int x=0;
			while(x==0) {
				try {
					System.out.println("지출을 입력해주세요.");
					 menu= sc.nextInt();
					 x++;
					}
						
				 catch (Exception e) {
					System.out.println("숫자로 입력해주세요");
					sc= new Scanner(System.in);
				}}
			
			suip[0]=0;
			suip[1]=menu;
			break;
		
		}
		}
		System.out.println("날짜를 입력해주세요");
		System.out.print("몇년");
		day[0]= sc.nextInt();
		System.out.print("몇월");
		day[1]= sc.nextInt();
		System.out.print("몇일");
		day[2]= sc.nextInt();
		System.out.println("내용을 입력해주세요");
		String memo = sc.next();

		accountbookdto a = 
				new accountbookdto(name, suip, day,memo);
		s.list.add(a);
		System.out.println("정상적으로 추가되셨습니다");
	
	}

	@Override
	public void Delete() {
		singleton s = singleton.getintstance();
		System.out.println("삭제하실 이름을 입력해주세요");
		String name = sc.next();
		int a[] = serchname(name);
		
		if (a.length==0) {
			System.out.println("삭제하실 정보가 없습니다");
			
		}
		else {
			System.out.println("삭제하실 번호를 적어주세요");	
			int num=0;
			num =sc.nextInt();	
			s.list.remove(a[num-1]);
			System.out.println("삭제가 완료 되었습니다");
		}
		
		
	
	}

	@Override // 이름,메모,(전화번호선택사항)
	public void Select() {
		System.out.print("찾으실 방법을입력하세요 \n 날짜로검색(1)\n 제목으로검색(2)");
		int a = 0;
		while (a == 0) {
			int num = sc.nextInt();
			if (num == 1) {
			int name=0;
		int x=0;
		while(x==0) {
		try {
			System.out.println("날짜를 입력해주세요");
			 name = sc.nextInt();
			 x++;
			}
				
		 catch (Exception e) {
			System.out.println("숫자로 입력해주세요");
			sc= new Scanner(System.in);
		}}
				serchday(name);
				a++;
			} else if (num == 2) {
				System.out.println("제목을 입력해주세요");
				String name = sc.next();
				serchname(name);
				a++;
			}
		}

	}

	@Override
	public void update() {
		singleton s = singleton.getintstance();
		int a = 0;
		int index = 0;
		while (a == 0) {
			System.out.println("수정 하실 이름을 입력해주세요");
			String name = sc.next();
			int d[] = serchname(name);
			System.out.println("수정하실 번호를 적어주세요");	
			int num=0;
			int x=0;
			while(x==0) {
				try {
					System.out.println("날짜를 입력해주세요");
					 num = sc.nextInt();
					 x++;
					}
						
				 catch (Exception e) {
					System.out.println("숫자로 입력해주세요");
					sc= new Scanner(System.in);
				}}
					

			a++;
		}
		a = 0;
		
		
		while (a == 0) {
			System.out.println("수정 하실 곳을 입력해주세요 제목(1),수입(2),날짜(3),메모(4)");
			int z = sc.nextInt();
			if (z == 1) {
				System.out.println("바꾸실 제목을 입력");
				String name = sc.next();
				s.list.get(index).setName(name);
				a++;
			} else if (z == 2) {
				System.out.println("지출을 입력해주세요 (수입 1) (지출 2)");
				int suip []= new int [2];
				int menu= sc.nextInt();
				while(!((menu==1)&&(menu==2))) {
				System.out.println("잘못입력하셨습니다 \n 지출을 입력해주세요 (수입 1) (지출 2)");
				menu= sc.nextInt();
				}
				switch (menu) {
				case 1: {
					System.out.println("수입을 입력해주세요.");
					menu= sc.nextInt();
					suip[0]=menu;
					break;
				}
				case 2: {
					System.out.println("지출을 입력해주세요.");
					menu= sc.nextInt();
					suip[1]=menu;
					break;
				
				}
				}
			
				a++;
			} else if (z == 3) {
				System.out.println("바꾸실 날짜를 입력해주세요");
				int day[]= new int [3];
				System.out.print("몇년");
				day[0]= sc.nextInt();
				System.out.print("몇월");
				day[1]= sc.nextInt();
				System.out.print("몇일");
				day[2]= sc.nextInt();
				s.list.get(index).setDay(day);
				a++;
			} else if (z == 4) {
				System.out.println("메모를 변경해주세요");
				String memo = sc.next();
				s.list.get(index).setMemo(memo);
				a++;
			} else
				System.out.print("잘못입력하셨습니다");
		}
		System.out.println("정보가 정상적으로 변경됬습니다.");
	}

	@Override
	public void save() {
		f.fileSave();
	}

	@Override
	public void load() throws Exception{
		singleton s = singleton.getintstance();
		f.fileLoad();
	}

	public void hakin() {
		singleton s = singleton.getintstance();
		int index = 0;
		for (accountbookdto a : s.list) {
			System.out.println(s.list.get(index));
			index++;
		}

	}

	public void serchmemo(String name) {
		int index = -1;
		int same = 0;
		singleton s = singleton.getintstance();
		for (int i = 0; i < s.list.size(); i++) {
			if (s.list.get(i).getMemo().contains(name)) {
				same++;
			}
		}
		int a[] = new int[same];
		same = 0;
		for (int i = 0; i < s.list.size(); i++) {
			if (s.list.get(i).getMemo().contains(name)) {
				index = i;
				a[same] = index;
				same++;
			}
		}
		System.out.println("찾으시는 메모로는" + a.length + "건");

		for (int i = 0; i < a.length; i++) {
			System.out.println(s.list.get(a[i]));

		}
	}
		

	public int[] serchname(String name) {
		int index = -1;
		int same = 0;
		singleton s = singleton.getintstance();
		for (int i = 0; i < s.list.size(); i++) {
			if (s.list.get(i).getName().contains(name)) {
				same++;
			}
		}
		int a[] = new int[same];
		same = 0;
		for (int i = 0; i < s.list.size(); i++) {
			if (s.list.get(i).getName().contains(name)) {
				index = i;
				a[same] = index;
				same++;
			}
		}
		System.out.println("찾으시는 이름으로는" + a.length + "건");

		for (int i = 0; i < a.length; i++) {
			System.out.print(s.list.get(a[i]));
			System.out.println((i+1)+"번");
		}
		return a;
	} // data save/load
	public int[] serchday(int day) {
		int index = -1;
		int same = 0;
		int z[] =new int [3];
		
		singleton s = singleton.getintstance();
	
		for (int i = 0; i < s.list.size(); i++) {
			z=s.list.get(i).getDay();
			System.out.println(z[2]);
			if (day==z[2]) {
				same++;
			}
		}
		int a[] = new int[same];
		same = 0;
		for (int i = 0; i < s.list.size(); i++) {
			z=s.list.get(i).getDay();
		System.out.println(index);
			if (day==z[2]) {
				index = i;
				
				a[same] = index;
				same++;
			}
			System.out.println(index);
		}
		System.out.println("찾으시는 날짜로는" + a.length + "건");

		for (int i = 0; i < a.length; i++) {
			System.out.print(s.list.get(a[i]));
			System.out.println((i+1)+"번");
		}
		return a;
	}
	
	public int[] serchmonth(int day) {
		int index = -1;
		int same = 0;
		int z[] =new int [3];
		
		singleton s = singleton.getintstance();
	
		for (int i = 0; i < s.list.size(); i++) {
			z=s.list.get(i).getDay();
			if (day==z[1]) {
				same++;
			}
		}
		int a[] = new int[same];
		same = 0;
		for (int i = 0; i < s.list.size(); i++) {
			z=s.list.get(i).getDay();

			if (day==z[1]) {
				index = i;
				
				a[same] = index;
				same++;
			}

		}
		System.out.println("찾으시는 날짜로는" + a.length + "건");
		int sum=0;
		for (int i = 0; i < a.length; i++) {
			int b[]=new int [2];
			b=s.list.get(a[i]).getSuip();
			sum=sum+(b[0]-b[1]);
			System.out.print(s.list.get(a[i]));
			System.out.println((i+1)+"번");
			
		}System.out.println("총수익은"+sum);
		return a;
	}
	
	public int[] serchmonth2(int day, int day2) {

	    singleton s = singleton.getintstance();
	    int[] z;

	    int begin = day;

	    // 1) 날짜 범위 내에서 개수 세기
	    int count = 0;
	    for (int d = begin; d <= day2; d++) {
	        for (int i = 0; i < s.list.size(); i++) {
	            z = s.list.get(i).getDay();   // [year, month, day]
	            if (d == z[1]) {              // z[1] = month 이 맞는 구조라고 가정
	                count++;
	            }
	        }
	    }

	    // 2) 개수만큼 배열 생성 후 저장
	    int[] a = new int[count];
	    int idx = 0;

	    for (int d = begin; d <= day2; d++) {
	        for (int i = 0; i < s.list.size(); i++) {
	            z = s.list.get(i).getDay();
	            if (d == z[1]) {
	                a[idx++] = i;
	            }
	        }
	    }

	    System.out.println("찾으시는 날짜로는 " + a.length + "건");

	    // ★★★ 3) 월별 수익 계산용 Map 추가 ★★★
	    Map<Integer, Integer> monthProfit = new HashMap<>();

	    // 4) 전체 수익 계산 + 월별 수익 자동 누적
	    int sum = 0;

	    for (int i = 0; i < a.length; i++) {

	        int[] dayInfo = s.list.get(a[i]).getDay();   // [0]=year,[1]=month,[2]=day
	        int month = dayInfo[1];

	        int[] b = s.list.get(a[i]).getSuip();        // [0] 수입, [1] 지출
	        int profit = b[0] - b[1];

	        sum += profit;

	        // ★ 월별 누적 (없으면 0으로 넣고, 있으면 누적)
	        monthProfit.put(month, monthProfit.getOrDefault(month, 0) + profit);

	        // 기존 출력
	        System.out.print(s.list.get(a[i]));
	        System.out.println((i + 1) + "번");
	    }

	    // ★★★ 월별 수익 출력 ★★★
	    System.out.println("===== 월별 수익 =====");
	    for (int month : monthProfit.keySet()) {
	        System.out.println(month + "월 : " + monthProfit.get(month) + "원");
	    }

	    System.out.println("====================");

	    // 전체 총수익
	    System.out.println("총수익은 " + sum + "원");

	    return a;
	}
	
	
	
	// data save/load
	public void allprint() {
		singleton s = singleton.getintstance();
		for (int i = 0; i < s.list.size(); i++) {
			System.out.println(s.list.get(i));
		}
	}
	
	public void pluss() {
	System.out.println("결산 방법을 선택해주세요. \n(1)월별 (2)기간별");
	int menue=sc.nextInt();
	while (!(menue==1||menue==2)) {
	System.out.println("잘못입력하셨습니다 다시입력해주세요");	
	menue=sc.nextInt();
	}
	switch (menue) {
	case 1: {
		System.out.println("월별 계산을 진행 합니다");	
		System.out.println("몇월때의 결산을 보고싶으신가요?");
		int mont= sc.nextInt();
		serchmonth(mont);
		break;
	}
	case 2: {
		System.out.println("기간별 계산을 진행 합니다");
		System.out.println("몇월부터 몇월까지에 결산을 진행할까요?");
		System.out.println("첫번째 월을 골라주세요");
		int mont= sc.nextInt();
		System.out.println("두번째 월을 골라주세요");
		int mont2= sc.nextInt();
		serchmonth2(mont,mont2);
		break;
	}
	}
	}
	public void daymonth() {
		singleton s = singleton.getintstance();
		System.out.print(s.list.get(0));
	}
}
