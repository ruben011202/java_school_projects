import java.util.Random;

public class App {
	public static void main(String[] args) {
		PriorityQueue heap = new PriorityQueue();
		Random random = new Random();

		System.out.println("Stage 1: adding 20 random integers");
		for (int i = 0; i < 20; i++) {
			int value = random.nextInt(1000);
			System.out.println("Add " + value + ":");
			heap.insert(value);
			heap.display();
		}

		System.out.println("Stage 2: removing all integers");
		for (int i = 0; i < 20; i++) {
			System.out.println("Removal " + (i + 1) + ":");
			heap.remove();
			heap.display();
		}
	}
}
