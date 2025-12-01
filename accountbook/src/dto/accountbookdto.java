package dto;

import java.util.Arrays;

public class accountbookdto {
 String name;
 int suip[]= new int [2];
 int day[]= new int [3];
 String memo;
 
 
public accountbookdto(String name, int[] suip, int[] day, String memo) {
		super();
		this.name = name;
		this.suip = suip;
		this.day = day;
		this.memo = memo;
	}

 

public accountbookdto() {
	// TODO Auto-generated constructor stub
}



public String getName() {
	return name;
}



public void setName(String name) {
	this.name = name;
}



public int[] getSuip() {
	return suip;
}

public int getSuip1() {
	int result;
	result=suip[0]-suip[1];
	return result;
}

public void setSuip(int[] suip) {
	this.suip = suip;
}



public int[] getDay() {
	return day;
}



public void setDay(int[] day) {
	this.day = day;
}



public String getMemo() {
	return memo;
}



public void setMemo(String memo) {
	this.memo = memo;
}



@Override
public String toString() {
	return "제목:" + name + " \t 수입:" + suip[0]+"지출:"+suip[1] + " 날짜=" + day[0]+"년"+day[1]+"월"+day[2]+"일"
			+ " 내용=" + memo + "]";
}

public String toString(int a) {
	return name +","+suip[0]+","+suip[1]+","+day[0]+","+day[1]+","+day[2]+
			"," + memo;
}

}
