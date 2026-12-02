package org.firstinspires.ftc.teamcode.drive;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

@Autonomous

public class driveTest extends LinearOpMode {

    private DcMotor fLeftMotor;
    private DcMotor bLeftMotor;
    private DcMotor fRightMotor;
    private DcMotor bRightMotor;

    public void runOpMode() {
        fLeftMotor = hardwareMap.get(DcMotor.class, "fLeftMotor");
        bLeftMotor = hardwareMap.get(DcMotor.class, "bLeftMotor");
        fRightMotor = hardwareMap.get(DcMotor.class, "fRightMotor");
        bRightMotor = hardwareMap.get(DcMotor.class, "bRightMotor");

        fLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        bLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        fRightMotor.setDirection(DcMotor.Direction.FORWARD);
        bRightMotor.setDirection(DcMotor.Direction.FORWARD);

        fLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        waitForStart();

        fLeftMotor.setPower(0.55);
        bLeftMotor.setPower(0.55);
        fRightMotor.setPower(0.55);
        bRightMotor.setPower(0.55);

        sleep(1500);

        fLeftMotor.setPower(0);
        bLeftMotor.setPower(0);
        fRightMotor.setPower(0);
        bRightMotor.setPower(0);

        sleep(1000);
    }
}
