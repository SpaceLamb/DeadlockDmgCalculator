package com.example.demo2;

import javafx.animation.*;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.scene.Cursor;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.Blend;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.ColorInput;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.nio.file.Paths;
import java.util.ArrayList;

/**
 * FinalProjectDeadlockCompanion
 * This is ultimately just a sorta basic calculator. I'm really hoping the complexity of everything else in it carries the grade.
 * It was made for and inspired by my current favorite game, Deadlock. I highly recommend watching this video before
 * using the program to get contextualized better: https://youtu.be/jwWBic2L_d0 This was a ton of fun to make and I plan to keep working on it even after submitting it.
 *
 * @author Ellie Jones
 * @version 0.6
 */ ///TODO:
///Fix music not looping anymore, Fix oversights in calculations causing errors, Add sounds to buttons missing them, Add settings pane, add wpnCalc pane, make ambient noises more relevant to current pane
public class FinalProjectDeadlockCompanion extends Application {
    double rotateScalar = 0.1;
    boolean pressed = false;
    boolean hvar = false;
    boolean spam = false;
    boolean doom;
    boolean muted;
    long doomTimer;
    long spamTimer;
    private long lastUpdate = 0;
    private long frameCount = 0;
    Label fpscount = new Label("FPS: undefined");
    String nextAmbTrack = "src/DLAssets/soundMenucrows01.mp3";
    String nextAmbTrackLong = "src/DLAssets/ambienceCity01.mp3";
    MediaPlayer ambienceShort;
    MediaPlayer ambienceLong;
    MediaPlayer buttonSounds;
    MediaPlayer buttonPressSounds;
    double musicTimer;
    double musicVol; ///This is the bug if I remove the duration, it just skips the first song technically which doesn't matter except for the rarer song which is 2 parts.
    double volTemp;
    double ambVol;
    double musicHis;
    double ambTimer;
    Pane foregroundPane = new Pane();
    Pane settingsPane = new Pane();
    Pane shopPane = new Pane();
    Pane bgPane = new Pane();
    GridPane bgHandler = new GridPane();
    Text titleText = new Text("Damage Companion");
    Text shopHeader = new Text("Welcome!");
    Text shopTutorialBody = new Text(
            """
                            This program is made to be used \
                    
                        alongside a game called Deadlock.\
                    
                    
                    The purpose of it is to help the user\
                    
                     calculate damage so they know what to\
                    
                     expect without having to manually test\
                    
                     the values.
                    
                    
                    The original inspiration for this was\
                    
                     because of the amount of time I spent\
                    
                     with a calculator in my hand, basically\
                    
                     running formulas piece by piece and\
                    
                     introducing human error every time.\
                    
                    
                    
                    
                                                                          Start""");
    Font titleFont = Font.loadFont(getClass().getResourceAsStream("/fonts/valveoracle-semibolditalic.ttf"), 20);
    Rectangle transition = new Rectangle(0, 0, 600, 800);
    Image patternImage = new Image("file:src/DLAssets/bgGeneric02.png");
    Image paper04 = new Image("file:src/DLAssets/effectChattexture.png");
    Image paper05 = new Image("file:src/DLAssets/effectPaper05.png");
    ImageView test01 = new ImageView("file:src/DLAssets/bgPotential02.png");
    ImageView test02 = new ImageView("file:src/DLAssets/bgPotential02.png");
    ImageView shopStart = new ImageView("file:src/DLAssets/bgGeneric01.png");
    ImageView shopWpn = new ImageView("file:src/DLAssets/bgWeaponShop.png");
    ImageView shopSpirit = new ImageView("file:src/DLAssets/bgSpiritShop.png");
    ImageView startBtn = new ImageView("file:src/DLAssets/ArtLogo.png");
    ImageView startTitle = new ImageView("file:src/DLAssets/ArtDeadlockName.png");
    ImageView shopSplashBg = new ImageView("file:src/DLAssets/bgTextbg04.png");
    ImageView shopTutorialBodybg = new ImageView("file:src/DLAssets/bgTextbg01.png");
    ImageView linebreak = new ImageView("file:src/DLAssets/bgTextlinebreak.png");
    ImageView eye = new ImageView("file:src/DLAssets/iconEye01.png");
    ImageView eye2 = new ImageView("file:src/DLAssets/iconEye02.png");
    ImageView gear = new ImageView("file:src/DLAssets/iconGear.png");
    ImageView exit = new ImageView("file:src/DLAssets/iconLeave.png");
    //ImageView debugPane = new ImageView("file:src/DLAssets/iconCheck.png");
    ImageView nextArrow = new ImageView("file:src/DLAssets/artArrow01.png");
    ImagePattern testPattern01 = new ImagePattern(patternImage, 0, 0, 1, 1, true);
    ImagePattern paperTexture04 = new ImagePattern(paper04, 0, 0, 1, 1, true);
    ImagePattern paperTexture05 = new ImagePattern(paper05, 0, 0, 1, 1, true);
    FadeTransition transitionFade = new FadeTransition(Duration.seconds(1), transition);
    TranslateTransition tt1 = new TranslateTransition(Duration.seconds(60), test01);
    TranslateTransition tt2 = new TranslateTransition(Duration.seconds(60), test02);
    ParallelTransition pt = new ParallelTransition(tt1, tt2);

    ///FPSTEST VARS//

    private final long[] frameTimes = new long[100];
    private int frameTimeIndex = 0 ;
    private boolean arrayFilled = false ;

