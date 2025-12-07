package com.hu.study;

public class Main {
	public static void main(String[] args) {
		for (int i = 0; i < 1_000_000; i++) {
			Thread.startVirtualThread(() -> {
				try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
			});
		}
		System.out.println("Created 1,000,000 virtual threads");
	}
}
