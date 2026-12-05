package frc.robot.subsystems;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase {
  private final SparkMax m_shooterLeader = new SparkMax(ShooterConstants.kShooterLeaderCanId, MotorType.kBrushless);
  private final SparkMax m_shooterFollower = new SparkMax(ShooterConstants.kShooterFollowerCanId, MotorType.kBrushless);

  private final SparkClosedLoopController m_pidController;
  private final RelativeEncoder m_encoder;

  private double m_targetRPM = 0.0;
  private double m_simCurrentRPM = 0.0;

  public ShooterSubsystem() {
    m_pidController = m_shooterLeader.getClosedLoopController();
    m_encoder = m_shooterLeader.getEncoder();

    SparkMaxConfig leaderConfig = new SparkMaxConfig();
    leaderConfig
        .smartCurrentLimit(ShooterConstants.kCurrentLimitAmps)
        .idleMode(IdleMode.kCoast);

    leaderConfig.closedLoop
        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        .pid(
            ShooterConstants.kP,
            ShooterConstants.kI,
            ShooterConstants.kD
        )
        .outputRange(-1.0, 1.0);

    leaderConfig.closedLoop.feedForward
        .kV(ShooterConstants.kV);



    SparkMaxConfig followerConfig = new SparkMaxConfig();
    followerConfig
        .smartCurrentLimit(ShooterConstants.kCurrentLimitAmps)
        .idleMode(IdleMode.kCoast)
        .follow(m_shooterLeader, true);

    m_shooterLeader.configure(leaderConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_shooterFollower.configure(followerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

public void setTargetRPM(double rpm) {
    m_targetRPM = rpm;
    m_pidController.setSetpoint(rpm, ControlType.kVelocity);
  }


  public void stop() {
    m_targetRPM = 0.0;
    m_shooterLeader.stopMotor();
  }

  public double getCurrentRPM() {
    if (RobotBase.isSimulation()) {
      return m_simCurrentRPM;
    }
    return m_encoder.getVelocity();
  }

  public boolean isAtTargetSpeed() {
    return m_targetRPM != 0.0 && Math.abs(getCurrentRPM() - m_targetRPM) < 150.0;
  }

  @Override
  public void periodic() {
    SmartDashboard.putNumber("Shooter/Hedef_RPM", m_targetRPM);
    SmartDashboard.putNumber("Shooter/Anlik_RPM", getCurrentRPM());
    SmartDashboard.putBoolean("Shooter/Hiza_Ulasti", isAtTargetSpeed());
  }

  @Override
  public void simulationPeriodic() {
    m_simCurrentRPM += (m_targetRPM - m_simCurrentRPM) * 0.15;
  }
}
