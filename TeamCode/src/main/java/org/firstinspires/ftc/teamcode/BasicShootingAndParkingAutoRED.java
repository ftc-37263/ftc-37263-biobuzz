package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "Basic Shooting and Parking Auto RED", group = "Linear OpMode")
public class BasicShootingAndParkingAutoRED extends LinearOpMode {

    //Declare Servo and Launcher
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotorEx launcher = null;
    private CRServo windmillServo = null;
    private DcMotor leftFrontDrive = null;
    private DcMotor leftBackDrive = null;
    private DcMotor rightFrontDrive = null;
    private DcMotor rightBackDrive = null;


    final public int LAUNCHER_TARGET_VELOCITY = 1625; //2850.5 RPM
    //1300 & 1250 - good but just enough to get it in
    final public int LAUNCHER_MIN_VELOCITY = 1575; // 2738.7RPM

    //1350 and 1300 are good for corner shot
    @Override
    public void runOpMode() {
        //Initialize Hardware
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        windmillServo = hardwareMap.get(CRServo.class, "windmill_servo");
        // Initialize the hardware variables
        leftFrontDrive = hardwareMap.get(DcMotor.class, "left_front_drive");
        rightFrontDrive = hardwareMap.get(DcMotor.class, "right_front_drive");
        leftBackDrive = hardwareMap.get(DcMotor.class, "left_back_drive");
        rightBackDrive = hardwareMap.get(DcMotor.class, "right_back_drive");


        // Set motor directions (reverse one side so positive power moves the robot forward)
        leftFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.REVERSE);

        // Wait for the game to start (driver presses START)
        telemetry.addData("Status", "Initialized");
        telemetry.update();
        waitForStart();
        runtime.reset();


        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));

        windmillServo.setPower(0);

        //Shooting Sequence
        while (runtime.seconds() < 10.0) {
            launcher.setVelocity(LAUNCHER_TARGET_VELOCITY);

            if (launcher.getVelocity() > LAUNCHER_MIN_VELOCITY) {
                windmillServo.setPower(1);
                telemetry.addData("launcherpower", "launcher power (%.2f)", launcher.getVelocity());
            } else {
                windmillServo.setPower(0);
            }
        }

        telemetry.addData("Shooting", "Complete");
        // at 10 seconds

        leftFrontDrive.setPower(-0.5);
        rightFrontDrive.setPower(-0.5);
        leftBackDrive.setPower(-0.5);
        rightBackDrive.setPower(-0.5);
        while (opModeIsActive() && runtime.seconds() < 10.25) {
            telemetry.addData("Path", "Complete");
            telemetry.update();
        }

        leftFrontDrive.setPower(1);
        rightFrontDrive.setPower(-1);
        leftBackDrive.setPower(-1);
        rightBackDrive.setPower(1);

        while (opModeIsActive() && runtime.seconds() < 11) {
            telemetry.addData("Path", "Complete");
            telemetry.update();
        }

        leftFrontDrive.setPower(-1);
        rightFrontDrive.setPower(-1);
        leftBackDrive.setPower(-1);
        rightBackDrive.setPower(-1);

        while (opModeIsActive() && runtime.seconds() < 12.25) {
            telemetry.addData("Path", "Complete");
            telemetry.update();

        }

        leftFrontDrive.setPower(0.5);
        rightFrontDrive.setPower(-0.5);
        leftBackDrive.setPower(-0.5);
        rightBackDrive.setPower(0.5);

        while (opModeIsActive() && runtime.seconds() < 12.50) {
            telemetry.addData("Path", "Complete");
            telemetry.update();
        }
    }

}