package frc.robot;

public final class Constants {
  public static final class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }

  public static final class DriveConstants {
    public static final int kLeftLeaderCanId = 1;
    public static final int kLeftFollowerCanId = 2;
    public static final int kRightLeaderCanId = 3;
    public static final int kRightFollowerCanId = 4;
    public static final int kCurrentLimitAmps = 40;
  }

  public static final class ShooterConstants {
    public static final int kShooterLeaderCanId = 5;
    public static final int kShooterFollowerCanId = 6;
    public static final int kCurrentLimitAmps = 40;
    public static final double kP = 0.0001;
    public static final double kI = 0.0;
    public static final double kD = 0.0;
    public static final double kV = 0.00211;
    public static final double kTargetRPM = 4500.0; 
  }
}
