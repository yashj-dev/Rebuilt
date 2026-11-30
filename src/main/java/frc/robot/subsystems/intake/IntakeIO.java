package frc.robot.subsystems.intake;

import org.littletonrobotics.junction.AutoLog;
import frc.lib.subsystem.BaseIO;
import frc.lib.subsystem.BaseInputClass;
import frc.lib.subsystem.IORefresher;

public interface IntakeIO extends BaseIO<IntakeIO.IntakeIOInputs>, IORefresher {
    @AutoLog 
    class IntakeIOInputs extends BaseInputClass { 
        public double intakeVelocityRPS = 0.0;
        // Measures current velocity of intake in rpm
        public double intakeMotorCurrentAmps = 0.0;
        // Measures motor current in amps
    }    

    void setIntakeSpeed(double speed);
}
