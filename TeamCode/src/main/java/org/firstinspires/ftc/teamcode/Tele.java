package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

// small * 1.6 = big
@TeleOp(name = "Test",group = "Linear OpMode")
public class Tele extends LinearOpMode {
    public DcMotor rf = null;
    public DcMotor rb = null;
    public DcMotor lf = null;
    public DcMotor lb = null;
    public DcMotorEx intake1 = null;
    public DcMotor intake2 = null;
    public Servo flower = null;
    public DcMotorEx flywheel = null;
    public DcMotorEx flywheel2 = null;
    public Servo turretS = null;
//    public Servo linear = null;
    double turretSPos = 0.5;
    public double velocity = 0;
    public double velocity2 = 0;
    double flowerDownPos = 0.31;
    double flowerUpPos = 0.9;
    int intakeTarget = 0;

    @Override
    public void runOpMode() {
        rf = hardwareMap.get(DcMotor.class, "rf");
        rb = hardwareMap.get(DcMotor.class, "rb");
        lf = hardwareMap.get(DcMotor.class, "lf");
        lb = hardwareMap.get(DcMotor.class, "lb");
        rf.setDirection(DcMotor.Direction.FORWARD);
        rb.setDirection(DcMotor.Direction.FORWARD);
        lf.setDirection(DcMotor.Direction.REVERSE);
        lb.setDirection(DcMotor.Direction.REVERSE);

        intake1 = hardwareMap.get(DcMotorEx.class,"intake1");
        intake2 = hardwareMap.get(DcMotor.class,"intake2");
        intake1.setDirection(DcMotorEx.Direction.REVERSE);
        intake2.setDirection(DcMotor.Direction.REVERSE);
        intake1.setVelocity(intakeTarget);

        flower = hardwareMap.get(Servo.class,"flower");
        flower.setPosition(flowerUpPos);

        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setDirection(DcMotorEx.Direction.REVERSE);
        flywheel.setVelocity(0);

        flywheel2 = hardwareMap.get(DcMotorEx.class, "flywheel2");
        flywheel2.setDirection(DcMotorSimple.Direction.FORWARD);
        flywheel2.setVelocity(0);

        turretS = hardwareMap.get(Servo.class,"turretS");
        turretS.setPosition(turretSPos);

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad1.dpad_up) {
                velocity2 = velocity2 + 1;
            } else if (gamepad1.dpad_left) {
                velocity2 = 820;
            } else if (gamepad1.dpad_down) {
                velocity2 = velocity2 - 1;
            }
            if (gamepad1.dpad_right) {
                velocity2 = 0;
            }
            flywheel2.setVelocity(velocity2);

            if (gamepad2.dpad_up) {
                velocity = velocity + 1;
            } else if (gamepad2.dpad_left) {
                velocity = velocity2*1.6;
            } else if (gamepad2.dpad_down) {
                velocity = velocity - 1;
            }
            if (gamepad2.dpad_right) {
                velocity = 0;
            }
            flywheel.setVelocity(velocity);

/*
            if (gamepad2.right_bumper){
                linearPos = 0;
            } else if (gamepad2.left_bumper) {
                linearPos = 0.3;
            }
            linear.setPosition(linearPos);
            */


           /* if (gamepad1.a) {
                rf.setPower(0.3); // lf
            } else if (gamepad1.b) {
                rb.setPower(0.3); // rf
            }else if (gamepad1.x) {
                lf.setPower(0.3); // lb
            }else if (gamepad1.y) {
                lb.setPower(0.3); // rb
            }*/

            if (gamepad1.right_bumper) {
                intakeTarget = 1600;
            } else if (gamepad1.left_bumper) {
                intakeTarget = 0;
            } else if (gamepad1.right_trigger > 0.12) {
                intakeTarget = -1600;
            }
intake1.setVelocity(intakeTarget);

            if (gamepad2.right_bumper) {
                intake2.setPower(0.8);
            } else if (gamepad2.left_bumper) {
                intake2.setPower(0);
            } else if (gamepad2.right_trigger>0.12) {
                intake2.setPower(-0.8);
            }


            if (gamepad2.a){
                flower.setPosition(flowerUpPos);
            } else if (gamepad2.b) {
                flower.setPosition(flowerDownPos);
            }

           /* if (gamepad2.dpad_up){
                turretSPos = turretSPos + 0.001;
            } else if (gamepad2.dpad_down) {
                turretSPos = turretSPos - 0.001;
            } else if (gamepad2.dpad_right) {
                turretSPos = 0.5;
            }*/
            turretS.setPosition(turretSPos);

            double y = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;
            double rfP = y - x - rx;
            double rbP = y + x - rx;
            double lfP = y + x + rx;
            double lbP = y - x + rx;
            rf.setPower(Range.clip(rfP,-1,1));
            rb.setPower(Range.clip(rbP,-1,1));
            lf.setPower(Range.clip(lfP,-1,1));
            lb.setPower(Range.clip(lbP,-1,1));
//

            telemetry.addData("velocity",velocity);
            telemetry.addData("velocity2",velocity2);
            telemetry.addData("intake1",intake1.getVelocity());

            telemetry.addData("turretPos",turretSPos);
            telemetry.update();
        }
    }
}