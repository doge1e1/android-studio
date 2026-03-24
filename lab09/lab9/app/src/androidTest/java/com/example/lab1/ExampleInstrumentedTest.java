package com.example.lab1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.rule.ActivityTestRule;

import com.robotium.solo.Solo;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumented test, which will execute on an Android device.
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    private static final String NOTE_1 = "Note 1";
    private static final String NOTE_2 = "Note 2";


    @Rule
    public ActivityTestRule<MainActivity> activityTestRule =
            new ActivityTestRule<>(MainActivity.class);

    private Solo solo;

    @Before
    public void setUp() throws Exception {
        //setUp() is run before a test case is started.
        //This is where the solo object is created.
        solo = new Solo(InstrumentationRegistry.getInstrumentation(),
                activityTestRule.getActivity());
    }
    @After
    public void tearDown() throws Exception {
        //tearDown() is run after a test case has finished.
        //finishOpenedActivities() will finish all the activities that have been opened during the test execution.
        solo.finishOpenedActivities();
    }

    @Test
    public void useAppContext() {
        // Context of the app under test.
        solo.unlockScreen();
        solo.clickOnView(solo.getView(com.example.lab1.R.id.button));
        solo.clickOnView(solo.getView(com.example.lab1.R.id.button));
        solo.clickOnView(solo.getView(com.example.lab1.R.id.button));
        solo.clickOnView(solo.getView(com.example.lab1.R.id.button5));
        if(R.id.textView6==25.9){
            boolean notfound=true;
            assertTrue("Note 1 and/or Note 2 are not found", notfound);
        }

        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.example.lab1", appContext.getPackageName());
    }

    @Test
    public void useApptest2() {
        // Context of the app under test.
        solo.unlockScreen();
        solo.clickOnView(solo.getView(com.example.lab1.R.id.button2));
        solo.clickOnView(solo.getView(com.example.lab1.R.id.button2));
        solo.clickOnView(solo.getView(com.example.lab1.R.id.button5));
        double temp;
        temp= R.id.textView6;
        temp=25.9;
        if(temp==31.0){
            boolean notfound1=true;
            assertTrue("Note 1 and/or Note 2 are not found", notfound1);
        }
        else {
            boolean notfound1=false;
            assertTrue("Note 1 and/or Note 2 are not found", notfound1);
        }

        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.example.lab1", appContext.getPackageName());
    }
}