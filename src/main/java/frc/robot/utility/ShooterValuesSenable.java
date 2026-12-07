package frc.robot.utility;

import org.wpilib.tunable.ComplexTunable;
import org.wpilib.tunable.TunableTable;

public class ShooterValuesSenable implements ComplexTunable {
    private double distance;
    private double shooterSpeed;

    @Override
    public String getTunableType() {
        return "Shooter Sendable";
    }

    @Override
    public void publishTunable(TunableTable table) {
        table.publishDouble("Distance", this::getDist, this::setDist);
        table.publishDouble("Shooter Speed", this::getShooterSpeed, this::setShooterSpeed);
    }

    public void setDist(double dist) {
        this.distance = dist;
    }

    public void setShooterSpeed(double speed) {
        this.shooterSpeed = speed;
    }

    public double getDist() {
        return distance;
    }

    public double getShooterSpeed() {
        return shooterSpeed;
    }
}
