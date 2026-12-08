package com.mycompany.rnj_startmenu;

import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.GraphicsEnvironment;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import javax.swing.JFrame;
import javax.swing.Timer;
import org.junit.jupiter.api.Assumptions;

final class SwingTestSupport {
    private SwingTestSupport() {
    }

    static void requireDesktop() {
        Assumptions.assumeFalse(GraphicsEnvironment.isHeadless(),
            "Run Swing tests in NetBeans or another desktop environment.");
    }

    static <T> T onEdt(Callable<T> action) throws Exception {
        if (EventQueue.isDispatchThread()) {
            return action.call();
        }
        FutureTask<T> task = new FutureTask<>(action);
        EventQueue.invokeAndWait(task);
        return task.get();
    }

    static Object getField(Object target, String name) throws ReflectiveOperationException {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        return field.get(target);
    }

    static void setField(Object target, String name, Object value) throws ReflectiveOperationException {
        Field field = target.getClass().getDeclaredField(name);
        field.setAccessible(true);
        field.set(target, value);
    }

    static Object invoke(Object target, String name, Class<?>... parameterTypes)
            throws ReflectiveOperationException {
        Method method = target.getClass().getDeclaredMethod(name, parameterTypes);
        method.setAccessible(true);
        return method.invoke(target);
    }

    static void closeFrame(JFrame frame) throws ReflectiveOperationException {
        for (String timerName : new String[] {"gameTimer", "victoryTimer"}) {
            try {
                Object timer = getField(frame, timerName);
                if (timer instanceof Timer) {
                    ((Timer) timer).stop();
                }
            } catch (NoSuchFieldException ignored) {
                // This window does not own that timer.
            }
        }
        frame.dispose();
    }

    static void closeAllFrames() throws ReflectiveOperationException {
        for (Frame frame : Frame.getFrames()) {
            if (frame instanceof JFrame) {
                closeFrame((JFrame) frame);
            }
        }
    }
}
