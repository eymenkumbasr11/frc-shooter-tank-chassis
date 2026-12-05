package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants.OperatorConstants;
import frc.robot.Constants.ShooterConstants;
import frc.robot.subsystems.DriveSubsystem;
import frc.robot.subsystems.ShooterSubsystem;

public class RobotContainer {
  private final DriveSubsystem m_driveSubsystem = new DriveSubsystem();
  private final ShooterSubsystem m_shooterSubsystem = new ShooterSubsystem();

  private final CommandXboxController m_driverController =
      new CommandXboxController(OperatorConstants.kDriverControllerPort);

  private static final double kJoystickDeadband = 0.08;

  public RobotContainer() {
    configureBindings();
    m_driveSubsystem.setDefaultCommand(
        Commands.run(
            () -> {
              double forward = -MathUtil.applyDeadband(m_driverController.getLeftY(), kJoystickDeadband);
              double rotation = -MathUtil.applyDeadband(m_driverController.getRightX(), kJoystickDeadband);
              m_driveSubsystem.arcadeDrive(forward, rotation);
            },
            m_driveSubsystem
        )
    );
  }

  private void configureBindings() {
    m_driverController.rightTrigger(0.2).whileTrue(
        Commands.runEnd(
            () -> m_shooterSubsystem.setTargetRPM(ShooterConstants.kTargetRPM),
            () -> m_shooterSubsystem.stop(),
            m_shooterSubsystem
        )
    );

    m_driverController.a().whileTrue(
        Commands.runEnd(
            () -> m_shooterSubsystem.setTargetRPM(-1000.0),
            () -> m_shooterSubsystem.stop(),
            m_shooterSubsystem
        )
    );

    m_driverController.b().onTrue(
        Commands.runOnce(() -> m_driveSubsystem.resetGyro(), m_driveSubsystem)
    );
  }

  public Command getAutonomousCommand() {
    return null;
  }
}
