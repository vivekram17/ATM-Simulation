package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Problen1 {

	public static void main(String[] args) {

		List<Integer> l1 = new ArrayList<>();
		l1.add(1);
		l1.add(20);
		l1.add(44);
		
		List<Integer> l2 = new ArrayList<>();
		l2.add(55);
		l2.add(67);
		l2.add(8);
		
		for(int i:l2) {
			l1.add(i);
		}
		System.out.println(l1);
	}

}
