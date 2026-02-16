package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Problem5 {

	public static void main(String[] args) {

		List<Integer> l1 = new ArrayList<>();
		List<Integer> l2 = new ArrayList<>();
		int temp = 0;
		l1.add(4);
		l1.add(3);
		l1.add(2);
		l1.add(7);
		l1.add(8);
		l1.add(2);
		l1.add(3);
		l1.add(1);
		

		Iterator<Integer> itr = l1.iterator();

		while (itr.hasNext()) {
			temp = itr.next();
			if (l1.indexOf(temp) == l1.lastIndexOf(temp)) {
				continue;
			} else {
				if (!l2.contains(temp)) {
					l2.add(temp);
				}
			}
		}
		System.out.println(l2);
	}

}
