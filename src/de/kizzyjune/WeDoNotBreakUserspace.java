package de.kizzyjune;

import javax.imageio.ImageIO;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.URL;
import java.util.concurrent.*;

final class WeDoNotBreakUserspace {
    @SuppressWarnings({"DataFlowIssue", "JavaPrintToLogpoint"})
    static void main() throws InterruptedException, IOException {
        final InputStream is = WeDoNotBreakUserspace.class.getResourceAsStream("/resources/throwable.wav");
        IO.println("Version 2.1-fix");
        if (is == null) {
            System.err.println("Paint sample missing, this is unacceptable");
            System.exit(1);
        }
        is.close();
        final String[] files = {"ascii.png","knock.wav","whisper.wav"};
        for (final String file : files) {
            final InputStream is2 = WeDoNotBreakUserspace.class.getResourceAsStream("/resources/" + file);
            if (is2 == null) {
                handleThrowable(new FileNotFoundException("Required file " + file + " is missing from the JAR!"));
            }
            is2.close();
        }
        JOptionPane.showMessageDialog(null,"okay, now let's get one thing straight","Okay everyone!",JOptionPane.INFORMATION_MESSAGE);
        Thread.sleep(3000);
        final JFrame window = new JFrame("We do not break userspace");
        window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // No way out unless you let the JVM terminate itself at the end of execution.
        // Edit: I didn't mean to commit this with this cringe ass comment in here, obviously you can just stab the JVM to death, hang it, or delete it from existence.
        final Rectangle disconf = window.getGraphicsConfiguration().getBounds();
        final int width = Math.min(disconf.width, 1920 >> 1);
        final int height = Math.min(disconf.height, 1080 >> 1);
        window.setSize(width, height);
        window.setLocationRelativeTo(null);
        window.getContentPane().setBackground(Color.BLACK);
        try {
            final Image icon = ImageIO.read(WeDoNotBreakUserspace.class.getResourceAsStream("/resources/icon.jpg"));
            window.setIconImage(icon);
        } catch (final Throwable t) {
            if (t.getMessage().equals("input == null!")) {
                JOptionPane.showMessageDialog(null, "Window icon is missing from JAR! Click OK to continue anyway","Oh... What a shame!",JOptionPane.INFORMATION_MESSAGE);
            }
        }
        final String urlString = "/resources/ascii.png";
        final URL imgUrl = WeDoNotBreakUserspace.class.getResource(urlString);
        if (imgUrl == null) {
            handleThrowable(new FileNotFoundException("Resource " + urlString + " not found inside JAR"));
        }
        final ImageIcon img = new ImageIcon(new ImageIcon(imgUrl).getImage().getScaledInstance(width - 23,142,Image.SCALE_SMOOTH));
        final JLabel label = new JLabel(img);
        label.setVisible(true);
        window.add(label, BorderLayout.CENTER);
        window.setVisible(true);
        Thread.sleep(10000);
        window.setVisible(false);
        Thread.sleep(7000);
        try {
            final InputStream anotherIs = WeDoNotBreakUserspace.class.getResourceAsStream("/resources/whisper.wav");
            final BufferedInputStream bis = new BufferedInputStream(anotherIs);
            final AudioInputStream aus = AudioSystem.getAudioInputStream(bis);
            final Clip clip = AudioSystem.getClip();
            clip.open(aus);
            clip.start();
            Thread.sleep(3000);
            clip.stop();
            clip.close();
            aus.close();
            anotherIs.close();
            bis.close();
        } catch (final Throwable t) {
            handleThrowable(t);
        }
        try {
            final InputStream moreIs = WeDoNotBreakUserspace.class.getResourceAsStream("/resources/knock.wav");
            final BufferedInputStream cuit = new BufferedInputStream(moreIs);
            final AudioInputStream aus = AudioSystem.getAudioInputStream(cuit);
            final Clip clip = AudioSystem.getClip();
            clip.open(aus);
            clip.start();
            Thread.sleep(5000);
            clip.stop();
            clip.close();
            aus.close();
            moreIs.close();
            cuit.close();
        } catch (final Throwable t) {
            handleThrowable(t);
        }
        System.exit(0);
    }

    @SuppressWarnings({"CallToPrintStackTrace", "SameParameterValue", "DataFlowIssue", "ExtractMethodRecommender"})
    private static void handleThrowable(final Throwable t) throws InterruptedException {
        final boolean isError = t instanceof Error;
        final boolean isException = t instanceof Exception;
        final boolean justThrowable = !isError && !isException;
        final StringBuilder sb = new StringBuilder();
        final String type;
        if (!justThrowable) type = isError ? "error" : "exception";
        else type = "throwable";
        sb.append(justThrowable ? "A " : "An ");
        sb.append(type);
        sb.append(String.format(" has %s", justThrowable ? "been thrown" : "occurred"));
        sb.append("\n");
        try {
            final AudioInputStream aus = AudioSystem.getAudioInputStream(WeDoNotBreakUserspace.class.getResourceAsStream("/resources/throwable.wav"));
            final Clip clip = AudioSystem.getClip();
            clip.open(aus);
            clip.start();
            System.err.println("no");
        } catch (final Throwable t2) {
            final StringWriter sw = new StringWriter();
            final PrintWriter pw = new PrintWriter(sw);
            t2.printStackTrace(pw);
            JOptionPane.showMessageDialog(null,"Even the throwable sound failed to play, we're doomed\n" + sw,"😶",JOptionPane.ERROR_MESSAGE);
        }
        JOptionPane.showMessageDialog(null,sb.toString(),"null",JOptionPane.ERROR_MESSAGE);
        // Null, a (cheap) classic, especially in horror games
        t.printStackTrace();
        Thread.sleep(2000);
        System.exit(1);
    }
}