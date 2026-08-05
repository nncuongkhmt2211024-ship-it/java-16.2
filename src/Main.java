import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    // Sử dụng định dạng dd-MM-yyyy theo đúng như kết quả mẫu ở hình ảnh
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {
        List<Event> events = new ArrayList<>();

        while (true) {
            System.out.println("Nhập tên sự kiện (hoặc 'exit' để thoát):");
            String name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Can not enter empty string");
                continue; // Quay lại đầu vòng lặp để bắt nhập lại
            }

            if (name.equalsIgnoreCase("exit")) {
                break; // Thoát vòng lặp nếu nhập 'exit'
            }

            // Gọi hàm tiện ích để nhập và ép kiểu thời gian
            LocalDateTime startDate = inputDateTime("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm):");
            LocalDateTime endDate = inputDateTime("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm):");

            // Thêm sự kiện vào danh sách
            events.add(new Event(name, startDate, endDate));
        }

        // In danh sách sự kiện
        System.out.println("Danh sách sự kiện:");
        for (Event event : events) {
            System.out.println(event.toString());
        }
    }

    /**
     * Hàm tiện ích giúp lặp lại việc yêu cầu nhập thời gian cho đến khi đúng định dạng.
     * Sử dụng try/catch để bắt ngoại lệ DateTimeParseException.
     */
    private static LocalDateTime inputDateTime(String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine().trim();
            try {
                // Thử parse chuỗi người dùng nhập vào thành LocalDateTime
                return LocalDateTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                // Bắt lỗi nếu nhập sai định dạng
                System.out.println("Enter not valid date");
            }
        }
    }
}