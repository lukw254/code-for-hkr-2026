package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "lukwjavacode)")
public class lukwjavacode extends LinearOpMode {

  private CRServo BACKLEFTSERVI;
  private DcMotor INTAKE;
  private CRServo FRONTLEFTSERVO;
  private CRServo BACKRIGHTSERVO;
  private DcMotor DOWNSHOOTER;
  private DcMotor UPSHOOTER;
  private DcMotor INDEX;
  private CRServo FRONTRIGHTSERVO;
  private DcMotor FL;
  private DcMotor FR;
  private DcMotor BL;
  private DcMotor BR;

  /**
   * This sample contains the bare minimum Blocks for any regular OpMode. The 3 blue
   * Comment Blocks show where to place Initialization code (runs once, after touching the
   * DS INIT button, and before touching the DS Start arrow), Run code (runs once, after
   * touching Start), and Loop code (runs repeatedly while the OpMode is active, namely not
   * Stopped).
   */
  @Override
  public void runOpMode() {
    
   


    BACKLEFTSERVI = hardwareMap.get(CRServo.class, "BACKLEFTSERVI");
    INTAKE = hardwareMap.get(DcMotor.class, "INTAKE");
    FRONTLEFTSERVO = hardwareMap.get(CRServo.class, "FRONTLEFTSERVO");
    BACKRIGHTSERVO = hardwareMap.get(CRServo.class, "BACKRIGHTSERVO");
    DOWNSHOOTER = hardwareMap.get(DcMotor.class, "DOWNSHOOTER");
    UPSHOOTER = hardwareMap.get(DcMotor.class, "UPSHOOTER");
    INDEX = hardwareMap.get(DcMotor.class, "INDEX");
    FRONTRIGHTSERVO = hardwareMap.get(CRServo.class, "FRONTRIGHTSERVO");

    // Put initialization blocks here.
    waitForStart();
    if (opModeIsActive()) {
      // Put run blocks here.
      INDEX.setDirection(DcMotor.Direction.FORWARD);
      INTAKE.setDirection(DcMotor.Direction.FORWARD);
      BACKRIGHTSERVO.setDirection(CRServo.Direction.FORWARD);
      FRONTRIGHTSERVO.setDirection(CRServo.Direction.REVERSE);
      FRONTLEFTSERVO.setDirection(CRServo.Direction.REVERSE);
      BACKLEFTSERVI.setDirection(CRServo.Direction.FORWARD);
      UPSHOOTER.setDirection(DcMotor.Direction.FORWARD);
      DOWNSHOOTER.setDirection(DcMotor.Direction.REVERSE);
      while (opModeIsActive()) {
        
         // Declare our motors
        // Make sure your ID's match your configuration
        DcMotor frontLeftMotor = hardwareMap.dcMotor.get("FL");
        DcMotor backLeftMotor = hardwareMap.dcMotor.get("BL");
        DcMotor frontRightMotor = hardwareMap.dcMotor.get("FR");
        DcMotor backRightMotor = hardwareMap.dcMotor.get("BR");
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
      

        // Reverse the right side motors. This may be wrong for your setup.
        // If your robot moves backwards when commanded to go forwards,
        // reverse the left side instead.
        // See the note about this earlier on this page.
        frontRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        backRightMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        // Retrieve the IMU from the hardware map
        IMU imu = hardwareMap.get(IMU.class, "imu");
        // Adjust the orientation parameters to match your robot
        IMU.Parameters parameters = new IMU.Parameters(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP));
        // Without this, the REV Hub's orientation is assumed to be logo up / USB forward
        imu.initialize(parameters);

        waitForStart();

        if (isStopRequested()) return;

        while (opModeIsActive()) {
            double y =-gamepad1.left_stick_y; // Remember, Y stick value is reversed
            double x = gamepad1.left_stick_x;
            double rx =-gamepad1.right_stick_x;

            // This button choice was made so that it is hard to hit on accident,
            // it can be freely changed based on preference.
            // The equivalent button is start on Xbox-style controllers.
            if (gamepad1.options) {
                imu.resetYaw();
            }

            double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

            // Rotate the movement direction counter to the bot's rotation
            double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
            double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

            rotX = rotX * 1.1;  // Counteract imperfect strafing

            // Denominator is the largest motor power (absolute value) or 1
            // This ensures all the powers maintain the same ratio,
            // but only if at least one is out of the range [-1, 1]
            double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
            double frontLeftPower = (rotY + rotX + rx) / denominator;
            double backLeftPower = (rotY - rotX + rx) / denominator;
            double frontRightPower = (rotY - rotX - rx) / denominator;
            double backRightPower = (rotY + rotX - rx) / denominator;

            frontLeftMotor.setPower(frontLeftPower);
            backLeftMotor.setPower(backLeftPower);
            frontRightMotor.setPower(frontRightPower);
            backRightMotor.setPower(backRightPower);

        
        if (gamepad1.right_trigger>0.1) {
          
          UPSHOOTER.setPower(1);
          DOWNSHOOTER.setPower(1);
        }
        if (gamepad1.cross) {
          
          UPSHOOTER.setPower(0);
          DOWNSHOOTER.setPower(0);
        }
       
        //INTAKE
        if (gamepad1.left_bumper) {
          
          INDEX.setPower(1);
          INTAKE.setPower(1);

          
        }else {
          INTAKE.setPower(0);
        }
        
        //SHOOT
        if (gamepad1.right_bumper) {
          INDEX.setPower(-1);
          INTAKE.setPower(1);
        }
        if((!gamepad1.right_bumper)&&(!gamepad1.left_bumper)){
          INDEX.setPower(0);
           FRONTRIGHTSERVO.setPower(0);
          BACKRIGHTSERVO.setPower(0);
          FRONTLEFTSERVO.setPower(0);
          BACKLEFTSERVI.setPower(0);
        }else {
           FRONTRIGHTSERVO.setPower(1);
          BACKRIGHTSERVO.setPower(1);
          FRONTLEFTSERVO.setPower(1);
          BACKLEFTSERVI.setPower(1);
        }
        
        // Put loop blocks here.
        telemetry.update();
        }
      }
    }
  }
}
