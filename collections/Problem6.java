package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Problem6 {
	
	

	public Problem6() {
		
		super();
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {

		List<Integer> l1 = new ArrayList<>();
		List<Integer> l2 = new ArrayList<>();

		l1.add(1);
		l1.add(2);
		l1.add(2);
		l1.add(3);
		l1.add(6);
		l1.add(0);
		l1.add(8);
		l1.add(9);
		l1.add(0);
		l1.add(3);
		l1.add(4);
		l1.add(5);
		l1.add(7);

		for (int i : l1) {
			if (!l2.contains(i) && i != 0) {
				l2.add(i);
			} else {
				continue;
			}
		}
		System.out.println(l2);

		combinations(l2);

	}

	static void combinations(List<Integer> l2) {
		
		List<String> r1 = new ArrayList<>();
		List<String> r2 = new ArrayList<>();
		List<String> r3 = new ArrayList<>();
		
		
		for (int i = 0; i < l2.size(); i++) {
			for (int j = i+1; j < l2.size(); j++) {
				if (l2.get(i) + l2.get(j) == 11 && l2.get(i) < l2.get(j)) {
					r1.add("[ " + l2.get(i) + " ," + l2.get(j)+" ]");
				} 
			}
		}
		
		for (int i = 0; i < l2.size(); i++) {
			for (int j = i+1; j < l2.size(); j++) {
				for (int k = j+1; k < l2.size(); k++) {
					if (l2.get(i) + l2.get(j) + l2.get(k) == 11 && 
							l2.get(i) < l2.get(j) && l2.get(j) < l2.get(k)) {
						r2.add("[ "+l2.get(i) + " ," + l2.get(j)+ " ," + l2.get(k)+" ]");
					}
				}
			}
		}
		
		for (int i = 0; i < l2.size(); i++) {
			for (int j = i+1; j < l2.size(); j++) {
				for (int k = j+1; k < l2.size(); k++) {
					for(int l=k+1;l<l2.size();l++) {
						if (l2.get(i) + l2.get(j) + l2.get(k) + l2.get(l) == 11 && 
								l2.get(i) < l2.get(j) && l2.get(j) < l2.get(k)
								&& l2.get(k) < l2.get(l)) {
							r3.add("[ "+l2.get(i) + " ," + l2.get(j)+ " ," + l2.get(k)
									+ " ," + l2.get(l)+" ]");
						}	
					}
				}
			}
		}
		
		r1.addAll(r2);
		r1.addAll(r3);
		System.out.println(r1);
	}

}
