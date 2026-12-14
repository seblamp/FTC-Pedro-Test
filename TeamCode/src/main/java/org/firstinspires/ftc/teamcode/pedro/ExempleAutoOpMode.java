package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.Paths;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import static com.pedropathing.ivy.commands.Commands.waitMs;

import static com.pedropathing.ivy.groups.Groups.sequential;
import static java.util.concurrent.locks.LockSupport.park;

@Autonomous
public class ExempleAutoOpMode extends OpMode {
    private Follower follower; // Add this

    private final PoseFactory poseFactory = PoseFactory.degrees();

    ConduitePedro drive = new ConduitePedro();

    /*private final Pose startPose = poseFactory.of(24, 8, 90);
    private final Pose scorePose = poseFactory.of(60, 38, 90);
    // other poses...
    private final Pose controlPose = poseFactory.of(10, 35, 90);
    private final Pose parkPose = poseFactory.of(9, 108, 90);
    private final PoseFactory p = PoseFactory.degrees();


    private Path startToScore() {
        return line(startPose, scorePose).linear(startPose, scorePose);
    }

    private Path park(){
        return curve(scorePose, controlPose, parkPose).linear(scorePose, parkPose);
    }*/
    private final Pose start = poseFactory.of(132.6192, 59.3108, 180);
    private final Pose path1 = poseFactory.of(79.926, 36.5608, 180);
    private final Pose path1Control1 = poseFactory.of(100.6575, 14.9538, 0);
    private final Pose point2 = poseFactory.of(78.5241, 117.0696, 90);
    private final Pose point3Start = poseFactory.of(78.5241, 117.0696, 90);
    private final Pose point3 = poseFactory.of(133.3253, 38.4196, -90);
    private final Pose point3Control1 = poseFactory.of(114.4898, 113.0878, 0);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }




    private Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                waitMs(2500),
                // Add mechanism commands here.
                follow(follower, path2()),
                follow(follower, path3())
        );
    }
    /*private final Pose park = p.of(71.5, 48, 0);
    // other poses...
    private final Pose controlPose = p.of(36, 60, 45);

    //poses from before
    private Path park() {
        return curve(startPose, controlPose, park).linear(startPose, park);
    }*/

    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

    }

    // in your autonomous


    @Override
    public void stop() {
        drive.OpModeStorage() = follower.pose(); //saves your position in that file
    }
}
