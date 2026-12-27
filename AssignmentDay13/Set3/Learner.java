package AssignmentDay13.Set3;

import java.util.Objects;
import java.time.LocalDate;

class Learner {

    private String learnerId;
    private String name;

    public Learner(String learnerId, String name) {
        if (learnerId == null || !learnerId.matches("L\\d+")) {
            throw new IllegalArgumentException("Invalid learner ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.learnerId = learnerId.trim();
        this.name = name.trim();
    }

    public String getLearnerId() {
        return learnerId;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Learner)) {
            return false;
        }

        Learner other = (Learner) obj;

        return learnerId.equals(other.learnerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(learnerId);
    }

    @Override
    public String toString() {
        return learnerId + " - " + name;
    }
}

record AttendanceRecord(String learnerId,String learnerName,LocalDate date,char status) {

    AttendanceRecord {

        if (learnerId == null || !learnerId.matches("L\\d+")) {
            throw new IllegalArgumentException("Invalid learner ID");
        }

        if (learnerName == null || learnerName.isBlank()) {
            throw new IllegalArgumentException("Invalid learner name");
        }

        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }

        if (status != 'P' && status != 'A') {
            throw new IllegalArgumentException("Status must be P or A");
        }

        learnerName = learnerName.strip();
    }
}