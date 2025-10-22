package mini_proj;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TodoListManager {

	private List<TodoItem> todoList; // 할 일 객체들을 저장할 리스트 (ArrayList 사용)
	private Scanner scanner; // 사용자 입력을 위한 Scanner 객체
	private int nextId = 1; // 새로 추가될 할 일에 부여할 고유 ID

	// 생성자: 프로그램 시작 시 리스트와 스캐너를 초기화
	public TodoListManager() {
		this.todoList = new ArrayList<>();
		this.scanner = new Scanner(System.in);
	}

	// 1. 메인 실행 루프
	public void start() {
		System.out.println("⭐ 텍스트 기반 할 일 목록 관리 시스템을 시작합니다. ⭐");

		while (true) {
			displayMenu();
			int choice = getIntegerInput("메뉴를 선택하세요: ");

			switch (choice) {
			case 1:
				addTodoItem();
				break;
			case 2:
				viewTodoList();
				break;
			case 3:
				markAsDone();
				break;
			case 4:
				deleteTodoItem();
				break;
			case 5:
				exitProgram();
				return; // 5번 선택 시 start() 메서드를 종료
			case 6: // ⭐ 새로 추가된 로직
				viewPendingTodoList();
				break;
			default:
				System.out.println("❌ 잘못된 메뉴 선택입니다. 1에서 5 사이의 숫자를 입력해주세요.");
			}
			System.out.println("----------------------------------------------");
		}
	}

	private void viewPendingTodoList() {
		// 미완료된 할 일만 담을 임시 리스트
		List<TodoItem> pendingList = new ArrayList<>();

		// 전체 리스트를 순회하며 미완료 항목(isDone()이 false인 항목)만 추가
		for (TodoItem item : todoList) {
			if (!item.isDone()) { // isDone()이 false인 경우 (미완료)
				pendingList.add(item);
			}
		}

		// 결과 출력
		if (pendingList.isEmpty()) {
			System.out.println("🎉 축하합니다! 현재 미완료된 할 일이 없습니다.");
			return;
		}

		System.out.println("\n----- 미완료 To-Do List (" + pendingList.size() + "개) -----");
		for (TodoItem item : pendingList) {
			System.out.println(item);
		}
		System.out.println("----------------------------------------------");
	}

	// 메뉴 출력
	private void displayMenu() {
		System.out.println("\n===== To-Do List 메뉴 =====");
		System.out.println("1. 할 일 추가");
		System.out.println("2. 할 일 목록 전체 보기");
		System.out.println("3. 할 일 완료 표시");
		System.out.println("4. 할 일 삭제");
		System.out.println("5. 프로그램 종료");
		// ⭐ 새로운 메뉴 추가
		System.out.println("6. 미완료된 할 일만 보기");
		System.out.println("===========================");
	}

	// 2. 할 일 추가 기능
	private void addTodoItem() {
		System.out.print("추가할 할 일 내용을 입력하세요: ");
		scanner.nextLine(); // 이전 입력 버퍼 비우기 (중요!)
		String description = scanner.nextLine().trim();

		if (!description.isEmpty()) {
			TodoItem newItem = new TodoItem(nextId++, description);
			todoList.add(newItem);
			System.out.println("✅ 할 일이 성공적으로 추가되었습니다! (ID: " + newItem.getId() + ")");
		} else {
			System.out.println("❌ 할 일 내용을 비워둘 수 없습니다.");
		}
	}

	// 3. 할 일 목록 보기 기능
	private void viewTodoList() {
		if (todoList.isEmpty()) {
			System.out.println("✨ 할 일 목록이 비어 있습니다. 새로운 할 일을 추가해주세요.");
			return;
		}

		System.out.println("\n----- 현재 To-Do List (" + todoList.size() + "개) -----");
		for (TodoItem item : todoList) {
			System.out.println(item); // TodoItem.toString()이 자동 호출되어 출력됩니다.
		}
		System.out.println("----------------------------------------------");
	}

	// 4. 할 일 완료 표시 기능
	private void markAsDone() {
		viewTodoList(); // 먼저 목록을 보여주어 사용자에게 ID를 확인하게 합니다.
		if (todoList.isEmpty())
			return;

		int id = getIntegerInput("완료할 할 일의 ID를 입력하세요: ");

		// 리스트를 순회하며 ID와 일치하는 TodoItem을 찾습니다.
		for (TodoItem item : todoList) {
			if (item.getId() == id) {
				if (item.isDone()) {
					System.out.println("⚠️ 이미 완료된 항목입니다. (ID: " + id + ")");
				} else {
					item.setDone(true); // 완료 상태 변경
					System.out.println("🎉 할 일 완료! [" + item.getDescription() + "]의 상태가 완료로 변경되었습니다.");
				}
				return; // 찾았으면 반복문 종료
			}
		}

		System.out.println("❌ ID [" + id + "]에 해당하는 할 일을 찾을 수 없습니다.");
	}

	// 5. 할 일 삭제 기능
	private void deleteTodoItem() {
		viewTodoList(); // 먼저 목록을 보여주어 사용자에게 ID를 확인하게 합니다.
		if (todoList.isEmpty())
			return;

		int id = getIntegerInput("삭제할 할 일의 ID를 입력하세요: ");

		// Stream API를 사용하여 간결하게 삭제할 수도 있지만, 여기서는 기본 for-loop을 사용합니다.
		for (int i = 0; i < todoList.size(); i++) {
			if (todoList.get(i).getId() == id) {
				TodoItem removedItem = todoList.remove(i);
				System.out.println("🗑️ 할 일이 성공적으로 삭제되었습니다: [" + removedItem.getDescription() + "]");
				return; // 찾았으면 반복문 종료
			}
		}

		System.out.println("❌ ID [" + id + "]에 해당하는 할 일을 찾을 수 없습니다.");
	}

	// 6. 프로그램 종료
	private void exitProgram() {
		System.out.println("프로그램을 종료합니다. 다음에 또 만나요! 👋");
		scanner.close(); // 사용한 Scanner 자원 해제
	}

	// 7. 정수 입력 유틸리티 메서드 (잘못된 입력 처리)
	private int getIntegerInput(String prompt) {
		System.out.print(prompt);
		while (!scanner.hasNextInt()) {
			System.out.println("❌ 오류: 유효한 정수(숫자)를 입력해야 합니다.");
			scanner.next(); // 잘못된 토큰(문자열)을 버림
			System.out.print(prompt);
		}
		return scanner.nextInt();
	}

	// main 메서드: 프로그램의 시작점
	public static void main(String[] args) {
		TodoListManager manager = new TodoListManager();
		manager.start();
	}
}