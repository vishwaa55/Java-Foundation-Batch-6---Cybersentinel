package AssignmentDay14.Set3;

import java.time.LocalDateTime;
import java.util.Objects;

class Learner implements Comparable<Learner> {
    private int learnerId;
    private String name;
    private int score;
    private boolean senior;
    private LocalDateTime registrationTime;

    public Learner(int learnerId,String name,int score, boolean senior,LocalDateTime registrationTime) {

        if (learnerId <= 0) {
            throw new IllegalArgumentException("Invalid ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (score < 0 || score > 100) {
        throw new IllegalArgumentException("Score must be 0-100");
        }

        if (registrationTime == null) {
            throw new IllegalArgumentException("Registration time required");
        }
        this.learnerId = learnerId;
        this.name = name.strip();
        this.score = score;
        this.senior = senior;
        this.registrationTime = registrationTime;
    }

    public int getLearnerId() {
        return learnerId;
    }

    public String getName(){
        return name;
    }

    public int getScore() {
        return score;
    }

    public boolean isSenior(){
        return senior;
    }

    public LocalDateTime getRegistrationTime() {
        return registrationTime;
    }
    @Override
    public int compareTo(Learner other) {
        int result = Integer.compare(other.score, this.score);

        if (result == 0) {
            result = this.name.compareToIgnoreCase(other.name);
        }
        return result;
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
        return learnerId == other.learnerId;
    }

    @Override
    public int hashCode() {

        return Objects.hash(learnerId);
    }

    @Override
    public String toString() {

        return String.format(
                "L%-3d | %-12s | Score: %3d | Senior: %-5s | %s",
                learnerId,name,score,senior,registrationTime.toLocalTime()
        );
    }
}