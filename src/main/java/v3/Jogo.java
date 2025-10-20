package v3;

public class Jogo {
    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public int getDrawNumber() {
        return drawNumber;
    }

    public void setDrawNumber(int drawNumber) {
        this.drawNumber = drawNumber;
    }

    int drawNumber = 50;
    int attempts = 2;


    public int drawNumber() {
        return drawNumber;
    }
}
