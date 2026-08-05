import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {
    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Yêu cầu 3: Kiểm tra trạng thái thời gian sự kiện
    public String getEventStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(endDate)) {
            return "Đã qua";
        } else if (now.isBefore(startDate)) {
            return "Sắp tới";
        } else {
            return "Đang diễn ra";
        }
    }

    public String getName() {
        return name;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "Event{" +
                "name='" + name + '\'' +
                ", startDate=" + startDate.format(formatter) +
                ", endDate=" + endDate.format(formatter) +
                '}';
    }
}