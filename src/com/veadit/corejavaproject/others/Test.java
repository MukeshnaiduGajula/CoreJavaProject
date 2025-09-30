package com.veadit.corejavaproject.others;

import com.vedait.corejavaproject.oopsprograms.PackageEx;

//import com.vedait.corejavaproject.oopsprograms.*;

//import com.vedait.corejavaproject.oopsprograms.PackageEx;

public class Test extends PackageEx{
	
	public static void main(String[] args) {
		System.out.println("Others Pakage");
		
		com.vedait.corejavaproject.oopsprograms.PackageEx ex = 
				new com.vedait.corejavaproject.oopsprograms.PackageEx();
		ex.getDeatils();
		
		
		System.out.println(PackageEx.numberOfStudents);
		
	}

}
