package frc.robot.subsystems.intake;

import frc.lib.subsystem.SpikeSystem;

public class Intake extends SpikeSystem<IntakeIO.IntakeIOInputs> {

    private IntakeIO io;

    public Intake() {
        super("Intake", new IntakeIOInputsAutoLogged());
    }

    @Override
    protected Runnable setupDataRefresher() {
        throw new UnsupportedOperationException("Unimplemented method 'setupDataRefresher'");
    }
    
}
