package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Basic Shooting Auto", group = "Linear OpMode")
public class BasicShootingAuto extends LinearOpMode {

    //Declare Servo and Launcher
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotorEx launcher = null;
    private CRServo windmillServo = null;


    final public int LAUNCHER_TARGET_VELOCITY = 1275; //2678 RPM
    //1300 & 1250 - good but just enough to get it in
    final public int LAUNCHER_MIN_VELOCITY = 1225; //2571 RPM
    //1350 and 1300 are good for corner shot
    @Override
    public void runOpMode() {
        //Initialize Hardware
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        windmillServo = hardwareMap.get(CRServo.class, "windmill_servo");


        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));

        windmillServo.setPower(0);

        //Shooting Sequence
        while (runtime.seconds() < 10.0)  {
            launcher.setVelocity(LAUNCHER_TARGET_VELOCITY);

            if (launcher.getVelocity() > LAUNCHER_MIN_VELOCITY) {
                windmillServo.setPower(1);
            } else {
                windmillServo.setPower(0);
            }
        }
        //telemetry.addData("Shooting", "Complete");
//TODO don't forget to park !!!!!!!!
    }
}
