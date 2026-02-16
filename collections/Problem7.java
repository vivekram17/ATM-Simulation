package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Problem7 {

	public static void main(String[] args) {
		List<Integer> l1 = new ArrayList<>();
		List<Integer> l2 = new ArrayList<>();
		List<Integer> l3 = new ArrayList<>();
		List<Integer> l4 = new ArrayList<>();

		l1.add(1);
		l1.add(2);
		l1.add(2);
		l1.add(3);
		l1.add(4);
		l1.add(5);
		l1.add(3);
		l1.add(6);
		l1.add(7);
		l1.add(2);

		for (int i : l1) {
			if (l1.indexOf(i) != l1.lastIndexOf(i)) {
				if (!l2.contains(i))
					l2.add(i);
			} else {
				l3.add(i);
			}
		}

		int maxcount = 0;
		int maxelement = 0;
		int count = 0;

		for (int i = 0; i < l1.size(); i++) {
			for (int j = 0; j < l1.size(); j++) {
				if (l1.get(i) == l1.get(j)) {
					count++;
				}
			}
			if (maxcount < count) {
				maxcount = count;
				maxelement = l1.get(i);
			}
			count = 0;
		}

		l4.add(maxelement);

		System.out.println(l2);
		System.out.println(l3);
		System.out.println(l4);

	}

}
