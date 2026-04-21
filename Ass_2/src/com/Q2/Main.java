package com.Q2;

import java.util.*;

class Employee {
	int empid;
	String name;
	double salary;
	Employee next;

	Employee(int empid, String name, double salary) {
		this.empid = empid;
		this.name = name;
		this.salary = salary;
	}
}

class EmployeeLinkedList {
	Employee head;

	void addEmployee(int empid, String name, double salary) {
		Employee newEmp = new Employee(empid, name, salary);
		newEmp.next = head;
		head = newEmp;
	}

	void displayEmployees() {
		Employee curr = head;
		while (curr != null) {
			System.out.println(curr.empid + " " + curr.name + " " + curr.salary);
			curr = curr.next;
		}
	}

	void searchByName(String name) {
		Employee curr = head;
		boolean found = false;
		while (curr != null) {
			if (curr.name.equalsIgnoreCase(name)) {
				System.out.println(curr.empid + " " + curr.name + " " + curr.salary);
				found = true;
			}
			curr = curr.next;
		}
		if (!found)
			System.out.println("Employee not found");
	}

	void deleteById(int empid) {
		if (head == null)
			return;
		if (head.empid == empid) {
			head = head.next;
			return;
		}
		Employee curr = head;
		while (curr.next != null && curr.next.empid != empid) {
			curr = curr.next;
		}
		if (curr.next != null) {
			curr.next = curr.next.next;
		}
	}

	void updateSalary(int empid, double newSalary) {
		Employee curr = head;
		while (curr != null) {
			if (curr.empid == empid) {
				curr.salary = newSalary;
				return;
			}
			curr = curr.next;
		}
	}

	void sortBySalary() {
		if (head == null || head.next == null)
			return;
		for (Employee i = head; i != null; i = i.next) {
			for (Employee j = i.next; j != null; j = j.next) {
				if (i.salary > j.salary) {
					double tempSalary = i.salary;
					i.salary = j.salary;
					j.salary = tempSalary;

					int tempId = i.empid;
					i.empid = j.empid;
					j.empid = tempId;

					String tempName = i.name;
					i.name = j.name;
					j.name = tempName;
				}
			}
		}
	}
}

public class Main {
	public static void main(String[] args) {
		EmployeeLinkedList list = new EmployeeLinkedList();
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("1.Add 2.Display 3.Search 4.Delete 5.Update 6.Sort 7.Exit");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				System.out.println("Enter empid name salary");
				list.addEmployee(sc.nextInt(), sc.next(), sc.nextDouble());
				break;
			case 2:
				list.displayEmployees();
				break;
			case 3:
				System.out.println("Enter name");
				list.searchByName(sc.next());
				break;
			case 4:
				System.out.println("Enter empid");
				list.deleteById(sc.nextInt());
				break;
			case 5:
				System.out.println("Enter empid newSalary");
				list.updateSalary(sc.nextInt(), sc.nextDouble());
				break;
			case 6:
				list.sortBySalary();
				break;
			case 7:
				return;
			}
		}
	}
}
