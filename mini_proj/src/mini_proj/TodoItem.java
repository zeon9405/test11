package mini_proj;

public class TodoItem {
	// 1. 변수 (데이터)
	private int id; // 할 일의 고유 번호
	private String description; // 할 일 내용
	private boolean isDone; // 완료 상태 (true: 완료, false: 미완료)

	// 2. 생성자 (객체 생성 시 호출)
	// id와 description을 받아 초기화합니다. 처음 생성 시 isDone은 false(미완료)입니다.
	public TodoItem(int id, String description) {
		this.id = id;
		this.description = description;
		this.isDone = false;
	}

	// 3. Getter/Setter (캡슐화 적용)
	// 외부에서 변수에 안전하게 접근하고 수정할 수 있도록 합니다.
	public int getId() {
		return id;
	}

	public String getDescription() {
		return description;
	}

	public boolean isDone() {
		return isDone;
	}

	// 할 일의 완료 상태를 변경하는 메서드
	public void setDone(boolean done) {
		isDone = done;
	}

	// 4. toString() 메서드 오버라이딩
	// 객체를 출력할 때 사람이 읽기 쉬운 형태로 반환합니다.
	@Override
	public String toString() {
		String status = isDone ? "[V]" : "[ ]"; // 완료 여부에 따라 표시 변경
		return status + " " + id + ". " + description;
	}
}