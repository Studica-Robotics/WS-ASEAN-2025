package frc.robot.commands.driveCommands;

import edu.wpi.first.wpilibj2.command.CommandBase;
import frc.robot.RobotContainer;
import frc.robot.subsystems.DriveTrain;

public class Drive extends CommandBase
{
    // Grab the subsystem instance from RobotContainer
    private static final DriveTrain drive = RobotContainer.drivetrain;
    // private static final DepthCamera depthCamera = RobotContainer.depthCamera;

    /**
     * Constructor
     */
    public Drive ()
    {
        addRequirements(drive);
    }

    /**
     * Runs once before execute
     */
    @Override
    public void initialize()
    {
        drive.ZeroIMU();
    }

    /**
     * Called continously until command is ended
     */
    @Override
    public void execute()
    {
        // drive.stackMotorControl(0.5, 0.0); // Move robot forward at 50%
        // drive.setMotorsSpeed(0.4, 0, 0, 0);
        // drive.fourWheelControl(0, -0.3);
        drive.fourWheelControl(0.3, 0);

    }

    /**
     * Called when the command is told to end
     */
    @Override
    public void end (boolean interrupted)
    {
        // drive.stackMotorControl(0.0, 0.0); // Ensure motors are stopped
        // drive.setMotorsSpeed(0.0, 0.0, 0.0, 0.0);
        drive.stopMotors();
        System.out.println("Stopped.........................");
    }

    /**
     * Creates the end condition for the command
     */
    @Override
    public boolean isFinished()
    {
        return false; // We dont want it to end
    }
}