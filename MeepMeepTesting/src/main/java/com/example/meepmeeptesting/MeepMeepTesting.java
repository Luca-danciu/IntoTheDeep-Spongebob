package com.example.meepmeeptesting;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

public class MeepMeepTesting {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(800);

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(36, 63.25, Math.toRadians(-90)))

                .strafeTo( new Vector2d(50, 55) )
                .turn(Math.toRadians(-40))

                .waitSeconds(0.5)
// mai in fata
                .turn(Math.toRadians(43))
                .strafeTo( new Vector2d(41, 48))

                .strafeTo( new Vector2d(50, 55) )
                .turn(Math.toRadians(-35))

                .waitSeconds(0.5)
//                        .afterTime(0.1, LiftUp())
////                        .afterTime(2.5, LiftStop())
//                        .waitSeconds(2)
//                        .afterTime(0.1, LiftRelease())
//                        .waitSeconds(0.5)
//                        .afterTime(0.05, ReleaseDone())
//                        .waitSeconds(0.3)
//                        .afterTime(0.5, LiftDown())
//                        .waitSeconds(1.5)

                .turn(Math.toRadians(33))
                .strafeTo( new Vector2d(50.5, 51 ))

                .strafeTo( new Vector2d(50, 55) )

                .waitSeconds(0.2)
                .turn(Math.toRadians(-40))

                .turn(Math.toRadians(65))

                .strafeTo( new Vector2d(47.5, 47))

                .strafeTo( new Vector2d(50, 55) )
                .turn(Math.toRadians(-60))

//                        .afterTime(2.5, LiftStop())

                .strafeToLinearHeading(new Vector2d(17, 0), Math.toRadians(0))


                .build()
        );

                meepMeep.setBackground(MeepMeep.Background.FIELD_INTO_THE_DEEP_JUICE_DARK)
                .setDarkMode(true)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .start();
    }
}