    ///FPSTEST VARS END//
    @Override // Override the start method in the Application class
    public void start(Stage primaryStage) {


        FadeTransition startBtnFade = new FadeTransition(Duration.seconds(3.5), startBtn);
        FadeTransition startTitleFade = new FadeTransition(Duration.seconds(3.5), startTitle);
        FadeTransition startTitleTextFade = new FadeTransition(Duration.seconds(2.5), titleText);
        FadeTransition eyeFade = new FadeTransition(Duration.seconds(3.5), eye);
        FadeTransition gearFade = new FadeTransition(Duration.seconds(3.5), gear);


        Timeline startBtnFadeTimer = new Timeline(new KeyFrame(Duration.seconds(4.8), e -> {
            startBtnFade.play();
        }));
        Timeline titleFadeTimer = new Timeline(new KeyFrame(Duration.seconds(5.2), e -> {
            startTitleFade.play();
            eyeFade.play();
            gearFade.play();
        }));
        Timeline textDelay = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            startTitleTextFade.play();
        }));


        tt1.setFromX(4784);
        tt1.setToX(1436);
        tt1.setCycleCount(Animation.INDEFINITE);
        tt1.setInterpolator(Interpolator.LINEAR);

        tt2.setFromX(1436);
        tt2.setToX(-2392);
        tt2.setCycleCount(Animation.INDEFINITE);
        tt2.setInterpolator(Interpolator.LINEAR);

        //Start menu stuff
        settingsPane.setDisable(true);
        shopPane.setDisable(true);
        shopPane.setVisible(false);
        bgPane.setDisable(true);
        bgPane.setVisible(false);
        shopSpirit.setVisible(false);
        shopWpn.setVisible(false);
        shopStart.setVisible(false);
        shopStart.setScaleX(.5);
        shopStart.setScaleY(.5);
        shopStart.setX(-500);
        shopStart.setY(-400);
        shopSpirit.setScaleX(.7);
        shopSpirit.setScaleY(.7);
        shopSpirit.setX(-287);
        shopSpirit.setY(-240);
        shopWpn.setScaleX(.7);
        shopWpn.setScaleY(.7);
        shopWpn.setX(-287);
        shopWpn.setY(-240);
        foregroundPane.getChildren().addAll(
                startBtn,
                startTitle,
                titleText,
                eye,
                eye2,
                exit,
                gear,
                fpscount
        );
        titleText.setFont(titleFont);
        titleText.setFill(testPattern01);
        titleText.setOpacity(0);
        titleText.setX(200);
        titleText.setY(200);
        titleText.setScaleX(2);
        titleText.setScaleY(2);
        startBtn.setX(-200);
        startBtn.setY(200);
        startTitle.setX(-200);
        startTitle.setY(25);
        startTitle.setOpacity(0);
        startTitle.setScaleX(.5);
        startTitle.setScaleY(.5);
        startBtn.setOpacity(0.0);
        startBtn.setScaleX(.15);
        startBtn.setScaleY(.15);
        startBtn.setDisable(true);
        eye.setX(-6);
        eye.setY(-6);
        eye.setScaleX(.6);
        eye.setScaleY(.6);
        eye.setOpacity(0);
        eye2.setX(-6);
        eye2.setY(-6);
        eye2.setScaleX(.6);
        eye2.setScaleY(.6);
        eye2.setOpacity(0.7);
        eye2.setVisible(false);
        eye.setFitWidth(eye.getFitWidth());
        eye.setFitHeight(eye.getFitHeight());
        eye.setPickOnBounds(true);
        exit.setX(-22);
        exit.setY(748);
        exit.setScaleX(.4);
        exit.setScaleY(.4);
        exit.setFitWidth(exit.getFitWidth());
        exit.setFitHeight(exit.getFitHeight());
        exit.setPickOnBounds(true);
        gear.setX(550); //550
        gear.setY(-20); //-20
        gear.setScaleX(.37);
        gear.setScaleY(.37);
        gear.setOpacity(0);
        gear.setFitWidth(gear.getFitWidth());
        gear.setFitHeight(gear.getFitHeight());
        gear.setPickOnBounds(true);
        fpscount.setStyle("-fx-background-color: white;");
        foregroundPane.setOnMouseClicked(event -> {
            System.out.printf("\nforeground clicked, hvar =  %b%n", hvar);
            if (!hvar) {
                playButtonPress(8);
            }
        });
        startBtn.setOnMouseEntered(e -> {
            playButtonHover(0);

        });
        startBtn.setOnMouseExited(e -> {
            playButtonHover(0);
        });
        startBtn.setOnMouseClicked(event -> {
            playButtonPress(0);
            transitionMethod(2);
        });
        eye.setOnMouseEntered(e -> {
            playButtonHover(1);
        });
        eye.setOnMouseExited(e -> {
            playButtonHover(1);
        });
        eye.setOnMouseClicked(event -> {
            playButtonPress(1);
        });
        exit.setOnMouseEntered(e -> {
            playButtonHover(0);
        });
        exit.setOnMouseClicked(event -> {
            playButtonPress(1);
        });
        exit.setOnMouseReleased(event -> {
        });
        gear.setOnMousePressed(event -> {
            playButtonPress(1);
            /**if (fpscount.getOpacity() == 0) {
                fpscount.setOpacity(.8);
                System.out.printf("Debug0: fps label display code ran\nDebug0: Opacity = %f", fpscount.getOpacity());
            } else {
                fpscount.setOpacity(0);
                System.out.printf("Debug1: fps label display code ran\nDebug1: Opacity = %f", fpscount.getOpacity());
            }**/
        });
        startBtnFade.setFromValue(0.0);
        startBtnFade.setToValue(0.6);
        startBtnFade.setCycleCount(1);
        startBtnFade.setAutoReverse(false);
        startTitleFade.setFromValue(0.0);
        startTitleFade.setToValue(0.7);
        startTitleFade.setCycleCount(1);
        startTitleFade.setAutoReverse(false);
        startTitleTextFade.setFromValue(0.0);
        startTitleTextFade.setToValue(0.88);
        startTitleTextFade.setCycleCount(1);
        startTitleTextFade.setAutoReverse(false);
        eyeFade.setFromValue(0.0);
        eyeFade.setToValue(0.7);
        gearFade.setFromValue(0.0);
        gearFade.setToValue(0.9);
        transitionFade.setFromValue(1.0);
        transitionFade.setToValue(0.0);
        transitionFade.setOnFinished(event -> {
            transition.setDisable(true);
            System.out.printf("Initial done, transition disable = %b", transition.isDisabled());
        });


        introPaneSettings();
        calcPaneSettings();
        transitionFade.play();
        pt.play();
        startBtnFadeTimer.play();
        titleFadeTimer.play();
        playMusic();
        playAmbienceLong();
        bgHandler.getChildren().addAll(test01, test02);
        bgPane.getChildren().addAll(shopStart, shopWpn, shopSpirit);
        StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(bgHandler, bgPane, foregroundPane, settingsPane, shopPane, transition);
        //Runs shit
        //Process sound events
        //this fuicking thing handles EVERYTHING
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                logicUpdate(now);
                soundUpdate(now);
                ambUpdate(now);
                animUpdateMain(now);
                animUpdateIntro(now);
                animUpdateCalcPage(now);
                calcUpdate(now);
                framerateTest(now);
            }
        };


        // Create a scene and place it in the stage
        Scene scene = new Scene(stackPane, 600, 800);
        primaryStage.setTitle("Deadlock Companion"); // Set title
        primaryStage.setResizable(false);
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.setX(1270);
        primaryStage.setY(40);
        primaryStage.show(); // Display the stage
        playAmbienceShort();
        timer.start();
        startBtnFadeTimer.setOnFinished(e -> {
            startBtn.setDisable(false);
            textDelay.play();
        });
    }

    public void introPaneSettings() {
        /// Pane logic??
        //I gave up on this being readable awhile ago

        shopSplashBg.setScaleX(.2);
        shopSplashBg.setScaleY(.15);
        shopSplashBg.setX(-650);
        shopSplashBg.setY(-350);
        shopHeader.setX(260);
        shopHeader.setY(80);
        shopHeader.setFont(titleFont);
        shopHeader.setScaleX(2);
        shopHeader.setScaleY(2);
        shopHeader.setFill(paperTexture04);
        linebreak.setX(-190);
        linebreak.setY(90);
        linebreak.setScaleX(.25);
        linebreak.setScaleY(.5);
        shopTutorialBodybg.setScaleX(.55);
        shopTutorialBodybg.setScaleY(1.5);
        shopTutorialBodybg.setX(-120);
        shopTutorialBodybg.setY(250);
        shopTutorialBodybg.setOpacity(0.95);
        shopTutorialBodybg.setRotate(179.5);
        shopTutorialBody.setScaleX(1);
        shopTutorialBody.setScaleY(1.1);
        shopTutorialBody.setFont(titleFont);
        shopTutorialBody.setFill(paperTexture04);
        shopTutorialBody.setX(120);
        shopTutorialBody.setY(235);
        shopTutorialBody.setRotate(-1);
        nextArrow.setX(340);
        nextArrow.setY(560);
        nextArrow.setScaleX(.35);
        nextArrow.setScaleY(.4);
        nextArrow.setOpacity(0.6);
        nextArrow.setRotate(86);
        nextArrow.setFitWidth(nextArrow.getFitWidth());
        nextArrow.setFitHeight(nextArrow.getFitHeight());
        nextArrow.setPickOnBounds(true);
        nextArrow.setOnMouseEntered(e -> {
            playButtonHover(0);
        });
        nextArrow.setOnMouseExited(e -> {
            playButtonHover(0);
        });
        nextArrow.setOnMouseClicked(e -> {
            playButtonPress(2);
            transitionMethod(3);
        });
    }


    ImageView bottomMenuBg = new ImageView("file:src/DLAssets/artRectangleGrey01.png");
    ImageView inputField01 = new ImageView("file:src/DLAssets/artInputFieldBorder01.png");
    ImageView inputField02 = new ImageView("file:src/DLAssets/artInputFieldBorder01.png");
    ImageView inputField03 = new ImageView("file:src/DLAssets/artInputFieldBorder01.png");
    ImageView inputField04 = new ImageView("file:src/DLAssets/artInputFieldBorder01.png");
    ImageView inputField05 = new ImageView("file:src/DLAssets/artInputFieldBorder01.png");
    ImageView inputField06 = new ImageView("file:src/DLAssets/artInputFieldBorder01.png");
    ImageView inputField07 = new ImageView("file:src/DLAssets/artInputFieldBorder01.png");
    ImageView calcTitleBg = new ImageView("file:src/DLAssets/bgTextbg04.png");
    ImageView spiritChalk = new ImageView("file:src/DLAssets/spiritTabIcon.png");
    ImageView spiritScale01 = new ImageView("file:src/DLAssets/iconSpiritScaling01.png");
    ImageView spiritIcon01 = new ImageView("file:src/DLAssets/iconSpirit.png");
    ImageView baseSpiritdmg = new ImageView("file:src/DLAssets/iconBaseSpiritdmg.png");
    ImageView spiritArmor = new ImageView("file:src/DLAssets/iconSpiritArmor.png");
    ImageView iconDuration = new ImageView("file:src/DLAssets/iconDuration.png");
    ImageView iconDmg = new ImageView("file:src/DLAssets/iconDmg.png");
    ImageView iconX01 = new ImageView("file:src/DLAssets/x_close.png");
    ImageView iconX02 = new ImageView("file:src/DLAssets/x_close.png");
    ImageView boundless = new ImageView("file:src/DLAssets/iconBoundless.png");
    ImageView starEffect = new ImageView("file:src/DLAssets/effectStar01.png");
    ImageView abramsSweat = new ImageView("file:src/DLAssets/artAbramsSweat.png");
    ImageView stunned = new ImageView("file:src/DLAssets/iconStunned.png");
    ImageView ovalBtn = new ImageView("file:src/DLAssets/buttonOval01.png");
    ImageView ovalBtn01 = new ImageView("file:src/DLAssets/iconOval02.png");
    ImageView ovalBtn03 = new ImageView("file:src/DLAssets/buttonOval01.png");
    ImageView ovalBtn04 = new ImageView("file:src/DLAssets/iconOval02.png");
    ImageView iconArrow = new ImageView("file:src/DLAssets/iconArrow02.png");
    ImageView iconArrow01 = new ImageView("file:src/DLAssets/iconArrow02.png");
    Text spiritTitle = new Text("Spirit");
    Text calculateText = new Text("Calculate");
    Text resetText = new Text("Reset");
    Text howTo = new Text("Guide: Enter values within the fields that\n" +
            "match from the given spell or stats.\n" +
            "For any lacking information, simply\n" +
            "leave the field blank. For the resist stat,\n" +
            "enter a negative value for shred and\n" +
            "positive for resist.");
    TextField finalDmgField = new TextField("");
    TextField baseDmgField = new TextField();
    TextField spiritPowerField = new TextField();
    TextField spiritScalingField = new TextField();
    TextField durationField = new TextField();
    TextField spiritMultField = new TextField();
    TextField spiritResistField = new TextField();

    public void calcPaneSettings() {
        starEffect.setX(300);
        starEffect.setY(300);
        starEffect.setScaleX(.5);
        starEffect.setScaleY(.5);
        starEffect.setOpacity(0.6);
        starEffect.setVisible(false);
        bottomMenuBg.setScaleX(.8);
        bottomMenuBg.setScaleY(.8);
        bottomMenuBg.setX(-150);
        bottomMenuBg.setY(515);
        inputField01.setScaleX(.25);
        inputField01.setScaleY(.6);
        inputField01.setX(-140);
        inputField01.setY(215);
        inputField01.setViewOrder(calcTitleBg.getViewOrder() + 1);
        inputField02.setScaleX(.25);
        inputField02.setScaleY(.6);
        inputField02.setX(45);
        inputField02.setY(215);
        inputField03.setScaleX(.25);
        inputField03.setScaleY(.6);
        inputField03.setX(230);
        inputField03.setY(215);
        calcTitleBg.setScaleX(.1);
        calcTitleBg.setScaleY(.08);
        calcTitleBg.setX(-862);
        calcTitleBg.setY(-242);
        calcTitleBg.setOpacity(0.98);
        calcTitleBg.setRotate(-6);
        spiritTitle.setScaleX(1.3);
        spiritTitle.setScaleY(1.3);
        spiritTitle.setX(30);
        spiritTitle.setY(196);
        spiritTitle.setRotate(-6);
        spiritTitle.setOpacity(0.9);
        spiritTitle.setFont(titleFont);
        spiritTitle.setFill(paperTexture05);
        spiritChalk.setScaleX(.9);
        spiritChalk.setScaleY(.9);
        spiritChalk.setX(95);
        spiritChalk.setY(135);
        spiritChalk.setRotate(24);
        spiritChalk.setOpacity(0.9);
        spiritScale01.setScaleX(-.6);
        spiritScale01.setScaleY(.6);
        spiritScale01.setX(410.5);
        spiritScale01.setY(221.5);
        spiritScale01.setRotate(0);
        spiritScale01.setOpacity(1);
        spiritIcon01.setScaleX(.68);
        spiritIcon01.setScaleY(.68);
        spiritIcon01.setX(233);
        spiritIcon01.setY(224.5);
        spiritIcon01.setRotate(0);
        spiritIcon01.setOpacity(0.9);
        baseSpiritdmg.setX(41.5);
        baseSpiritdmg.setY(212.5);
        baseSpiritdmg.setScaleX(.375);
        baseSpiritdmg.setScaleY(.375);
        inputField04.setScaleX(.25);
        inputField04.setScaleY(.6);
        inputField04.setX(-140);
        inputField04.setY(265);
        inputField05.setScaleX(.25);
        inputField05.setScaleY(.6);
        inputField05.setX(45);
        inputField05.setY(265);
        inputField06.setScaleX(.25);
        inputField06.setScaleY(.6);
        inputField06.setX(230);
        inputField06.setY(265);
        iconDuration.setScaleX(.25);
        iconDuration.setScaleY(.25);
        iconDuration.setX(0);
        iconDuration.setY(233.5);
        spiritArmor.setScaleX(.12);
        spiritArmor.setScaleY(.12);
        spiritArmor.setX(313.5);
        spiritArmor.setY(168.5);
        iconDmg.setScaleX(.3);
        iconDmg.setScaleY(.3);
        iconDmg.setX(193);
        iconDmg.setY(283.5);
        boundless.setScaleX(.3);
        boundless.setScaleY(.3);
        boundless.setX(193);
        boundless.setY(233.5);
        iconX01.setScaleX(.3);
        iconX01.setScaleY(.3);
        iconX01.setX(94.5);
        iconX01.setY(248);
        iconX02.setScaleX(.3);
        iconX02.setScaleY(.3);
        iconX02.setX(370);
        iconX02.setY(225);
        inputField07.setScaleX(.25);
        inputField07.setScaleY(.6);
        inputField07.setX(45);
        inputField07.setY(315);
        abramsSweat.setScaleX(.2);
        abramsSweat.setScaleY(.2);
        abramsSweat.setX(-115);
        abramsSweat.setY(260);
        stunned.setScaleX(.35);
        stunned.setScaleY(.35);
        stunned.setX(282.5);
        stunned.setY(385);
        stunned.setRotate(25);
        ovalBtn.setScaleX(.3);
        ovalBtn.setScaleY(.3);
        ovalBtn.setX(-135);
        ovalBtn.setY(260);
        ovalBtn01.setScaleX(.3);
        ovalBtn01.setScaleY(.3);
        ovalBtn01.setX(-135);
        ovalBtn01.setY(260);
        ovalBtn03.setScaleX(.3);
        ovalBtn03.setScaleY(.3);
        ovalBtn03.setX(227.5);
        ovalBtn03.setY(260);
        ovalBtn04.setScaleX(.3);
        ovalBtn04.setScaleY(.3);
        ovalBtn04.setX(227.5);
        ovalBtn04.setY(260);
        calculateText.setX(75);
        calculateText.setY(355);
        calculateText.setScaleX(1.3);
        calculateText.setScaleY(1.3);
        calculateText.setFont(titleFont);
        resetText.setX(457.5);
        resetText.setY(355);
        resetText.setScaleX(1.3);
        resetText.setScaleY(1.3);
        resetText.setFont(titleFont);
        howTo.setX(45);
        howTo.setY(625);
        howTo.setScaleX(1.1);
        howTo.setScaleY(1.1);
        howTo.setFont(titleFont);
        iconArrow.setScaleX(.15);
        iconArrow.setScaleY(.15);
        iconArrow.setX(26.5);
        iconArrow.setY(175);
        iconArrow01.setScaleX(-.15);
        iconArrow01.setScaleY(.15);
        iconArrow01.setX(226.5);
        iconArrow01.setY(175);
        baseDmgField.setLayoutX(65);
        baseDmgField.setPickOnBounds(true);
        baseDmgField.setLayoutY(231);
        baseDmgField.setFont(titleFont);
        baseDmgField.setPrefSize(120, 30);
        baseDmgField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.0);");
        spiritPowerField.setLayoutX(264);
        spiritPowerField.setLayoutY(231);
        spiritPowerField.setFont(titleFont);
        spiritPowerField.setPrefSize(120, 30);
        spiritPowerField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.0);");
        spiritScalingField.setLayoutX(460);
        spiritScalingField.setLayoutY(231);
        spiritScalingField.setFont(titleFont);
        spiritScalingField.setPrefSize(120, 30);
        spiritScalingField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.0);");
        durationField.setLayoutX(65);
        durationField.setPickOnBounds(true);
        durationField.setLayoutY(281);
        durationField.setFont(titleFont);
        durationField.setPrefSize(120, 30);
        durationField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.0);");
        durationField.setText("1");
        spiritMultField.setLayoutX(264);
        spiritMultField.setLayoutY(281);
        spiritMultField.setFont(titleFont);
        spiritMultField.setPrefSize(120, 30);
        spiritMultField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.0);");
        spiritMultField.setText("1");
        spiritResistField.setLayoutX(460);
        spiritResistField.setLayoutY(281);
        spiritResistField.setFont(titleFont);
        spiritResistField.setPrefSize(120, 30);
        spiritResistField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.0);");
        spiritResistField.setText("1");
        finalDmgField.setLayoutX(264);
        finalDmgField.setLayoutY(331);
        finalDmgField.setFont(titleFont);
        finalDmgField.setPrefSize(120, 30);
        finalDmgField.setStyle("-fx-background-color: rgba(255, 255, 255, 0.0);");
        finalDmgField.setEditable(false);
    }

    MediaPlayer musicControl;
    boolean king = false; /// This one is bugged :(

    public void playMusic() {
        String menuMusic;
        double debugRNG = getRng(1, 100);
        System.out.printf("debugRNG = %f\n", debugRNG);
        int shopRNG = (int) getRng(1, 4);
        if (king) {
            debugRNG = 101;
            System.out.printf("debugRNG OVERWRITTEN to: %f\n", debugRNG);
            king = false;
        }
        if (foregroundPane.isVisible()) {
            if (debugRNG < 60) {
                menuMusic = "src/DLAssets/musicMainMenu.mp3";
                musicVol = 0.03;
                musicTimer = 170;
            } else if (debugRNG < 80) {
                menuMusic = "src/DLAssets/musicKing01.mp3";
                musicVol = 0.065;
                king = true;
                musicTimer = 25;
                System.out.printf("musicKing01 playing, king = %b, next song will be musicKing02\n", king);
            } else if (debugRNG == 101) {
                menuMusic = "src/DLAssets/musicKing02.mp3";
                musicVol = .065;
                musicTimer = 21;
            } else {
                menuMusic = "src/DLAssets/musicMainMenuOLD.mp3";
                musicVol = 0.05;
                musicTimer = 247;
            }

        } else if (shopSpirit.isVisible() || shopWpn.isVisible()) {
            menuMusic = "src/DLAssets/musicShop0" + shopRNG + ".mp3";
            switch (shopRNG) {
                case 1:
                    musicTimer = 112;
                    break;
                case 2:
                    musicTimer = 137;
                    break;
                case 3:
                    musicTimer = 72;
                    break;
                case 4:
                    musicTimer = 54;
                    musicVol = .07;
                    break;
            }
        } else {
            menuMusic = "src/DLAssets/musicUrn01.mp3";
            musicTimer = 47;
        }
        System.out.printf("Now playing menu music: %s\nRNG = : %.0f Music timer = %.0fs Music vol = %.0f%%\n", menuMusic, debugRNG, musicTimer, musicVol * 100);
        Media m1 = new Media(Paths.get(menuMusic).toUri().toString());
        musicControl = new MediaPlayer(m1);
        musicControl.setAutoPlay(true);
        musicControl.setVolume(musicVol);
    }

    public void playButtonHover(int btnType) {
        String hoverNoise;
        double vol = .2;
        hoverNoise = "src/DLAssets/soundDecline01.mp3";
        switch (btnType) {
            case 0:
                hoverNoise = "src/DLAssets/soundHover" + (int) getRng(1, 4) + ".mp3";
                vol = .2;
                break;
            case 1:
                hoverNoise = "src/DLAssets/soundHoverSpirit0" + (int) getRng(1, 5) + ".mp3";
                vol = .04;
                break;
            case 99: // No noise
                vol = 0;
                break;
        }
        Media m2 = new Media(Paths.get(hoverNoise).toUri().toString());
        buttonSounds = new MediaPlayer(m2);
        buttonSounds.setAutoPlay(true);
        buttonSounds.setVolume(vol);
    }

    double btnVol;

    public void playButtonPress(int btnType) {
        String pressNoise = "src/DLAssets/soundDecline01.mp3";
        switch (btnType) {
            case 0: // Start button press
                pressNoise = "src/DLAssets/soundMainMenuPress.mp3";
                btnVol = .05;
                break;
            case 1: //Mute toggle press/important presses
                pressNoise = "src/DLAssets/soundButtonStarred.mp3";
                btnVol = .04;
                break;
            case 2: //Confirm press
                pressNoise = "src/DLAssets/soundButtonOrbhit0" + (int) getRng(1, 4) + ".mp3";
                break;
            case 3: //Decline press
                pressNoise = "src/DLAssets/soundDecline0" + (int) getRng(1, 3) + ".mp3";
                btnVol = .04;
                break;
            case 8: //null press
                if (!hvar) {
                    if (!spam) {
                        pressNoise = "src/DLAssets/soundPing01.mp3";
                        btnVol = .02;
                        spam = true;
                    } else {
                        pressNoise = "src/DLAssets/soundPingspam.mp3";
                        if (btnVol > .01) {
                            btnVol -= .00025;
                            System.out.printf("btnVol = %f\n", btnVol);
                        }
                    }
                }
                break;
        }
        Media m3 = new Media(Paths.get(pressNoise).toUri().toString());
        buttonPressSounds = new MediaPlayer(m3);
        buttonPressSounds.setAutoPlay(true);
        buttonPressSounds.setVolume(btnVol);
        System.out.printf("Now playing buttonPress: %s", pressNoise);
    }


    public void playAmbienceLong() {
        Media trackAmbLong01 = new Media(Paths.get(nextAmbTrackLong).toUri().toString());
        ambienceLong = new MediaPlayer(trackAmbLong01);
        ambienceLong.setAutoPlay(false);
        System.out.printf("Now playing ambience: %s\n", nextAmbTrackLong);
        ambienceLong.setVolume(.08);
        ambienceLong.play();
    }


    public void playAmbienceShort() {
        Media trackAmbShort01 = new Media(Paths.get(nextAmbTrack).toUri().toString());
        ambienceShort = new MediaPlayer(trackAmbShort01);
        ambienceShort.setAutoPlay(false);
        System.out.printf("Now playing ambience: %s\n", nextAmbTrack);
        ambienceShort.setVolume(ambVol);
        ambienceShort.play();
    }

    private void transitionMethod(int transType) {
        transition.setDisable(false);
        transitionFade.setFromValue(0);
        transitionFade.setToValue(1);
        transitionFade.play();
        transitionFade.setOnFinished(e -> {
            System.out.println("First fade done");
            pressed = false;
            rotateScalar = .1;
            foregroundPane.getChildren().clear();
            shopPane.getChildren().removeAll(
                    shopSplashBg,
                    shopHeader,
                    linebreak,
                    shopTutorialBodybg,
                    shopTutorialBody,
                    nextArrow
            );
            foregroundPane.setDisable(true);
            foregroundPane.setVisible(false);
            bgHandler.setVisible(false);
            bgHandler.setDisable(true);
            transition.setDisable(false);
            if (transType == 2) {
                shopPane.getChildren().addAll(
                        eye,
                        eye2,
                        gear,
                        exit,
                        shopSplashBg,
                        shopHeader,
                        linebreak,
                        shopTutorialBodybg,
                        shopTutorialBody,
                        nextArrow
                );
            }
            if (transType == 3) {
                shopPane.getChildren().addAll(
                        bottomMenuBg,
                        inputField01,
                        inputField02,
                        inputField03,
                        inputField04,
                        inputField05,
                        inputField06,
                        inputField07,
                        calcTitleBg,
                        spiritTitle,
                        spiritChalk,
                        spiritScale01,
                        spiritIcon01,
                        baseSpiritdmg,
                        spiritArmor,
                        iconDuration,
                        iconDmg,
                        iconX01,
                        iconX02,
                        boundless,
                        starEffect,
                        abramsSweat,
                        stunned,
                        ovalBtn,
                        ovalBtn01,
                        ovalBtn03,
                        ovalBtn04,
                        howTo,
                        calculateText,
                        resetText,
                        iconArrow,
                        iconArrow01,
                        baseDmgField,
                        spiritPowerField,
                        spiritScalingField,
                        durationField,
                        spiritMultField,
                        spiritResistField,
                        finalDmgField


                );
            }
            changePane(transType);
            transitionFade.setFromValue(1);
            transitionFade.setToValue(0);
            transitionFade.play();
            transitionFade.setOnFinished(event1 -> {
                System.out.println("second fade done");
                transition.setDisable(true);
                exit.setViewOrder(transition.getViewOrder() - 1);
            });
        });
    }

    private void changePane(int paneType) {
        /// TODO: Disable old panes..
        musicControl.stop();
        musicControl.dispose();

        switch (paneType) {
            /// TODO: settingsPane..
            case 2:
                bgPane.setVisible(true);
                shopPane.setDisable(false);
                shopPane.setVisible(true);
                shopStart.setDisable(false);
                shopStart.setVisible(true);
                playMusic();
                break;
            case 3:
                shopStart.setDisable(true);
                shopSpirit.setDisable(false);
                shopSpirit.setVisible(true);
                playMusic();
                break;
        }

    }

    private void resetMem() { //Reset memory
        /// TODO: Memory function for multiple spells in a row//
    }

    private double getRng(double num1, double num2) {
        double min = num1;
        double max = num2;
        double rng = Math.floor(Math.random() * (max - min + 1)) + min;
        return rng;
    }

    //Calculations
    double resistCalcing = 1;
    /// TODO: Make this not fucking dogshit and require decimal inputs//
    double finalResist;

    private void calculateRes(double resist) {
        // Formula: Calculate Total Resist Reduction: 1−(1−0.25)×(1−0.20)=0.40→𝟒𝟎%
        //finalResist = totalRes - totalShred
        resist = 100 - resist;
        resistCalcing *= (1 - resist);
        System.out.println("CalcRanRes");
    }

    double shredCalcing = 1;
    double finalShred;

    private void calculateShred(double shred) {
        shred = 100 - shred;
        resistCalcing *= (1 - shred);
        System.out.println("CalcRanShred");
    }

    double preAmpDamage;
    double finalSpiritDamage;


    private double calcSpirit(double baseDmg, double spellDuration, double SpiritPower, double spiritMult,
                              double SpiritScaling, double resist) {
        preAmpDamage = (baseDmg * spellDuration) + ((SpiritPower * spiritMult) * ((SpiritScaling * spellDuration)));
        finalSpiritDamage = preAmpDamage * resist;
        return finalSpiritDamage;
    }


    double preAmpDamageWpn;
    double finalWeaponDamage;

    private void calcWpn() {
        // Formula: Calculate Weapon Damage: Final Damage=[(Base Damage×Weapon Damage Multiplier)+Flat Bonus]×Falloff×Resistances×Crit Multiplier
        //
    }

    private void finalCalc() {
        double finalRes = (1 - (resistCalcing));
    }

    private void resetCalc() { //Reset calculations

    }

    //These were accidentally within soundUpdate() which was breaking its ability to ever reach anything, this was likely preventing music from looping like it should
    long lastShortAmb = 0;
    long lastMusic = 0;
    long duration = (long) getRng(20, 30) * 1_000_000_000L;
    long musicDur = (long) musicTimer * 1_000_000_000L;

    private void soundUpdate(long now) {
        // Process sound events

        /// Ambience control logic
        /* For some reason, I wanted ambience to play in this silly little themed formula calculator.
         * With this, I can control how ambience plays via either random timers or tracking mouse position.
         * I put a lot of effort into this lol, it just uses a timer within the timer to determine either-
         * short ambience tracks to play or long ambience rotations.
         */
        if (lastShortAmb == 0) {
            lastShortAmb = now;
            return;
        }
        if (now - lastShortAmb >= duration) {
            //System.out.printf("Short ambience timer ran\nDuration = %d\n", duration / 1000000000);
            ambienceShort.stop();
            ambienceShort.dispose();
            System.out.println("\nDisposed of ambShort media player");
            switch ((int) getRng(1, 6)) {
                case 1:
                    nextAmbTrack = "src/DLAssets/ambSoundCarby0" + (int) getRng(1, 5) + ".mp3";
                    ambVol = .08;
                    break;
                case 2:
                    nextAmbTrack = "src/DLAssets/ambienceNewscaster0" + (int) getRng(1, 9) + ".mp3";
                    ambVol = .015;
                    break;
                case 3:
                    nextAmbTrack = "src/DLAssets/ambienceWind0" + (int) getRng(1, 3) + ".mp3";
                    ambVol = .05;
                    break;
                case 4:
                    nextAmbTrack = "src/DLAssets/ambiencePlane0" + (int) getRng(1, 1) + ".mp3";
                    ambVol = .07;
                    break;
                case 5:
                    nextAmbTrack = "src/DLAssets/ambienceChurchbell.mp3";
                    ambVol = .03;
                    break;
                case 6:
                    nextAmbTrack = "src/DLAssets/ambSoundConstruction0" + (int) getRng(1, 3) + ".mp3";
                    ambVol = .05;
                    break;
            }
            System.out.printf("Set next short ambience to %s\n", nextAmbTrack);
            playAmbienceShort();

            //Update parameters
            lastShortAmb = now;
            duration = (long) (getRng(20, 30) * 1_000_000_000L);
        }
        /// Music timer
        /* I needed a way to control music because MediaPlayer is apparently inherently flawed in that
         * you can't actually check if it's done playing?? So I simply manually set duration of the songs that
         * played when they were chosen and then the timer would track that and use it to clear and start a new
         * track. */
        if (lastMusic == 0) {
            lastMusic = now;
            return;
        }
        if (now - lastMusic >= musicDur) {
            System.out.printf("Music timer ran\nMusic duration = %d\n", musicDur / 1000000000);
            musicControl.stop();
            musicControl.dispose();
            System.out.println("Disposed of musicControl");
            playMusic();

            //Update parameters
            lastMusic = now;
            musicDur = (long) (musicTimer * 1_000_000_000L);
        }
        musicControl.setVolume(musicVol); //Makes sure music vol changes when it is supposed to via global var
        /// End music timer
        if (!eye.isVisible()) {
            volTemp = musicControl.getVolume();
        }
        if (eye.isVisible()) {
            volTemp = musicControl.getVolume();
            musicControl.setVolume(volTemp);
        } else if (!eye.isVisible()) {
            musicControl.setVolume(0);
        }
    }

    private void ambUpdate(long now) {
        /// TODO: Long ambience logic..
        /* So, this worked but having it on makes everything else in this timer break.
         * That is a real bummer, it works though, just remove the comments, and you'll hear long ambience
         * but all the button animations will break.
         */
        long lastLongAmb = 0;
        long ambDur = (long) ambTimer * 1_000_000_000L;
        if (lastLongAmb == 0) {
            lastLongAmb = now;
            return;
        }
        if (now - lastLongAmb >= ambDur) {
            //System.out.printf("longAmb timer ran\nAmb duration = %d\n", ambDur / 1000000000);
            ambienceLong.stop();
            ambienceLong.dispose();
            if (shopStart.isVisible()) {
                nextAmbTrackLong = "src/DLAssets/ambienceRoom01.mp3";
            }
            playAmbienceLong();

            //Update parameters
            lastLongAmb = now;
            ambDur = (long) ambTimer * 1_000_000_000L;
        }
        /// End ambience logic
    }

    private void logicUpdate(long now) {

        /// Start sound timer
        if (foregroundPane.isPressed()) {
            spamTimer = now;
        } else if (now - spamTimer >= 1_000_000_000L) {
            spam = false;
        }
        /// End sound timer

        eye.setOnMousePressed(event -> {
            eye.setVisible(false);
            musicHis = getMusicVol();
            eye2.setVisible(true);
        });
        eye2.setOnMousePressed(event -> {
            eye.setVisible(true);
            musicControl.setVolume(musicHis);
            eye2.setVisible(false);
        });

        /// doomTimer logic
        //Kills the program
        if (exit.isPressed()) {
            doom = true;
            doomTimer = now; // Properly sets param for doomTimer
            transitionMethod(0);
        }
        if (doom && now - doomTimer >= 1_000_000_000L) {//takes current time - 1s before ending program
            Platform.exit();
        }
        /// End exit logic


    }

    private void animUpdateMain(long now) {
        /// startBtn animations
        /* The following code controls opacity, scale, and rotation speed of the
         * start button dynamically to give the user feedback to interaction and
         * better reflect the theme of the inspiration. */
        if (startBtn.isHover() && startBtn.getOpacity() < .9) {
            //Increase opacity logic
            startBtn.setOpacity(startBtn.getOpacity() + 0.01);
        } else if (!startBtn.isHover() && startBtn.getOpacity() >= .6) {
            //Decrease opacity logic
            startBtn.setOpacity(startBtn.getOpacity() - 0.01);
        }
        if (startBtn.isHover() && startBtn.getScaleX() < .17) {
            //Increase scale logic
            startBtn.setScaleX(startBtn.getScaleX() + 0.002);
            startBtn.setScaleY(startBtn.getScaleY() + 0.002);
        } else if (!startBtn.isHover() && startBtn.getScaleX() > .15) {
            //Decrease scale logic
            startBtn.setScaleX(startBtn.getScaleX() - 0.002);
            startBtn.setScaleY(startBtn.getScaleY() - 0.002);
        }
        if (!pressed) { //Toggles off so new rotation isn't being overwritten
            if (startBtn.isHover() && rotateScalar < .3) {
                //Increase rotateScaler
                rotateScalar += .01;
            } else if (!startBtn.isHover() && rotateScalar >= .1) {
                //Decrease rotateScalar
                rotateScalar -= .01;
            }
            //Rotates startBtn every frame from timer start
            startBtn.setRotate(startBtn.getRotate() + rotateScalar);
        }
        /// End startBtn anim logic

        /// Start gear anim logic
        /* Rotates the gear when hovered to match startBtn's rotation speed but does not rotate independent
         * Also slightly bulges and shrinks when hovered like other buttons, its rotation always resets to 0
         */
        if (gear.isHover() && gear.getOpacity() < 1) {
            //Increase opacity logic
            gear.setOpacity(gear.getOpacity() + 0.05);
        } else if (!gear.isHover() && gear.getOpacity() > .9) {
            //Decrease opacity logic
            gear.setOpacity(gear.getOpacity() - 0.05);
        }
        if (gear.isHover() && gear.getScaleX() < .42) {
            //Increase scale logic
            gear.setScaleX(gear.getScaleX() + 0.05);
            gear.setScaleY(gear.getScaleY() + 0.05);
        } else if (!gear.isHover() && gear.getScaleX() > .37) {
            //Decrease scale logic
            gear.setScaleX(gear.getScaleX() - 0.05);
            gear.setScaleY(gear.getScaleY() - 0.05);
        }
        if (gear.isHover()) {
            //Start rotation, matches startBtn rotate speed with no build-up.
            gear.setRotate(gear.getRotate() + rotateScalar + .2);
        } else if (!gear.isHover()) {
            //Reset rotation to 0
            gear.setRotate(0);
        }
        /// End gear anim logic

        /// Start eye and eye02 anim logic
        /* Eye is a button to indicate muted music or unmuted music, I wanted it to have feedback
         * on hover to even indicate it was usable. I think it'd be a really cute way to indicate
         * a toggle. */
        if (eye.isHover() && eye.getOpacity() < .9) {
            //Increase opacity logic
            eye.setOpacity(eye.getOpacity() + 0.05);
        } else if (!eye.isHover() && eye.getOpacity() > .7) {
            //Decrease opacity logic
            eye.setOpacity(eye.getOpacity() - 0.05);
        }
        if (eye.isHover() && eye.getScaleX() < .75) {
            //Increase scale logic
            eye.setScaleX(eye.getScaleX() + 0.05);
            eye.setScaleY(eye.getScaleY() + 0.05);
        } else if (!eye.isHover() && eye.getScaleX() > .6) {
            //Decrease scale logic
            eye.setScaleX(eye.getScaleX() - 0.05);
            eye.setScaleY(eye.getScaleY() - 0.05);
        }
        /// eye2 logic
        if (eye2.isHover() && eye2.getOpacity() < .9) {
            //Increase opacity logic
            eye2.setOpacity(eye2.getOpacity() + 0.05);
        } else if (!eye2.isHover() && eye2.getOpacity() > .7) {
            //Decrease opacity logic
            eye2.setOpacity(eye2.getOpacity() - 0.05);
        }
        if (eye2.isHover() && eye2.getScaleX() < .75) {
            //Increase scale logic
            eye2.setScaleX(eye2.getScaleX() + 0.05);
            eye2.setScaleY(eye2.getScaleY() + 0.05);
        } else if (!eye2.isHover() && eye2.getScaleX() > .6) {
            //Decrease scale logic
            eye2.setScaleX(eye2.getScaleX() - 0.05);
            eye2.setScaleY(eye2.getScaleY() - 0.05);
        }
        /// End eye and eye02 logic

        /// exit logic
        /* I wanted the exit button to be cutesy too :P I just can't help myself but do this.
         * Very similar to the rest of the buttons except it starts a doom timer to prevent some weird bugs
         * with the sounds if they hadn't finished playing, plus I wanted the animation to be visible haha */
        if (exit.isPressed()) {
            if (exit.getScaleX() > .3) {
                //Squishes on press, starts doom timer (1s)
                exit.setScaleX(exit.getScaleX() - .025);
                exit.setScaleY(exit.getScaleY() - .025);
            }
        } else if (exit.getScaleX() < .4) {
            //Bulges the button back into shape to complete the squish effect
            exit.setScaleX(exit.getScaleX() + .025);
            exit.setScaleY(exit.getScaleY() + .025);
        }

        /// Change scene logic
        if (startBtn.isPressed()) {
            pressed = true;
            pt.setRate(pt.getRate() + 2);
        }
        if (pressed) {
            pt.setRate(pt.getRate() + .12);
            startBtn.setRotate(startBtn.getRotate() + rotateScalar);
            rotateScalar += getRng(.15, .09);
        }
        ///  End change scene logic
    }

    public void animUpdateIntro(long now) {
        /// nextArrow anim logic
        // original params: scaleX = .35 scaleY = .4 opacity = .6
        if (!getNextArrow().isPressed()) {
            if (getNextArrow().isHover() && getNextArrow().getOpacity() < .85) {
                //Increase opacity logic
                getNextArrow().setOpacity(getNextArrow().getOpacity() + 0.05);

            } else if (!getNextArrow().isHover() && getNextArrow().getOpacity() > .6) {
                //Decrease opacity logic
                getNextArrow().setOpacity(getNextArrow().getOpacity() - 0.05);

            }
            if (getNextArrow().isHover() && getNextArrow().getScaleX() < .39) {
                //Increase scale logic
                getNextArrow().setScaleX(getNextArrow().getScaleX() + 0.01);
                getNextArrow().setScaleY(getNextArrow().getScaleY() + 0.01);

            } else if (!getNextArrow().isHover() && getNextArrow().getScaleX() > .35) {
                //Decrease scale logic
                getNextArrow().setScaleX(getNextArrow().getScaleX() - 0.01);
                getNextArrow().setScaleY(getNextArrow().getScaleY() - 0.01);
            }
        } else if (getNextArrow().isPressed()) {
            if (getNextArrow().getScaleX() > .28) {
                //Squishes on press
                getNextArrow().setScaleX(getNextArrow().getScaleX() - .02);
                getNextArrow().setScaleY(getNextArrow().getScaleY() - .02);
            }
        }
        /// End nextArrow logic
    }

    public void animUpdateCalcPage(long now) {
        if (ovalBtn.isPressed()) {
            if (ovalBtn.getScaleX() > .26) {
                ovalBtn.setOpacity(ovalBtn.getOpacity() - 0.05);
                ovalBtn.setScaleX(ovalBtn.getScaleX() - 0.02);
                ovalBtn.setScaleY(ovalBtn.getScaleY() - 0.02);
                calculateText.setScaleX(calculateText.getScaleX() - 0.05);
                calculateText.setScaleY(calculateText.getScaleY() - 0.05);
            }
        } else if (ovalBtn.getScaleX() < .3) {
            ovalBtn.setOpacity(ovalBtn.getOpacity() + 0.05);
            ovalBtn.setScaleX(ovalBtn.getScaleX() + 0.02);
            ovalBtn.setScaleY(ovalBtn.getScaleY() + 0.02);
            calculateText.setScaleX(calculateText.getScaleX() + 0.05);
            calculateText.setScaleY(calculateText.getScaleY() + 0.05);
        }
        if (ovalBtn03.isPressed()) {
            if (ovalBtn03.getScaleX() > .25) {
                ovalBtn03.setOpacity(ovalBtn03.getOpacity() - 0.05);
                ovalBtn03.setScaleX(ovalBtn03.getScaleX() - 0.02);
                ovalBtn03.setScaleY(ovalBtn03.getScaleY() - 0.02);
                resetText.setScaleX(calculateText.getScaleX() - 0.05);
                resetText.setScaleY(calculateText.getScaleY() - 0.05);
            }
        } else if (ovalBtn03.getScaleX() < .3) {
            ovalBtn03.setOpacity(ovalBtn03.getOpacity() + 0.05);
            ovalBtn03.setScaleX(ovalBtn03.getScaleX() + 0.02);
            ovalBtn03.setScaleY(ovalBtn03.getScaleY() + 0.02);
            resetText.setScaleX(calculateText.getScaleX() + 0.05);
            resetText.setScaleY(calculateText.getScaleY() + 0.05);
        }
    }

    public void calcUpdate(long now) {
        ovalBtn.setOnMousePressed(event -> {
            finalDmgField.setText(String.valueOf(calcSpirit(Double.parseDouble(baseDmgField.getText()),
                    Double.parseDouble(durationField.getText()),
                    Double.parseDouble(spiritPowerField.getText()),
                    Double.parseDouble(spiritMultField.getText()),
                    Double.parseDouble(spiritScalingField.getText()),
                    Double.parseDouble(spiritResistField.getText()))));
        });
        ovalBtn03.setOnMousePressed(event -> {
            baseDmgField.setText("1");
            durationField.setText("1");
            spiritPowerField.setText("1");
            spiritMultField.setText("1");
            spiritScalingField.setText("1");
            spiritResistField.setText("1");
            finalDmgField.setText("");
        });
    }

    public void framerateTest(long now) {
        long oldFrameTime = frameTimes[frameTimeIndex] ;
        frameTimes[frameTimeIndex] = now ;
        frameTimeIndex = (frameTimeIndex + 1) % frameTimes.length ;
        if (frameTimeIndex == 0) {
            arrayFilled = true ;
        }
        if (arrayFilled) {
            long elapsedNanos = now - oldFrameTime ;
            long elapsedNanosPerFrame = elapsedNanos / frameTimes.length ;
            double frameRate = 1_000_000_000.0 / elapsedNanosPerFrame ;
            fpscount.setText(String.format("Current frame rate: %.3f", frameRate));
        }
    }


    public void calcUpdateIntro(long now) {

    }

    public ImageView getNextArrow() {
        return nextArrow;
    }

    public void setNextArrow(ImageView nextArrow) {
        this.nextArrow = nextArrow;
    }

    public double getMusicVol() {
        return musicVol;
    }

    public void setMusicVol(double musicVol) {
        this.musicVol = musicVol;
    }

    //Launches program
    public static void main(String[] args) {
        launch(args);
    }
}