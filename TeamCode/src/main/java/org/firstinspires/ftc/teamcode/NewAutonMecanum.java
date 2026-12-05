package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.ZeroPowerBehavior.BRAKE;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

@Autonomous(name = "New Mecanum Auto Alpha", group = "Competition")
public class NewAutonMecanum extends LinearOpMode {


    private DcMotorEx launcher = null;
    private DcMotor intake = null;
    private CRServo leftIntakeServo = null;
    private CRServo rightIntakeServo = null;
    private CRServo windmillServo = null;

    public final int LAUNCHER_TARGET_VELOCITY = 1300; //2678 RPM
    public final int LAUNCHER_MIN_VELOCITY = 1400; //2571 RPM

    double intakePower=0.5;

    @Override
    public void runOpMode() {
        // Initialize drivetrain controller with tuned constants
        MecanumIMUDrive drive = new MecanumIMUDrive(this, hardwareMap);

        intake = hardwareMap.get(DcMotor.class, "intake");
        launcher = hardwareMap.get(DcMotorEx.class, "launcher");
        windmillServo = hardwareMap.get(CRServo.class, "windmillServo");
        leftIntakeServo = hardwareMap.get(CRServo.class, "left_intake_servo");
        rightIntakeServo = hardwareMap.get(CRServo.class, "right_intake_servo");

        intake.setZeroPowerBehavior(BRAKE);
        launcher.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        launcher.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, new PIDFCoefficients(40, 0, 0, 12.5));

        /*
         * set Feeders to an initial value to initialize the servo controller
         */
        leftIntakeServo.setPower(0);
        rightIntakeServo.setPower(0);
        windmillServo.setPower(0);

        /*
         * Much like our drivetrain motors, we set the right intake servo to reverse so that both
         * servos work to pull elements into the intake.
         */
        rightIntakeServo.setDirection(DcMotorSimple.Direction.REVERSE);
        windmillServo.setDirection(DcMotorSimple.Direction.FORWARD);


        telemetry.addLine("Robot Calibrated & Ready.");
        telemetry.update();

        // Lock in 0 degrees based on exactly how you tile-aligned the robot during setup
        waitForStart();
        drive.resetYaw();

        if (opModeIsActive()) {

            // STEP 3: Actuate mechanisms to score (Put your servo/motor actions here)
            launcher.setVelocity(LAUNCHER_TARGET_VELOCITY);
            sleep(500);
            intake.setPower(intakePower);

            for(int i=0;i<4;i=i+1){
                windmillServo.setPower(-1);
                sleep(500);
                windmillServo.setPower(0);
                sleep(500);
            }


            launcher.setVelocity(0);
            windmillServo.setPower(0);
            intake.setPower(0);



            drive.turnToHeading(-90,0.5,3);
           drive.driveStraight(37,-90,0.5,5);
           drive.turnToHeading(180,0.5,3);
           drive.driveStraight(78,180,0.5,5);
           drive.strafe(13,180,0.5,2);
        }
    }
}